// Subproblema:  dp[i] = máximo dinero robable considerando las casas 0..i
// Recurrencia:  dp[i] = max(dp[i-1], dp[i-2] + nums[i])
//               - No robar casa i → heredar dp[i-1]
//               - Robar casa i    → sumar nums[i] al mejor resultado sin la casa anterior
// Casos base:   dp[0] = nums[0]
//               dp[1] = max(nums[0], nums[1])
// Tiempo:       O(n)
// Espacio:      O(n) → optimizable a O(1) usando solo dos variables

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        // Caso borde: una sola casa
        if (n == 1) return nums[0];

        // Tabla DP
        int[] dp = new int[n];

        // Casos base
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            // Robar casa i  →  dp[i-2] + nums[i]
            // Saltarla      →  dp[i-1]
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        // La respuesta está en el último índice
        return dp[n - 1];
    }
}