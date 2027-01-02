/* The tutorial: practice screens you press through, and Sobat, who eats a bite per finished lesson. */
(() => {
  const T = (text) => window.shobatI18n.translate(text);
  const reducedMotion = window.matchMedia("(prefers-reduced-motion: reduce)");
  const $ = (selector, scope = document) => scope.querySelector(selector);
  const $$ = (selector, scope = document) => [...scope.querySelectorAll(selector)];
  const STORE = "shobatdrive:guide";

  const make = (tag, className, text) => {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (text !== undefined) node.textContent = text;
    return node;
  };

  /*
   * A screen is a title, an accent colour and a list of parts. Fields, switches and buttons are
   * pressed in order; the next one blinks. The last button of a screen opens the next screen.
   */
  const field = (label, value) => ({ kind: "field", label, value });
  const toggle = (label) => ({ kind: "toggle", label });
  const button = (label) => ({ kind: "button", label });
  const note = (text) => ({ kind: "note", text });

  const installed = { title: "App installed", tone: "mint", sobat: true, parts: [button("Open")] };
  const INSTALL = {
    android: [
      { title: "ShobatDrive-arm64-v8a.apk", tone: "sky", parts: [note("Download finished"), button("Open")] },
      { title: "Install unknown apps", tone: "apricot", parts: [toggle("Allow from this source"), button("Install")] },
      installed,
    ],
    windows: [
      { title: "ShobatDrive.msi", tone: "sky", parts: [note("Download finished"), button("Open")] },
      { title: "Windows protected your PC", tone: "sky", parts: [button("More info")] },
      { title: "Windows protected your PC", tone: "sky", parts: [note("ShobatDrive.msi"), button("Run anyway")] },
      installed,
    ],
    macos: [
      { title: "ShobatDrive.dmg", tone: "sky", parts: [button("Drag to Applications")] },
      { title: "Terminal", tone: "orchid", parts: [field("Command", "xattr -dr com.apple…"), button("Run")] },
      installed,
    ],
    linux: [
      { title: "ShobatDrive.AppImage", tone: "sky", parts: [note("Download finished"), button("Properties")] },
      { title: "Properties", tone: "apricot", parts: [toggle("Allow running as a program"), button("Open")] },
      installed,
    ],
  };

  const SCREENS = {
    keys: [
      { title: "my.telegram.org", tone: "sky", parts: [field("Phone number", "+1 555 0100"), button("Next")] },
      { title: "my.telegram.org", tone: "sky", parts: [button("API development tools")] },
      { title: "Create an app", tone: "sky", parts: [field("App name", "My drive"), field("Short name", "mydrive"), button("Create")] },
      { title: "Your keys", tone: "mint", parts: [field("api_id", "1234567"), field("api_hash", "0a1b2c3d4e5f…"), button("Copy both")] },
    ],
    enter: [
      { title: "ShobatDrive", tone: "rose", sobat: true, parts: [button("Get started")] },
      { title: "API access", tone: "sky", parts: [field("API ID", "1234567"), field("API hash", "0a1b2c3d4e5f…"), button("Continue")] },
    ],
    signin: [
      { title: "Your number", tone: "orchid", parts: [field("Phone number", "+1 555 0100"), button("Send code")] },
      { title: "Enter the code", tone: "orchid", parts: [field("Code", "12345"), button("Verify")] },
      { title: "Your drive is ready", tone: "mint", sobat: true, parts: [button("Continue")] },
    ],
    diet: [
      { title: "Backup", tone: "apricot", parts: [toggle("Camera (DCIM)"), toggle("Pictures"), toggle("Wi-Fi only"), button("Finish setup")] },
    ],
    lock: [
      { title: "Security", tone: "sky", parts: [toggle("Encrypt uploads")] },
      { title: "Encryption", tone: "sky", parts: [field("Passphrase", "••••••••••••"), field("Repeat passphrase", "••••••••••••"), button("Continue")] },
      {
        title: "Which hint is the clever one?", tone: "orchid", quiz: [
          ["It is mango123", "That is the passphrase itself. Now everybody has it."],
          ["Our road trip song", null],
          ["password", "Thieves try that one before breakfast."],
        ],
      },
    ],
    back: [
      { title: "Choose a drive", tone: "rose", parts: [button("ShobatDrive")] },
      { title: "Encrypted files found", tone: "apricot", parts: [button("Open settings")] },
      { title: "Restore encryption key", tone: "sky", parts: [field("Passphrase", "••••••••••••"), button("Restore")] },
      { title: "Everything is back", tone: "mint", photos: true, parts: [button("Hooray")] },
    ],
  };

  const YUM = ["Yum.", "Nom nom.", "Delicious.", "Crunchy.", "More, please.", "My compliments to the chef."];
  const OOPS = ["That tickles. Try the blinking one.", "Close! The blinking one.", "Sobat points at the blinking one."];
  const DONE = {
    get: "Installed. That was the whole first bite.",
    keys: "Two shiny keys. Keep them to yourself.",
    enter: "Keys accepted. They taste like metal.",
    signin: "You are in. I saved you a seat.",
    diet: "Photos for breakfast, every day.",
    feed: "Burp. Pardon me.",
    lock: "Locked. Even I cannot peek.",
    back: "Everything came back. Magic, or backups.",
  };
  const SNACKS = [
    { art: "photos/orange-puffer.webp", name: "holiday.jpg" },
    { art: "tiles/pdf.svg", name: "thesis-final-v7.pdf" },
    { art: "tiles/film.svg", name: "wedding-full.mov" },
  ];

  const start = () => {
    const bites = $$("[data-bite]");
    const keys = bites.map((bite) => bite.dataset.bite);
    const dock = $("[data-dock]");
    const says = $("[data-says]");
    const trail = $("[data-dock-bites]");
    const finale = $("[data-finale]");
    let eaten = new Set();
    try { eaten = new Set(JSON.parse(localStorage.getItem(STORE) || "[]").filter((key) => keys.includes(key))); } catch { /* start fresh */ }

    const save = () => {
      try { localStorage.setItem(STORE, JSON.stringify([...eaten])); } catch { /* progress lasts for this visit */ }
    };
    const say = (text) => { says.textContent = T(text); };
    let yum = 0;
    let oops = 0;

    const chomp = () => {
      if (reducedMotion.matches) return;
      $$(".dock__sobat, [data-hero-buddy]").forEach((node) => node.animate(
        [{ transform: "none" }, { transform: "scale(1.18, 0.82)" }, { transform: "scale(0.9, 1.14)" }, { transform: "none" }],
        { duration: 460, easing: "cubic-bezier(0.34, 1.56, 0.64, 1)" },
      ));
    };

    const confetti = () => {
      if (reducedMotion.matches) return;
      const colors = ["--rose", "--sky", "--mint", "--orchid", "--apricot", "--cherry"];
      const layer = make("div", "confetti");
      layer.setAttribute("aria-hidden", "true");
      document.body.append(layer);
      const falls = Array.from({ length: 70 }, (_, index) => {
        const piece = make("i");
        piece.style.left = `${Math.random() * 100}%`;
        piece.style.background = `var(${colors[index % colors.length]})`;
        layer.append(piece);
        return piece.animate(
          [{ transform: "translateY(-10vh) rotate(0)" }, { transform: `translate(${Math.random() * 160 - 80}px, 110vh) rotate(${Math.random() * 1080}deg)` }],
          { duration: 1800 + Math.random() * 1600, delay: Math.random() * 500, easing: "cubic-bezier(0.3, 0.2, 0.7, 1)", fill: "both" },
        ).finished;
      });
      Promise.allSettled(falls).then(() => layer.remove());
    };

    const marks = bites.map((bite, index) => {
      const item = make("li");
      const link = make("a");
      link.href = `#${bite.id}`;
      item.append(link);
      trail.append(item);
      return { link, name: `${index + 1}. ${$(".bite__title", bite).textContent}` };
    });

    const paint = () => {
      marks.forEach(({ link, name }, index) => {
        const done = eaten.has(keys[index]);
        link.classList.toggle("is-eaten", done);
        link.setAttribute("aria-label", done ? `${name}, ${T("eaten")}` : name);
      });
      bites.forEach((bite) => bite.classList.toggle("is-eaten", eaten.has(bite.dataset.bite)));
      const full = eaten.size === keys.length;
      finale.classList.toggle("is-won", full);
      document.documentElement.style.setProperty("--full", String(eaten.size / keys.length));
    };

    const finish = (key, stage) => {
      const first = !eaten.has(key);
      eaten.add(key);
      save();
      paint();
      chomp();
      say(DONE[key]);

      const screen = make("div", "sim__screen sim__screen--done");
      const cheer = make("p", "sim__cheer", T("Bite eaten!"));
      cheer.tabIndex = -1;
      const after = bites[keys.indexOf(key) + 1];
      const next = make("a", "key key--ink", T(after ? "Next bite" : "See your certificate"));
      next.href = after ? `#${after.id}` : "#finale";
      const again = make("button", "sim__again", T("Play again"));
      again.type = "button";
      again.addEventListener("click", () => stage.replay());
      const art = document.createElementNS("http://www.w3.org/2000/svg", "svg");
      art.setAttribute("viewBox", "0 0 400 420");
      art.setAttribute("aria-hidden", "true");
      art.classList.add("sim__sobat");
      art.innerHTML = '<use href="#sobat"/>';
      screen.append(art, cheer, next, again);
      stage.show(screen, "mint");
      cheer.focus({ preventScroll: true });
      if (first && eaten.size === keys.length) confetti();
    };

    const sobatArt = () => {
      const art = document.createElementNS("http://www.w3.org/2000/svg", "svg");
      art.setAttribute("viewBox", "0 0 400 420");
      art.setAttribute("aria-hidden", "true");
      art.classList.add("sim__sobat");
      art.innerHTML = '<use href="#sobat"/>';
      return art;
    };

    /* One phone per lesson. `show` swaps the screen; `replay` starts the lesson again. */
    const buildStage = (holder) => {
      const phone = make("div", "handset handset--sim");
      const sim = make("div", "sim");
      const head = make("p", "sim__label", T("Practice screen"));
      sim.append(head);
      phone.append(sim);
      holder.append(phone);
      const stage = {
        show: (screen, tone) => {
          $(".sim__screen", sim)?.remove();
          sim.dataset.tone = tone;
          sim.append(screen);
        },
      };
      return stage;
    };

    const play = (key, stage, screens, index = 0, focus = false) => {
      stage.replay = () => play(key, stage, screens, 0, true);
      const spec = screens[index];
      const advance = () => {
        if (index + 1 < screens.length) {
          say(YUM[yum++ % YUM.length]);
          play(key, stage, screens, index + 1, true);
        } else {
          finish(key, stage);
        }
      };

      const screen = make("div", "sim__screen");
      if (spec.sobat) screen.append(sobatArt());
      /* A file name breaks before its ending, not inside it. */
      screen.append(make("p", "sim__title", T(spec.title).replace(/\.(?=\w+$)/, "\u200b.")));
      if (spec.photos) {
        const grid = make("div", "sim__photos");
        ["windy-hair", "folds", "tulip", "red-suit", "bubbles", "concrete"].forEach((name) => {
          const image = new Image();
          image.src = `../assets/photos/${name}.webp`;
          image.alt = "";
          grid.append(image);
        });
        screen.append(grid);
      }

      if (spec.quiz) {
        spec.quiz.forEach(([answer, reply]) => {
          const option = make("button", "sim__option", T(answer));
          option.type = "button";
          option.addEventListener("click", () => {
            if (!reply) {
              say("Clever. Useless to thieves, obvious to you.");
              advance();
              return;
            }
            option.classList.add("is-wrong");
            say(reply);
          });
          screen.append(option);
        });
        stage.show(screen, spec.tone);
        if (focus) $(".sim__option", screen).focus({ preventScroll: true });
        return;
      }

      const controls = [];
      const light = (move) => {
        const next = controls.find((control) => !control.done);
        controls.forEach((control) => control.node.classList.toggle("is-next", control === next));
        if (move && next) next.node.focus({ preventScroll: true });
      };

      spec.parts.forEach((part) => {
        if (part.kind === "note") {
          screen.append(make("p", "sim__note", T(part.text)));
          return;
        }
        const node = make("button", `sim__${part.kind}`);
        node.type = "button";
        const label = make("span", "sim__name", T(part.label));
        node.append(label);
        if (part.kind === "field") node.append(make("span", "sim__value"));
        if (part.kind === "toggle") {
          node.setAttribute("role", "switch");
          node.setAttribute("aria-checked", "false");
          node.append(make("span", "sim__switch"));
        }
        const control = { node, done: false };
        controls.push(control);
        node.addEventListener("click", () => {
          const next = controls.find((candidate) => !candidate.done);
          if (control !== next) {
            if (!control.done) say(OOPS[oops++ % OOPS.length]);
            return;
          }
          control.done = true;
          node.classList.add("is-done");
          if (part.kind === "field") $(".sim__value", node).textContent = part.value;
          if (part.kind === "toggle") node.setAttribute("aria-checked", "true");
          if (controls.every((candidate) => candidate.done)) {
            light(false);
            setTimeout(advance, part.kind === "button" || reducedMotion.matches ? 0 : 420);
          } else {
            say(YUM[yum++ % YUM.length]);
            light(true);
          }
        });
        screen.append(node);
      });
      stage.show(screen, spec.tone);
      light(focus);
    };

    /* Lesson six: snacks are dragged into Sobat, or pressed. */
    const playFeed = (stage, focus = false) => {
      stage.replay = () => playFeed(stage, true);
      const screen = make("div", "sim__screen sim__screen--feed");
      screen.append(make("p", "sim__title", T("Files")));
      const mouth = make("div", "sim__mouth");
      mouth.append(sobatArt());
      const plate = make("div", "sim__plate");
      let left = SNACKS.length;

      const eat = (snack, name) => {
        if (snack.disabled) return;
        snack.disabled = true;
        snack.classList.add("is-gone");
        left -= 1;
        says.textContent = `${T("Uploaded:")} ${name}`;
        if (!reducedMotion.matches) {
          mouth.animate([{ transform: "none" }, { transform: "scale(1.16, 0.84)" }, { transform: "none" }], { duration: 360, easing: "ease-out" });
        }
        if (left) $(".sim__snack:not([disabled])", plate).focus({ preventScroll: true });
        else setTimeout(() => finish("feed", stage), reducedMotion.matches ? 0 : 500);
      };

      SNACKS.forEach(({ art, name }) => {
        const snack = make("button", "sim__snack");
        snack.type = "button";
        const image = new Image();
        image.src = `../assets/${art}`;
        image.alt = "";
        image.draggable = false;
        snack.append(image, make("span", "", name));
        let from = null;
        let moved = false;
        snack.addEventListener("pointerdown", (event) => {
          from = { x: event.clientX, y: event.clientY };
          moved = false;
          snack.setPointerCapture(event.pointerId);
        });
        snack.addEventListener("pointermove", (event) => {
          if (!from) return;
          const x = event.clientX - from.x;
          const y = event.clientY - from.y;
          if (Math.hypot(x, y) > 6) moved = true;
          if (moved) snack.style.transform = `translate(${x}px, ${y}px) rotate(${x / 12}deg)`;
        });
        const drop = (event) => {
          if (!from) return;
          from = null;
          snack.style.transform = "";
          if (!moved || event.type === "pointercancel") return;
          const box = mouth.getBoundingClientRect();
          const inside = event.clientX > box.left && event.clientX < box.right && event.clientY > box.top && event.clientY < box.bottom;
          if (inside) eat(snack, name);
          else say("Missed! Aim for the mouth.");
        };
        snack.addEventListener("pointerup", drop);
        snack.addEventListener("pointercancel", drop);
        snack.addEventListener("click", () => {
          if (moved) { moved = false; return; }
          eat(snack, name);
        });
        plate.append(snack);
      });
      screen.append(mouth, plate);
      stage.show(screen, "rose");
      if (focus) $(".sim__snack", plate).focus({ preventScroll: true });
    };

    const stages = Object.fromEntries(bites.map((bite) => [bite.dataset.bite, buildStage($("[data-stage]", bite))]));

    const tabs = $$("[data-device]");
    const pickDevice = (device, focus) => {
      tabs.forEach((tab) => {
        const on = tab.dataset.device === device;
        tab.setAttribute("aria-selected", String(on));
        tab.tabIndex = on ? 0 : -1;
        document.getElementById(tab.getAttribute("aria-controls")).hidden = !on;
        if (on && focus) tab.focus();
      });
      play("get", stages.get, INSTALL[device]);
    };
    tabs.forEach((tab, index) => {
      tab.addEventListener("click", () => pickDevice(tab.dataset.device));
      tab.addEventListener("keydown", (event) => {
        const forward = document.documentElement.dir === "rtl" ? "ArrowLeft" : "ArrowRight";
        const backward = forward === "ArrowLeft" ? "ArrowRight" : "ArrowLeft";
        const to = { [forward]: index + 1, [backward]: index - 1, Home: 0, End: tabs.length - 1 }[event.key];
        if (to === undefined) return;
        event.preventDefault();
        pickDevice(tabs[(to + tabs.length) % tabs.length].dataset.device, true);
      });
    });
    const agent = navigator.userAgent;
    pickDevice(/android/i.test(agent) ? "android" : /windows/i.test(agent) ? "windows" : /mac os/i.test(agent) && !/iphone|ipad/i.test(agent) ? "macos" : /linux/i.test(agent) ? "linux" : "android");

    Object.entries(SCREENS).forEach(([key, screens]) => play(key, stages[key], screens));
    playFeed(stages.feed);

    $("[data-restart]").addEventListener("click", () => {
      eaten.clear();
      save();
      paint();
      pickDevice($('[data-device][aria-selected="true"]').dataset.device);
      Object.entries(SCREENS).forEach(([key, screens]) => play(key, stages[key], screens));
      playFeed(stages.feed);
      say("Hungry again. Shall we?");
      $("#bite-1").scrollIntoView();
    });

    paint();
    say(eaten.size ? "Welcome back. I kept your place." : "Press the blinking button. I am starving.");
    dock.hidden = false;
  };

  const boot = () => window.shobatI18n.ready.then(start);
  if (document.readyState === "loading") document.addEventListener("DOMContentLoaded", boot, { once: true });
  else boot();
})();
