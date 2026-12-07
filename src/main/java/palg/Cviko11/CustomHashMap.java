package palg.Cviko11;

import java.util.ArrayList;

public class CustomHashMap
{
    // TODO: Přepracuj tuto třídu, aby navenek fungovala stejně,
    //  ale operace get a put byly výrazně rychlejší

    CustomHashMapNode root = null;

    public Person get(long key)
    {
        CustomHashMapNode current = root;
        if(root == null){
            return null;
        }
        while(key != current.getKey()){
            if(key < current.getKey()){
                if(current.getLeftChild() == null){
                    return null;
                }
                current = current.getLeftChild();
            } else {
                if(current.getRightChild() == null){
                    return null;
                }
                current = current.getRightChild();
            }
        }
        return current.getValue();
    }

    public void put(long key, Person value)
    {
        CustomHashMapNode current = root;
        if(root == null){
            root = new CustomHashMapNode(key,value);
            return;
        }
        while(true){
            if(key < current.getKey()){
                if(current.getLeftChild() == null){
                    current.setLeftChild(new CustomHashMapNode(key,value));
                    return;
                }
                current = current.getLeftChild();
            } else {
                if(current.getRightChild() == null){
                    current.setRightChild(new CustomHashMapNode(key,value));
                    return;
                }
                current = current.getRightChild();
            }
        }
    }
}
