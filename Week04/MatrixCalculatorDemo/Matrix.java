package Week04.MatrixCalculatorDemo;

public class Matrix {
    private int rows;
    private int cols;
    private double[][] data;

    public Matrix(int rows, int cols){
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    public Matrix(double[][] grid){
        this.rows = grid.length;
        this.cols = grid[0].length;
        this.data = new double[this.rows][this.cols];
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                this.data[i][j] = grid[i][j];
            }
        }
    }

    public int getRows(){
        return this.rows;
    }

    public int getColumns(){
        return this.cols;
    }

    @Override 
    public String toString(){
        String info = "";
        info += "Rows: " + this.rows + "\n" +
                "Columns: " + this.cols + "\n";
                for(int i = 0; i < this.data.length; i++){
                    info += "[ ";
                    for(int j = 0; j < this.data[i].length; j++){
                        info += this.data[i][j] + " "; 
                    }
                    info += "]\n";
                }
        return info;
    }
    
    public double get(int r, int c){
        if(r < 0 || r >= this.rows || c < 0 || c >= this.cols){
            throw new IndexOutOfBoundsException();
        }
        return this.data[r][c];
    }

    public void set(int r, int c, double value){
        if (r < 0 || r >= this.rows || c < 0 || c >= this.cols) {
            throw new IndexOutOfBoundsException();
        }
        this.data[r][c] = value;
    }

    public boolean isSquare(){
        return this.rows == this.cols;
    }

    @Override 
    public boolean equals(Object o){
        if (o == null || !(o instanceof Matrix)) {
            return false;
        }
        if (this == o) {
            return true;
        }
        Matrix other = (Matrix) o;
        if (this.rows != other.rows || this.cols != other.cols) {
            return false;
        }
        for(int i = 0; i < this.data.length; i++){
            for(int j = 0; j < this.data[i].length; j++){
                if (this.data[i][j] != other.data[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    public Matrix add(Matrix other){
        if (other == null) {
            throw new IllegalArgumentException("Enter a valid Matrix");
        }
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrix dimension must match for addition!");
        }
        Matrix result = new Matrix(this.rows, this.cols);
        for(int i = 0; i < this.data.length; i++){
            for(int j = 0; j < this.data[i].length; j++){
                result.set(i, j, this.data[i][j] + other.data[i][j]);
            }
        }
        return result;
    }

    public Matrix subtract(Matrix other){
        if(other == null){
            throw new IllegalArgumentException("Enter a valid Matrix");
        }
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Matrix dimension must match for subtraction");
        }
        Matrix result = new Matrix(this.rows, this.cols);
        for(int i = 0; i < this.data.length; i++){
            for(int j = 0; j < this.data[i].length; j++){
                result.set(i, j, this.data[i][j] - other.data[i][j]);
            }
        }
        return result;
    }

    public Matrix scalar(double s){
        Matrix result = new Matrix(this.rows, this.cols);
        for(int i = 0; i < this.data.length; i++){
            for(int j = 0; j < this.data[i].length; j++){
                result.set(i, j, s * this.data[i][j]);
            }
        }
        return result;
    }

    public Matrix transpose(){
        Matrix result = new Matrix(this.cols, this.rows);
        for(int i = 0; i < this.data.length; i++){
            for(int j = 0; j < this.data[i].length; j++){
                result.set(j, i, this.data[i][j]);
            }
        }
        return result;
    }

    public double trace(){
        if (!this.isSquare()) {
            throw new IllegalArgumentException("Trace is only defined for square matrices!");
        }
        double sum = 0;
        for (int i = 0; i < this.data.length; i++) {
            sum += this.data[i][i];
        }
        return sum;
    }

    public Matrix multiply(Matrix other){
        if (other == null) {
            throw new IllegalArgumentException("Error!");
        }
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Cannot multiply! Columns of first matrices must matches to rows of second matrices!");
        }
        Matrix result = new Matrix(this.rows, other.cols);
        
        for (int i = 0; i < this.data.length; i++) {
            for (int j = 0; j < other.data[0].length; j++) {
                double sum = 0;
                for(int k = 0; k < other.data.length; k++){
                    sum += this.data[i][k] * other.data[k][j];
                }
                result.set(i, j, sum);
            }
        }
        return result;
    }

    public double determinant(){
        if (!this.isSquare() || this.rows > 3) {
            throw new UnsupportedOperationException("Determinant only supported for 1x1, 2x2 and 3x3 square matrices!");
        }
        if (this.rows == 1) {
            return this.data[0][0];
        }
        else if (this.rows == 2) {
            return (this.data[0][0] * this.data[1][1]) - (this.data[0][1] * this.data[1][0]);
        }
        return  (this.data[0][0] * ((this.data[1][1] * this.data[2][2]) - (this.data[1][2] * this.data[2][1]))) - 
                (this.data[0][1] * ((this.data[1][0] * this.data[2][2]) - (this.data[1][2] * this.data[2][0]))) +
                (this.data[0][2] * ((this.data[1][0] * this.data[2][1]) - (this.data[1][1] * this.data[2][0])));
        
    }
    
}
