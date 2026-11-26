package CirclePointDemo;

// import java.util.Arrays;

public class Circle implements Cloneable{
    private String label;
    private Point[] points;

    public Circle(String label, Point[] source){
        this.label = label;
        this.points = new Point[source.length];
        for (int i = 0; i < this.points.length; i++) {
            this.points[i] = new Point(source[i]);
        }
    }

    public Point getPoint(int index){
        if (index < 0 || index >= this.points.length) {
            throw new ArrayIndexOutOfBoundsException("This index doesn't exist!");
        }
        return this.points[index];
    }

    @Override 
    public String toString(){
        String info = "";
        info += "Label: " + this.label + "\n" +
                "Points: [ ";
                for (int i = 0; i < this.points.length; i++) {
                    info += this.points[i] + " ";                    
                }
        info += "]";
        return info;
    }

    // @Override 
    // public String toString(){
    //     return "Label: " + this.label + "\n" + "Points: " + Arrays.toString(this.points);
    // }

    public Circle clone() throws CloneNotSupportedException {
        return (Circle) super.clone();
    }

    public Circle deepCopy() throws CloneNotSupportedException {
        Circle cloned = (Circle) super.clone();
        cloned.points = new Point[this.points.length];
        for (int i = 0; i < this.points.length; i++) {
            cloned.points[i] = new Point(this.points[i]);
        } 
        cloned.label = this.label;
        return cloned;
    }

}
