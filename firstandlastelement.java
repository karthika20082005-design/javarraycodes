import java.util.*;
public class firstandlastelement
{
    public static void main(String[] args)
    {
        ArrayList<String> list=new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");
        list.add("Elderberry");
        System.out.println(list.get(0));
        System.out.println(list.get(list.size()-1));
    }
}
