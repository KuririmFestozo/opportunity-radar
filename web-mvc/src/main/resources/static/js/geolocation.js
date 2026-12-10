// Browser geolocation only after explicit user gesture.
// Coordinates rounded to ~1 km: no raw GPS precision is stored in our database.
(() => {
  const tr = (pt, en) => document.documentElement.lang.startsWith("en") ? en : pt;
  const btn = document.getElementById("geo-button");
  const form = document.getElementById("radar-filters");
  const status = document.getElementById("geo-status");
  if (!btn || !form || !status) return;
  btn.addEventListener("click", () => {
    if (!navigator.geolocation) {
      status.textContent = tr("Este navegador não oferece geolocalização.", "This browser does not support geolocation.");
      return;
    }
    btn.disabled = true;
    status.textContent = tr("Solicitando permissão para usar sua localização...", "Requesting location permission...");
    navigator.geolocation.getCurrentPosition(
      (position) => {
        document.getElementById("geo-lat").value = position.coords.latitude.toFixed(2);
        document.getElementById("geo-lon").value = position.coords.longitude.toFixed(2);
        document.getElementById("sort-select").value = "distance";
        status.textContent = tr("Localização aproximada pronta. Ordenando por proximidade...", "Approximate location ready. Sorting by proximity...");
        btn.disabled = false;
        form.requestSubmit();
      },
      (error) => {
        const reasons = {
          1: tr("Permissão de localização negada.", "Location permission denied."),
          2: tr("Localização indisponível no dispositivo.", "Location unavailable on this device."),
          3: tr("Tempo esgotado para obter a posição.", "Location request timed out.")
        };
        status.textContent = reasons[error.code] || tr("Não foi possível acessar sua localização.", "Could not access your location.");
        btn.disabled = false;
      },
      { enableHighAccuracy: false, maximumAge: 300000, timeout: 10000 }
    );
  });
})();
