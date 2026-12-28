
  (function () {
    const copyBtn = document.getElementById("copy-btn");
  const linkEl = document.getElementById("short-url-link");
  const statusEl = document.getElementById("copy-status");

  if (!copyBtn) return;

  const labelEl = copyBtn.querySelector(".m3-btn-label");
  const shortUrl = (copyBtn.dataset.shortUrl || (linkEl && linkEl.textContent) || "").trim();

  if (!shortUrl) {
    copyBtn.hidden = true;
  copyBtn.disabled = true;
  copyBtn.setAttribute("aria-disabled", "true");
  return;
  }

  copyBtn.hidden = false;
  copyBtn.disabled = false;
  copyBtn.setAttribute("aria-disabled", "false");

  async function copyText(text) {
    if (navigator.clipboard && window.isSecureContext) {
      await navigator.clipboard.writeText(text);
  return;
  }

  const helper = document.createElement("textarea");
  helper.value = text;
  helper.setAttribute("readonly", "");
  helper.style.position = "fixed";
  helper.style.opacity = "0";
  document.body.appendChild(helper);
  helper.select();
  document.execCommand("copy");
  document.body.removeChild(helper);
  }

  let resetTimer;
  copyBtn.addEventListener("click", async function () {
    if (copyBtn.disabled || copyBtn.hidden) return;

  try {
    await copyText(shortUrl);
  copyBtn.classList.add("is-copied");
  if (labelEl) labelEl.textContent = "Copied";
  statusEl.textContent = "Copied to clipboard.";
  } catch (err) {
    copyBtn.classList.remove("is-copied");
  if (labelEl) labelEl.textContent = "Retry";
  statusEl.textContent = "Clipboard access failed. Copy the link manually.";
  }

  clearTimeout(resetTimer);
  resetTimer = setTimeout(function () {
    copyBtn.classList.remove("is-copied");
  if (labelEl) labelEl.textContent = "Copy";
  statusEl.textContent = "";
  }, 2000);
  });
  })();

