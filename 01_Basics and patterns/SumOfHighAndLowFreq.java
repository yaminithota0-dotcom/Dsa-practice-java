public class SumOfHighAndLowFreq {
    public static void main(String[] args) {
        String str = "aabbbccccddddd";
        int[] freq = new int[26];

        for (char c : str.toCharArray()) {
            freq[c - 'a']++;
        }

        int maxFreq = 0;
        int minFreq = Integer.MAX_VALUE;

        for (int f : freq) {
            if (f > 0) {
                maxFreq = Math.max(maxFreq, f);
                minFreq = Math.min(minFreq, f);
            }
        }

        int sum = maxFreq + minFreq;
        System.out.println("Sum of highest and lowest frequency: " + sum);
    }
}
