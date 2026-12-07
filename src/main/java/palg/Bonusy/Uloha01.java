package palg.Bonusy;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Uloha01
{
    public static void main(String[] args) throws IOException
    {
        Path path = Paths.get(System.getProperty("user.dir"),"input", "allWords.txt");
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        String[] words = lines.toArray(new String[0]);
        printAnagrams(words);
    }

    // TODO: Doplň metodu, která bude ze vstupu vybírat dvojice slov, které jsou přesmyčkami
    //  (např. reklama <-> karamel)
    public static void printAnagrams(String[] words)
    {
        HashMap<String, ArrayList<String>> hashMap = new HashMap<>();
        for(var w1 : words){
            var h1 = Utils.sortString(w1);
            if(hashMap.containsKey(h1)){
                hashMap.get(h1).add(w1);
            } else{
                var list = new ArrayList<String>();
                list.add(w1);
                hashMap.put(h1,list);
            }
        }
        for(var list: hashMap.values()){
            if(list.size() == 1)
                continue;
            for (var p : list)
                System.out.println(p);
            System.out.println();
        }
    }
}
