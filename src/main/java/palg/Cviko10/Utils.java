package palg.Cviko10;

public class Utils {

    public static <T extends Comparable<T>> void merge(
            T[] source1,
            T[] source2,
            T[] target,
            int targetStart)
    {
        int next1 = 0;
        int next2 = 0;
        for(int i=0; i<source1.length + source2.length; i++){
            if(next1 >= source1.length){
                target[targetStart+i] = source2[next2];
                next2++;
            } else if(next2 >= source2.length){
                target[targetStart+i] = source1[next1];
                next1++;
            } else if(source1[next1].compareTo(source2[next2]) < 0){
                target[targetStart+i] = source1[next1];
                next1++;
            } else {
                target[targetStart+i] = source2[next2];
                next2++;
            }
        }
    }
}
