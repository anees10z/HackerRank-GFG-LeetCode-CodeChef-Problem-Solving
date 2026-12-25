class Solution {
   public int bulbSwitch(int n) {
       return (int) Math.sqrt(n);
   }
}
// Brute force
// class Solution {
//     public int bulbSwitch(int n) {
//         if (n == 0)
//             return 0;
//         if (n == 1 || n == 2 || n == 3)
//             return 1;

//         boolean[] bulbs = new boolean[n + 1];
//         int count = 0;

//         for (int i = 1; i <= n; i++) {
//             for (int j = i; j < n + 1; j += i) {
//                 if (i == 1) {
//                     bulbs[j] = true;
//                 } else if (i == 2) {
//                     bulbs[j] = false;
//                 } else if (i == 3) {
//                     if (bulbs[j])
//                         bulbs[j] = false;
//                     else
//                         bulbs[j] = true;
//                 } else if (i == n) {
//                     if (bulbs[n]) {
//                         bulbs[n] = false;
//                     } else
//                         bulbs[n] = true;
//                     break;
//                 } else {
//                     if (bulbs[j]) {
//                         bulbs[j] = false;
//                     } else
//                         bulbs[j] = true;
//                 }
//             }
//         }

//         for (boolean on : bulbs) {
//             if (on)
//                 count++;
//         }

//         return count;
//     }
// }
