package Lessons.Loops;

/*
	Demonstrates do-while loop
*/
public class Loop4
{
    public static void main (String args[ ])
    {
        int value[] = {0, 1, 2, 3, 5};
        int test;
        int index = 0;

        do
        {
            test = 5 * value[index++];
            System.out.println(value[index]);
        }
        while (test < 15);

        System.out.println("test = " + test);

    }
}

