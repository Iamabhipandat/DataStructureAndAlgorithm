class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (st.length() > 0) {
                char top = st.charAt(st.length() - 1);

                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}