class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> m = new HashMap<>();
        Queue<Integer> q = new LinkedList<>(); // stores indices of viable answers

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // If character is seen for the first time, add its index to the queue
            if (!m.containsKey(ch)) {
                q.add(i);
            }

            // Increment the frequency of the character
            m.put(ch, m.getOrDefault(ch, 0) + 1);

            // Remove indices from the front of the queue whose characters are no longer unique
            while (!q.isEmpty() && m.get(s.charAt(q.peek())) > 1) {
                q.remove();
            }
        }

        // If queue is empty, no unique character exists; otherwise return the front index
        return q.isEmpty() ? -1 : q.peek();
    }
}