import java.util.Arrays;
public class SortArgs {
    public static void sort(String[] args) {
        if (args.length != 4){
            System.out.println("error");
            return;
        }

        int[] ar  = new int[args.length];
            try{
                for (int i = 0; i < args.length; i++){
                    ar[i] = Integer.parseInt(args[i]);
                }
            }catch(NumberFormatException e){
                System.out.println("error");
                return;
            }
            Arrays.sort(ar);
            for (int i = 0; i < ar.length; i++) {
                System.out.print(ar[i]);
                if (i < ar.length - 1) System.out.print(" ");
            }
         System.out.println();
        }
}