package Matrix1D_Demo;

import java.util.Arrays;

public class Matrix implements Cloneable{
    private int rows;
    private int columns;
    private int[] data;

    // public Matrix(int rows, int columns, int[] source){
    //     this.rows = rows;
    //     this.columns = columns;
    //     this.data = new int[source.length];
    //     for (int i = 0; i < this.data.length; i++) {
    //         this.data[i] = source[i];
    //     }
    // }

    // public Matrix(int rows, int columns, int[] source){
    //     this.rows = rows;
    //     this.columns = columns;
    //     this.data = source;
    // }

    // public Matrix(int rows, int columns, int[] source){
    //     this.rows = rows;
    //     this.columns = columns;
    //     this.data = source.clone();
    // } 

    public Matrix(int rows, int columns, int[] source){
        this.rows = rows;
        this.columns = columns;
        this.data = Arrays.copyOf(source, source.length);
    }

    @Override
    public String toString(){
        String info = "";
        info += "Rows: " + this.rows + "\n" +
                "Columns: " + this.columns + "\n" +
                "Data [ ";
                for (int i = 0; i < this.data.length; i++) {
                    info += this.data[i] + " ";
                }
        info += "]";

        return info;    
    }

    // @Override 
    // public String toString(){
    //     return  "Rows: " + this.rows + "\n" + 
    //             "Columns: " + this.columns + "\n" +
    //             "Data: " + Arrays.toString(this.data);
    // }

    public int get(int row, int column){
        if (row < 0 || row >= this.rows || column < 0 || column >= this.columns) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int index = (row * this.columns) + column;
        return this.data[index];
    }

    public void set(int row, int column, int value){
        if (row < 0 || row >= this.rows || column < 0 || column >= this.columns) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int index = (row * this.columns) + column;
        this.data[index] = value;
    }

    public Matrix clone() throws CloneNotSupportedException{
        return (Matrix) super.clone();
    }

    // public Matrix deepCopy(){
    //     Matrix cloned = new Matrix(this.rows, this.columns, this.data);
    //     return cloned;
    // }

    public Matrix deepCopy() throws CloneNotSupportedException{
        Matrix cloned = (Matrix) super.clone();
        cloned.data = this.data.clone();
        return cloned;
    }

    // public Matrix deepCopy(){
    //     int[] newData = new int[this.data.length];
    //     for (int i = 0; i < this.data.length; i++) {
    //         newData[i] = this.data[i];
    //     }
    //     return new Matrix(this.rows, this.columns, newData);
    // }

    public Matrix(Matrix other){
        this.rows = other.rows;
        this.columns = other.columns;
        this.data = new int[other.data.length];
        for (int i = 0; i < other.data.length; i++) {
            this.data[i] = other.data[i];
        }
    }

    // public Matrix deepCopy(){
    //     return new Matrix(this);
    // }

}