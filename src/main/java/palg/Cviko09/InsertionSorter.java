package palg.Cviko09;


import palg.Messages.Message;

public class InsertionSorter extends Sorter
{
    @Override
    public void sort(Message[] messages)
    {
        for(int h = 0; h <messages.length; h++){
            int i=h;
            while(i > 0 && messages[i].compareTo(messages[i-1]) < 0 ){
                swap(messages,i,i-1);
                i--;
            }
        }
    }
}
