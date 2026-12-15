const matrix = [
  [1, 2],
  [3, 4]
];
let sum = 0;
for (let r = 0; r < matrix.length; r++) {
  for (let c = 0; c < matrix[r].length; c++) {
    sum += matrix[r][c];
  }
}
console.log("Matrix sum:", sum);
