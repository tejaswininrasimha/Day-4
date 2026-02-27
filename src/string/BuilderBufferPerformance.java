package string;

public class BuilderBufferPerformance {
    static void main(String[] args){
    long startTime = System.currentTimeMillis();
    StringBuffer sbf = new StringBuffer("Placement");
    for(int i = 0; i<10000000; i++){
        sbf.append("Training");
    }
    System.out.println("time taken by string Buffer:" +
            (System.currentTimeMillis() - startTime) + "ms");
    startTime = System.currentTimeMillis();
    StringBuilder sbl = new StringBuilder("Placement");
    for(int i =0; i<10000000; i++){
        sbl.append("Training");
    }
    System.out.println("Time taken by String Builder: " +
            (System.currentTimeMillis() - startTime) + "ms");
    }
}