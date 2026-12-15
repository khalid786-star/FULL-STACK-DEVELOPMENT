// Simple Node.js helper checking whether a score meets pass threshold.
function isPassingScore(marks, passLimit = 35) {
  return typeof marks === "number" && marks >= passLimit;
}

console.log("Score 72 pass:", isPassingScore(72));
console.log("Score 28 pass:", isPassingScore(28));
