if (typeof document !== "undefined") {
  const msg = document.getElementById("greeting");
  if (msg) {
    msg.textContent = "Loaded from external JavaScript file.";
  }
}
