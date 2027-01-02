/*
 * Languages. The HTML and the scripts hold the English text; i18n/<code>.json maps each English
 * string to its translation, and anything missing stays English. Links and bold words inside a
 * sentence are written in {braces}, in the order of the English sentence.
 *
 * Runs before the page is painted, so it is loaded without defer.
 */
(() => {
  const LANGUAGES = {
    en: "English",
    id: "Bahasa Indonesia",
    es: "Español",
    "pt-BR": "Português (Brasil)",
    ar: "العربية",
    hi: "हिन्दी",
    "zh-CN": "简体中文",
    ja: "日本語",
  };
  const FONTS = {
    ar: "Baloo+Bhaijaan+2:wght@500;800",
    hi: "Baloo+2:wght@500;800",
    "zh-CN": "ZCOOL+KuaiLe",
    ja: "Mochiy+Pop+One",
  };
  const ZONES = {
    id: /^Asia\/(Jakarta|Pontianak|Makassar|Jayapura)$/,
    "pt-BR": /^(Brazil\/.*|America\/(Sao_Paulo|Bahia|Fortaleza|Recife|Maceio|Belem|Manaus|Cuiaba|Campo_Grande|Porto_Velho|Boa_Vista|Rio_Branco|Araguaina|Santarem|Eirunepe|Noronha))$/,
    es: /^(Europe\/Madrid|Atlantic\/Canary|Africa\/Ceuta|America\/(Mexico_City|Monterrey|Tijuana|Cancun|Merida|Chihuahua|Hermosillo|Mazatlan|Bogota|Lima|Caracas|Santiago|Guayaquil|La_Paz|Asuncion|Montevideo|Guatemala|Costa_Rica|El_Salvador|Tegucigalpa|Managua|Panama|Santo_Domingo|Havana|Buenos_Aires|Argentina\/.*))$/,
    ar: /^(Africa\/(Cairo|Algiers|Tunis|Tripoli|Khartoum|Casablanca)|Asia\/(Riyadh|Dubai|Baghdad|Kuwait|Qatar|Bahrain|Muscat|Aden|Amman|Beirut|Damascus|Gaza|Hebron))$/,
    "zh-CN": /^Asia\/(Shanghai|Urumqi|Chongqing|Harbin|Kashgar)$/,
    ja: /^(Asia\/Tokyo|Japan)$/,
  };
  const STORE = "shobatdrive:language";
  const INLINE = new Set(["A", "STRONG", "CODE", "EM"]);
  const SKIP = "script, style, svg, .cmd code, [translate='no'], [data-slot]:not([data-slot='appimage-note'], [data-slot='link']), [data-bind]";

  const root = document.documentElement;
  const base = new URL(".", document.currentScript.src);

  const supported = (tag) => {
    const codes = Object.keys(LANGUAGES);
    const wanted = String(tag || "").toLowerCase();
    return codes.find((code) => code.toLowerCase() === wanted)
      || codes.find((code) => code.slice(0, 2) === wanted.slice(0, 2) && /^[a-z]{2}(-|$)/.test(wanted));
  };

  const remembered = () => {
    try { return localStorage.getItem(STORE); } catch { return null; }
  };

  /* A choice wins, then the browser's own language, then the country the clock is set to. */
  const detect = () => {
    const chosen = supported(new URLSearchParams(location.search).get("lang")) || supported(remembered());
    if (chosen) return chosen;
    const preferred = (navigator.languages || [navigator.language]).map(supported);
    if (preferred[0] && preferred[0] !== "en") return preferred[0];
    let zone = "";
    try { zone = Intl.DateTimeFormat().resolvedOptions().timeZone || ""; } catch { /* keep the browser's language */ }
    return Object.keys(ZONES).find((code) => ZONES[code].test(zone)) || preferred.find(Boolean) || "en";
  };

  const language = detect();
  root.lang = language;
  root.dir = language === "ar" ? "rtl" : "ltr";

  let words = {};
  const missing = new Set();
  const tidy = (text) => text.replace(/\s+/g, " ").trim();
  const translate = (text) => {
    const key = tidy(text);
    if (language === "en") return text;
    if (Object.hasOwn(words, key)) return words[key];
    missing.add(key);
    return text;
  };

  const isText = (node) => node.nodeType === Node.TEXT_NODE && node.data.trim();
  const isSentence = (element) => [...element.childNodes].some(isText)
    && [...element.children].some((child) => INLINE.has(child.tagName))
    && [...element.children].every((child) => INLINE.has(child.tagName) && !child.children.length);

  const fillSentence = (element) => {
    const inline = [...element.children];
    const key = [...element.childNodes].map((node) => (node.nodeType === Node.ELEMENT_NODE ? `{${node.textContent}}` : node.data)).join("");
    const text = translate(tidy(key));
    if (text === tidy(key)) return;
    element.replaceChildren(...text.split(/(\{[^}]*\})/).filter(Boolean).map((part) => {
      if (!part.startsWith("{") || !inline.length) return part;
      const child = inline.shift();
      child.textContent = part.slice(1, -1);
      return child;
    }));
  };

  const apply = (scope) => {
    if (language === "en") return;
    const walker = document.createTreeWalker(scope, NodeFilter.SHOW_TEXT);
    const loose = [];
    const sentences = new Set();
    while (walker.nextNode()) {
      const node = walker.currentNode;
      const parent = node.parentElement;
      if (!/\p{L}/u.test(node.data) || !parent || parent.closest(SKIP)) continue;
      const owner = INLINE.has(parent.tagName) ? parent.parentElement : parent;
      if (isSentence(owner)) sentences.add(owner);
      else loose.push(node);
    }
    loose.forEach((node) => {
      node.data = node.data.match(/^\s*/)[0] + translate(tidy(node.data)) + node.data.match(/\s*$/)[0];
    });
    sentences.forEach(fillSentence);
    scope.querySelectorAll("[aria-label], img[alt]").forEach((element) => {
      if (element.closest("[translate='no']")) return;
      ["aria-label", "alt"].forEach((name) => {
        const value = element.getAttribute(name);
        if (value) element.setAttribute(name, translate(value));
      });
    });
  };

  const choose = (code) => {
    try { localStorage.setItem(STORE, code); } catch { /* the address carries it instead */ }
    const url = new URL(location.href);
    url.searchParams.delete("lang");
    if (remembered() !== code) url.searchParams.set("lang", code);
    if (url.href === location.href) location.reload();
    else location.replace(url);
  };

  const buildMenu = (holder) => {
    const button = document.createElement("button");
    button.type = "button";
    button.className = "lang__button";
    button.setAttribute("aria-expanded", "false");
    button.setAttribute("aria-label", `${translate("Language")}: ${LANGUAGES[language]}`);
    button.innerHTML = '<svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" aria-hidden="true"><circle cx="12" cy="12" r="9"/><path d="M3 12h18M12 3c3 3 3 15 0 18M12 3c-3 3-3 15 0 18"/></svg>';
    const code = document.createElement("span");
    code.textContent = language.slice(0, 2).toUpperCase();
    code.setAttribute("aria-hidden", "true");
    button.append(code);

    const list = document.createElement("ul");
    list.className = "lang__list";
    list.hidden = true;
    Object.entries(LANGUAGES).forEach(([key, name]) => {
      const item = document.createElement("li");
      const option = document.createElement("button");
      option.type = "button";
      option.lang = key;
      option.textContent = name;
      if (key === language) option.setAttribute("aria-current", "true");
      option.addEventListener("click", () => choose(key));
      item.append(option);
      list.append(item);
    });

    const show = (open) => {
      list.hidden = !open;
      button.setAttribute("aria-expanded", String(open));
    };
    button.addEventListener("click", () => show(list.hidden));
    document.addEventListener("click", (event) => { if (!holder.contains(event.target)) show(false); });
    holder.addEventListener("focusout", (event) => { if (event.relatedTarget && !holder.contains(event.relatedTarget)) show(false); });
    holder.addEventListener("keydown", (event) => {
      if (event.key !== "Escape" || list.hidden) return;
      show(false);
      button.focus();
    });
    holder.append(button, list);
  };

  const parsed = new Promise((resolve) => {
    if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", resolve, { once: true });
    else resolve();
  });

  let loaded = Promise.resolve();
  if (language !== "en") {
    root.classList.add("is-translating");
    loaded = fetch(new URL(`i18n/${language}.json`, base))
      .then((response) => (response.ok ? response.json() : {}))
      .then((table) => { words = table; })
      .catch(() => { /* English stays */ });
    if (FONTS[language]) {
      const sheet = document.createElement("link");
      sheet.rel = "stylesheet";
      sheet.href = `https://fonts.googleapis.com/css2?family=${FONTS[language]}&display=swap`;
      document.head.append(sheet);
    }
    setTimeout(() => root.classList.remove("is-translating"), 2500);
  }

  const ready = Promise.all([parsed, loaded]).then(() => {
    apply(document.body);
    document.title = translate(document.title);
    const description = document.querySelector('meta[name="description"]');
    if (description) description.content = translate(description.content);
    document.querySelectorAll("[data-language]").forEach(buildMenu);
    root.classList.remove("is-translating");
  });

  window.shobatI18n = { language, ready, translate, missing };
})();
