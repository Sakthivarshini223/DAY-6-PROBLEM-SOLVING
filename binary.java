public class binary{
    public static void main(String args[]){
        int num=2;
        String bin="";
       // bin=Integer.toBinaryString(num);
        if(num==0){
            System.out.print("0");
            return;
        }
        while(num>0){
            bin=(num%2)+bin;
            num/=2;
        }
        System.out.print(bin);
    }
}