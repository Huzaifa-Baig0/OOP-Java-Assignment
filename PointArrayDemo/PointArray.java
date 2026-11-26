package PointArrayDemo;

import java.util.Arrays;

public class PointArray implements Cloneable{
    private Point[] points;

    public PointArray(Point[] points){
        this.points = points;
    }

    public Point getPoint(int index){
        if (index < 0 || index >= this.points.length) {
            throw new ArrayIndexOutOfBoundsException("This index doesn't exist!");
        }
        return this.points[index];
    }

    @Override 
    public String toString(){
        return "Point: " + Arrays.toString(this.points);
    }

    public PointArray clone() throws CloneNotSupportedException{
        return (PointArray) super.clone();
    }

    public PointArray deepCopy() throws CloneNotSupportedException{
        PointArray cloned = (PointArray) super.clone();
        cloned.points = new Point[this.points.length];
        for (int i = 0; i < this.points.length; i++) {
            cloned.points[i] = new Point(this.points[i]);
        }
        return cloned;
    }

}
