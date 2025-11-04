public class DoOp {
    public static String operate(String[] args) {
         if (args.length != 3) {
            return "Error: invalid number of arguments.";
        }
        int a;
        int b;
        try{
            a = Integer.parseInt(args[0]);
            b = Integer.parseInt(args[2]);
        }catch(NumberFormatException e){
            return "Error: operands must be integers";
        }

        String operation = args[1];
        int result;
      
        switch (operation){
            case "+":
                result = a +  b;
                break;
            case "-":
                result = a -  b;
                break;
            case "%":
                if (b == 0){
                    return "Error modulo by zero";
                }
                result =  a %  b;
                break;
            default:
                return "it depend on the input.";
        }
    return String.valueOf(result);
    }
}