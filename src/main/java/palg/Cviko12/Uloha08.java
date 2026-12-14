package palg.Cviko12;

import java.nio.charset.StandardCharsets;
import java.text.Normalizer;

public class Uloha08
{
    public static void main(String[] args)
    {
        String a = "práce";
        String b = "práce";

        // TODO: Co se vypíše?
        if(a.equals(b))
            System.out.println("OK");
        else
            System.out.println("NOT OK");
        String aNorm= Normalizer.normalize(a, Normalizer.Form.NFC);
        String bNorm= Normalizer.normalize(b, Normalizer.Form.NFC);

        if(aNorm.equals(bNorm))
            System.out.println("OK");
        else
            System.out.println("NOT OK");

    }
}
