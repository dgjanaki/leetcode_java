public class goal_Interpretation{
    public static void main(String[] args) {
        String command = "G()(al)";
      
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ;i < command.length() ; i++){
            if(command.charAt(i)=='(' || command.charAt(i)=='l'){
                continue;
            }
            else if(command.charAt(i)==')'){
               sb.append('o');
               
            }
            
            else if(command.charAt(i)=='a')
                sb.append("al");

            else
                sb.append(command.charAt(i));
        }
        System.out.println(sb);
    }
}
