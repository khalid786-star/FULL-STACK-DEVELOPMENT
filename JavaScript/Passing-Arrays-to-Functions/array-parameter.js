function sumArray(arr) {
  let total = 0;
  for (const val of arr) {
    total += val;
  }
  return total;
}

console.log("Total:", sumArray([10, 20, 30, 40]));
