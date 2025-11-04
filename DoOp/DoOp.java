public class DoOp {
    public static String operate(String[] args) {
         if (args.length != 3) {
            return "Error";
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
            case "*":
                result = a * b;
                break;
            case "/":
                if(b == 0){
                    return "Error";
                }
                result = a / b;
                break;
            case "%":
                if (b == 0){
                    return "Error";
                }
                result =  a %  b;
                break;
            default:
                return "Error";
        }
    return String.valueOf(result);
    }
}