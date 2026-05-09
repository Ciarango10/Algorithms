// Subproblema:  dp[i] = costo mínimo para llegar al escalón i
// Recurrencia:  dp[i] = cost[i] + min(dp[i-1], dp[i-2])
//               - Llegar desde i-1 → dp[i-1] + cost[i]
//               - Llegar desde i-2 → dp[i-2] + cost[i]
// Casos base:   dp[0] = cost[0]   (pagar el escalón 0 al pisarlo)
//               dp[1] = cost[1]   (pagar el escalón 1 al pisarlo)
// Tiempo:       O(n)
// Espacio:      O(n) → optimizable a O(1) usando solo dos variables

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        // Tabla DP: dp[i] = costo mínimo para salir desde el escalón i
        int[] dp = new int[n];

        // Casos base
        dp[0] = cost[0];
        dp[1] = cost[1];

        for (int i = 2; i < n; i++) {
            // Pagar el escalón actual + el mínimo costo de llegar aquí
            dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
        }

        // El tope está más allá del último escalón:
        // se puede llegar desde n-1 (un paso) o desde n-2 (dos pasos)
        return Math.min(dp[n - 1], dp[n - 2]);
    }
}