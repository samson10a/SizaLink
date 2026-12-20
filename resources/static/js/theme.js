/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 * Theme preference is stored locally in the visitor's browser.
 */
(() => {
  const key = "sizalink-theme";
  const apply = theme => {
    document.documentElement.dataset.theme = theme;
    const button = document.getElementById("themeToggle");
    if (button) button.innerHTML = theme === "dark" ? "☀ <span>Light mode</span>" : "◐ <span>Dark mode</span>";
  };
  const saved = localStorage.getItem(key);
  const preferred = window.matchMedia && window.matchMedia("(prefers-color-scheme: dark)").matches ? "dark" : "light";
  apply(saved || preferred);
  document.addEventListener("DOMContentLoaded", () => {
    const button = document.getElementById("themeToggle");
    if (button) button.addEventListener("click", () => {
      const next = document.documentElement.dataset.theme === "dark" ? "light" : "dark";
      localStorage.setItem(key, next); apply(next);
    });
  });
})();
