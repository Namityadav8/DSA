package IPA_Questions;


// Input: "NaMIt123"
// Output:
// Uppercase: 3
// Lowercase: 2
// Digits: 3
public class basic {
    public static void main(String[] args) {
        String Input = "NaMIt123"; 
        int up = 0;
        int lo = 0;
        int dig = 0;
        for(int i=0;i<Input.length();i++){
            char a = Input.charAt(i);
            if(a>= 'a' && a<='z'){
                lo = lo + 1;
            }else if(a>='A' && a<='Z'){
                up = up + 1;
            }else if(a>='0' && a<='9'){
                dig = dig + 1;
            }
        }

        System.out.println(lo+" "+up+" "+dig);
    }
}
