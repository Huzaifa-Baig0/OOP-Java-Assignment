package Week06.ArrayDemo;

// import java.util.Arrays;

public class Array implements Cloneable{
    private int[] anArray;
    private int value;

    // public Array(){
    //     this.anArray = new int[] {1, 2, 3, 4, 5, 6};
    //     this.value = 0;
    // }

    public Array(){
        this.anArray = new int[6];
        for (int i = 0; i < this.anArray.length; i++) {
            this.anArray[i] = i + 1;
        }
        this.value = 0;
    }

    public void increment(){
        this.value++;
        for (int i = 0; i < this.anArray.length; i++) {
            this.anArray[i]++;
        }
    }

    @Override 
    public String toString(){
        String info = "";
        info += "Array: [ ";
        for (int i = 0; i < this.anArray.length; i++) {
            info += this.anArray[i] + " ";
        }
        info += "], " +
                "Value: " + this.value;
        return info;
    }

    // @Override 
    // public String toString(){
    //     return "Array: " + Arrays.toString(anArray) + ", Value: " + this.value;
    // }

    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

    public Array deepCopy() throws CloneNotSupportedException{
        Array cloned = (Array) super.clone();
        cloned.anArray = this.anArray.clone();
        return cloned;
    }

    // public Array deepCopy(){
    //     Array cloned = new Array();
    //     for (int i = 0; i < this.anArray.length; i++) {
    //         cloned.anArray[i] = this.anArray[i];
    //     }
    //     cloned.value = this.value;
    //     return cloned;
    // }

}
