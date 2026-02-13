// 1_Demonstrate how to use command-line arguments in Java.
public class CommandLine {
    
    public static void main (String[] args)
    {
        for(int i =0; i < args.length; i++)
        {
            System.out.println("Arguments" + i + ":" + args[i]);
        }
    }
}
