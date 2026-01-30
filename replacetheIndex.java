public class replacetheIndex{
    static String toReplace(String s){
        String[] wrd=s.split(" ");
        String[] res=new String[wrd.length];
        for(String st:wrd){
            for(int i=0;i<st.length();i++){
                char c=st.charAt(i);
                if(Character.isDigit(c)){
                    int index=c-'0';
                    String str=st.replace(c+"","");
                    res[index]=str;
                }
            }
        }
        return String.join(" ",res);
    }
    public static void main(String args[]){
        String s="is1 this0 test3 a2";
        System.out.print(toReplace(s));
    }
}