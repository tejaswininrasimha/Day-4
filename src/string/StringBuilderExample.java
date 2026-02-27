package Strings;

public class StringBuilderExample {
    public void StringAppend(){
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Old String: " + sb);
        sb.append("Word");
        System.out.println("New String: " +  sb);


    }
    public void stringInsert(){
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Old String:" + sb);
        sb.insert(1, "EEE");
        System.out.println("New String: " + sb);
    }
    public void stringRverse(){
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Old String:" + sb);
        sb.insert(1, "EEE");
        System.out.println("New String: " + sb);
    }
    static void main(String[] args){
        StringBuilderExample obj = new StringBuilderExample();
        obj.StringAppend();

        obj.stringInsert();


        obj.stringRverse();
    }
}