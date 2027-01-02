(() => {
  const reducedMotion = window.matchMedia("(prefers-reduced-motion: reduce)");
  const $ = (selector, scope = document) => scope.querySelector(selector);
  const $$ = (selector, scope = document) => [...scope.querySelectorAll(selector)];

  const whileVisible = (node, onChange) => {
    if (!("IntersectionObserver" in window)) {
      onChange(true);
      return;
    }
    new IntersectionObserver(([entry]) => onChange(entry.isIntersecting), { rootMargin: "80px" }).observe(node);
  };

  const SNACKS = [
    { art: "beach", says: "Yum, holiday.jpg." },
    { art: "pdf", says: "Mmm, thesis-final-v7.pdf." },
    { art: "song", says: "Ooh, that one’s catchy." },
    { art: "zip", says: "Crunchy. What’s in it?" },
    { art: "video", says: "20 GB? I have room." },
    { art: "cat", says: "Another cat photo. Keep them coming." },
    { art: "sheet", says: "Budget.xlsx. Tastes like numbers." },
    { art: "sealed", says: "Locked up. I won’t ask." },
  ];

  const wireBuddy = () => {
    const buddy = $("[data-buddy]");
    const button = $("[data-feed]");
    if (!buddy || !button) return;
    const snack = $("[data-snack]", buddy);
    const art = $("[data-snack-art]", buddy);
    const bubble = $("[data-bubble]");
    const pupils = $("[data-pupils]", buddy);
    let turn = 0;
    let eating = false;

    const say = (text) => {
      bubble.textContent = text;
      if (reducedMotion.matches) return;
      bubble.animate(
        [{ transform: "scale(0.7) rotate(-5deg)" }, { transform: "scale(1.06) rotate(1deg)", offset: 0.6 }, { transform: "none" }],
        { duration: 420, easing: "cubic-bezier(0.34, 1.56, 0.64, 1)" },
      );
    };

    const feed = async () => {
      if (eating) return;
      eating = true;
      const next = SNACKS[turn % SNACKS.length];
      turn += 1;
      art.src = `assets/tiles/${next.art}.svg`;
      await art.decode().catch(() => {});
      buddy.classList.add("is-eating");
      if (!reducedMotion.matches) {
        const lean = turn % 2 ? -14 : 12;
        await snack.animate(
          [
            { transform: `translate(-50%, -115%) rotate(${lean}deg)`, opacity: 0, easing: "ease-out" },
            { transform: `translate(-50%, -12%) rotate(${lean}deg)`, opacity: 1, offset: 0.4, easing: "cubic-bezier(0.5, 0, 0.9, 0.5)" },
            { transform: "translate(-50%, 130%) rotate(0deg)", opacity: 1 },
          ],
          { duration: 1050 },
        ).finished.catch(() => {});
        buddy.animate(
          [
            { transform: "none" },
            { transform: "scale(1.07, 0.9)", offset: 0.25 },
            { transform: "scale(0.95, 1.06)", offset: 0.55 },
            { transform: "none" },
          ],
          { duration: 520, easing: "ease-out" },
        );
      }
      say(next.says);
      setTimeout(() => buddy.classList.remove("is-eating"), 420);
      eating = false;
    };

    button.addEventListener("click", feed);
    buddy.addEventListener("click", feed);

    window.addEventListener("pointermove", (event) => {
      if (event.pointerType === "touch" || reducedMotion.matches) return;
      const box = buddy.getBoundingClientRect();
      if (box.bottom < 0) return;
      const dx = (event.clientX - (box.left + box.width / 2)) / window.innerWidth;
      const dy = (event.clientY - (box.top + box.height * 0.55)) / window.innerHeight;
      const clamp = (value) => Math.max(-1, Math.min(1, value * 2));
      pupils.style.transform = `translate(${clamp(dx) * 9}px, ${clamp(dy) * 11}px)`;
    }, { passive: true });
  };

  const wireRoute = () => {
    const route = $("[data-route]");
    if (!route) return;
    const nodes = $$(".route__node", route);
    const marks = $$(".route__bar span", route);
    const apply = () => {
      route.classList.toggle("is-scrolling", !reducedMotion.matches);
      update();
    };
    let queued = false;
    const update = () => {
      queued = false;
      if (reducedMotion.matches) return;
      const box = route.getBoundingClientRect();
      const travel = box.height - window.innerHeight;
      const progress = travel > 0 ? Math.max(0, Math.min(0.9999, -box.top / travel)) : 0;
      const exact = progress * nodes.length;
      const step = Math.floor(exact);
      route.dataset.step = String(step);
      nodes.forEach((node, index) => node.classList.toggle("is-on", index === step));
      marks.forEach((mark, index) => mark.style.setProperty("--fill", String(Math.max(0, Math.min(1, exact - index)))));
    };
    const queue = () => {
      if (queued) return;
      queued = true;
      requestAnimationFrame(update);
    };
    window.addEventListener("scroll", queue, { passive: true });
    window.addEventListener("resize", queue);
    reducedMotion.addEventListener("change", apply);
    apply();
  };

  const TILES = ["beach", "song", "mountain", "pdf", "cat", "film", "flower", "zip", "noodles", "video", "notes", "city", "record", "folder", "sheet", "sealed"];
  const tile = (name) => {
    const image = new Image();
    image.src = `assets/tiles/${name}.svg`;
    image.alt = "";
    image.decoding = "async";
    image.draggable = false;
    return image;
  };

  const wireWall = () => {
    const wall = $("[data-wall]");
    if (!wall) return;
    const plane = $("[data-wall-plane]", wall);
    const ring = $("[data-ring]", wall);
    const frame = $("[data-wall-window]", wall);
    const pause = $("[data-wall-pause]", wall);
    const effects = $("[data-effects]", wall);

    const COLUMNS = 6;
    for (let column = 0; column < COLUMNS; column += 1) {
      const track = document.createElement("div");
      track.className = "wall__column";
      track.style.setProperty("--c", String(column - (COLUMNS - 1) / 2));
      track.style.setProperty("--speed", `${38 + ((column * 7) % 5) * 5}s`);
      const names = TILES.map((_, index) => TILES[(index * 5 + column * 3) % TILES.length]).slice(0, 6);
      const loop = document.createElement("div");
      loop.className = "wall__loop";
      [...names, ...names].forEach((name) => loop.append(tile(name)));
      track.append(loop);
      plane.append(track);
    }

    const PER_ROW = 12;
    for (let row = 0; row < 2; row += 1) {
      for (let index = 0; index < PER_ROW; index += 1) {
        const item = document.createElement("div");
        item.className = "ring__tile";
        item.style.setProperty("--a", `${(index + row * 0.5) * (360 / PER_ROW)}deg`);
        item.style.setProperty("--row", String(row - 0.5));
        item.append(tile(TILES[(index * 3 + row * 8) % TILES.length]));
        ring.append(item);
      }
    }

    let angle = 0;
    let speed = -0.1;
    let tip = -4;
    let dragging = null;
    let visible = false;
    let paused = reducedMotion.matches;
    let frameId = 0;
    const CRUISE = -0.1;

    const tick = () => {
      frameId = 0;
      if (!visible || wall.dataset.view !== "ring") return;
      if (!dragging) {
        speed += ((paused ? 0 : CRUISE) - speed) * 0.03;
        angle += speed;
        tip += (-4 - tip) * 0.03;
      }
      ring.style.transform = `translateZ(calc(var(--radius) * -0.35)) rotateX(${tip}deg) rotateY(${angle}deg)`;
      frameId = requestAnimationFrame(tick);
    };
    const wake = () => {
      if (!frameId) frameId = requestAnimationFrame(tick);
    };

    const press = (buttons, chosen) => buttons.forEach((button) => button.setAttribute("aria-pressed", String(button === chosen)));

    const setPaused = (next) => {
      paused = next;
      wall.classList.toggle("is-paused", paused);
      pause.textContent = paused ? "Play" : "Pause";
      pause.setAttribute("aria-pressed", String(paused));
    };

    const views = $$("[data-view-set]", wall);
    views.forEach((button) => button.addEventListener("click", () => {
      press(views, button);
      wall.dataset.view = button.dataset.viewSet;
      effects.inert = button.dataset.viewSet === "ring";
      wake();
    }));
    const effectButtons = $$("[data-effect-set]", wall);
    effectButtons.forEach((button) => button.addEventListener("click", () => {
      press(effectButtons, button);
      wall.dataset.effect = button.dataset.effectSet;
    }));
    pause.addEventListener("click", () => setPaused(!paused));

    frame.addEventListener("pointerdown", (event) => {
      if (wall.dataset.view !== "ring") return;
      dragging = { x: event.clientX, y: event.clientY };
      frame.setPointerCapture(event.pointerId);
      wall.classList.add("is-dragging");
    });
    frame.addEventListener("pointermove", (event) => {
      if (!dragging) return;
      const dx = event.clientX - dragging.x;
      const dy = event.clientY - dragging.y;
      dragging = { x: event.clientX, y: event.clientY };
      speed = dx * 0.18;
      angle += speed;
      tip = Math.max(-26, Math.min(16, tip - dy * 0.08));
    });
    const release = () => {
      dragging = null;
      wall.classList.remove("is-dragging");
    };
    frame.addEventListener("pointerup", release);
    frame.addEventListener("pointercancel", release);

    whileVisible(frame, (shown) => {
      visible = shown;
      wall.classList.toggle("is-visible", shown);
      if (shown) wake();
    });
    setPaused(paused);
    $("[data-wall-controls]", wall).hidden = false;
  };

  const wireTabs = (list) => {
    const tabs = $$('[role="tab"]', list);
    const panelOf = (tab) => document.getElementById(tab.getAttribute("aria-controls"));
    const choose = (tab, focus) => {
      tabs.forEach((other) => {
        const on = other === tab;
        other.setAttribute("aria-selected", String(on));
        other.tabIndex = on ? 0 : -1;
        panelOf(other).hidden = !on;
      });
      if (focus) tab.focus();
    };
    tabs.forEach((tab, index) => {
      tab.addEventListener("click", () => choose(tab, false));
      tab.addEventListener("keydown", (event) => {
        const moves = { ArrowRight: index + 1, ArrowLeft: index - 1, Home: 0, End: tabs.length - 1 };
        if (!(event.key in moves)) return;
        event.preventDefault();
        choose(tabs[(moves[event.key] + tabs.length) % tabs.length], true);
      });
    });
    choose(tabs.find((tab) => tab.getAttribute("aria-selected") === "true") || tabs[0], false);
  };

  const wirePrivacy = () => {
    const section = $("[data-privacy]");
    const toggle = section && $("[data-seal-toggle]", section);
    if (!toggle) return;
    const names = $$(".peek__name", section);
    const LETTERS = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";
    let timer = 0;
    toggle.addEventListener("click", () => {
      const sealed = toggle.getAttribute("aria-checked") !== "true";
      toggle.setAttribute("aria-checked", String(sealed));
      section.dataset.sealed = String(sealed);
      clearInterval(timer);
      const target = (node) => (sealed ? node.dataset.cipher : node.dataset.plain);
      if (reducedMotion.matches) {
        names.forEach((node) => { node.textContent = target(node); });
        return;
      }
      let settled = 0;
      timer = setInterval(() => {
        settled += 1;
        names.forEach((node) => {
          const text = target(node);
          node.textContent = [...text]
            .map((letter, index) => (index < settled ? letter : LETTERS[Math.floor(Math.random() * LETTERS.length)]))
            .join("");
        });
        if (settled > 18) clearInterval(timer);
      }, 32);
    });
  };

  const wireIcons = () => {
    const shelf = $("[data-icons]");
    if (!shelf) return;
    const buttons = $$("[data-icon]", shelf);
    const wearers = $$("[data-brand-mark], [data-buddy-badge]");
    buttons.forEach((button) => button.addEventListener("click", () => {
      buttons.forEach((other) => other.setAttribute("aria-pressed", String(other === button)));
      wearers.forEach((image) => {
        image.src = `assets/icons/${button.dataset.icon}.webp`;
        if (reducedMotion.matches) return;
        image.animate(
          [{ transform: "scale(0.4) rotate(-40deg)" }, { transform: "none" }],
          { duration: 480, easing: "cubic-bezier(0.34, 1.56, 0.64, 1)" },
        );
      });
    }));
  };

  const start = () => {
    wireBuddy();
    wireRoute();
    wireWall();
    $$('[role="tablist"]').forEach(wireTabs);
    wirePrivacy();
    wireIcons();
  };

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", start, { once: true });
  } else {
    start();
  }
})();
