document.getElementById("presenceForm").addEventListener("submit", function(e) {
  e.preventDefault();

  let nom = document.getElementById("nom").value;
  let message = document.getElementById("message");

  if(nom.trim() !== "") {
    message.textContent = nom + " est marqué présent ✅";
    message.style.color = "green";
  } else {
    message.textContent = "Veuillez entrer un nom ❌";
    message.style.color = "red";
  }

  document.getElementById("nom").value = "";
});
