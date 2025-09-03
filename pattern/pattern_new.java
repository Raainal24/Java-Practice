public class pattern_new {
    public static void main(String[] args)
    {
        for (int a=65;a<=70;a++)
        {

            for (int i=65;i<=a;i++)
            {
                char ch=(char)i;
                System.out.print(ch);
            }
            System.out.println("");
        }

        for (int a=70;a>=65;a--)
        {

            for (int i=65;i<=a;i++)
            {
                char ch=(char)i;
                System.out.print(ch);
            }
            System.out.println("");
        }
    }
    
}
