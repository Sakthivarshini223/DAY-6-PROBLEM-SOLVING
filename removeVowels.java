public class removeVowels{
    static String toRemove(String str){
        int count=0;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if("aeiouAEIOU".indexOf(c)!=-1){
                for(int j=0;j<str.length();j++){
                    if(i!=j&&c==str.charAt(j)){
                        count++;
                    }
                }
                if(count>0){
                    sb.append(c);
                    count=0;
                }
            }
            else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static void main(String args[]){
        String str="Cat";
        System.out.print(toRemove(str));
    }
}