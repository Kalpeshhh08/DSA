class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() -1 ;
        int j = b.length() -1;

        int carry = 0;
        int sum;
        
        StringBuilder result = new StringBuilder();

        while(i>= 0 || j >=0 || carry >0){
            int dig1 = 0 ;
            int dig2 = 0;

            if(i >=0){
                dig1 = a.charAt(i) - '0';
                i--;
            }

            if(j >=0){
                dig2 = b.charAt(j) - '0';
                j--;
            }

            sum = dig1 + dig2 +carry ;

            result.append(sum % 2) ;
            carry = sum / 2 ;
        }
        return result.reverse().toString();
    }
}