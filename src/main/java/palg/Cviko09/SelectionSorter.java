package palg.Cviko09;

import palg.Messages.Message;

public class SelectionSorter extends Sorter
{
    @Override
    public void sort(Message[] messages)
    {
        for(int h=0; h<messages.length; h++){
            var min = minIndex(messages,h);
            swap(messages,h,min);
        }
    }

    private int minIndex(Message[] messages,int start){
        int min = start;
        for (int i=start; i <messages.length; i++){
            if(messages[i].compareTo(messages[min]) < 0){
                min = i;
            }
        }
        return min;
    }
}
