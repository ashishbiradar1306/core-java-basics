package strings;

class CountSpecialCharacters{
    public static void main(String[]args){
        String str = "Ashish123!@#";
        int alphaCount=0, digitCount=0, specialSymbolCount=0;
        for(int i=0; i<str.length(); i++){
            if((str.charAt(i) >= 'a' && str.charAt(i) <= 'z') || (str.charAt(i) >= 'A' && str.charAt(i) <='Z')){
                alphaCount++;
            } else if ((str.charAt(i) >= '0' && str.charAt(i) <= '9')) {
                digitCount++;
            }else{
                specialSymbolCount++;
            }
        }
        System.out.println("Alphabet count :"+alphaCount);
        System.out.println("Digit count :"+digitCount);
        System.out.println("Special symbol count :"+specialSymbolCount);
    }
}