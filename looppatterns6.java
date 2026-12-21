public class looppatterns6{
    public static void main(String[] args) {
        int n=7;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=n ; j++) {
            if ((i==4&&j==1)||(i==5&&j==1)||(i==6&&j==1)||(i==7&&j==1)
            ||(i==3&&j==2)||(i==4&&j==2)||(i==4&&j==3)||(i==2&&j==3)
            ||(i==4&&j==4)||(i==4&&j==5)||(i==4&&j==6)||(i==4&&j==7)
            ||(i==1&&j==4)||(i==2&&j==5)||(i==3&&j==6)||(i==5&&j==7) 
            ||(i==6&&j==7)||(i==7&&j==7)) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
            }
            System.out.println();
        }
    }
}
