import java.util.Random;
public class Matrix {
    private float [][] matrix;
    private int rows;
    private int cols;

    public Matrix(int rows, int cols){
        this.rows=rows;
        this.cols=cols;
        this.matrix=new float[rows][cols];
    }
    public void fillRandom(){
        Random rand=new Random();
        for (int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                matrix[i][j] = rand.nextFloat()*10;
            }
        }
    }
    public void print1(){
        System.out.println("Сгенерована матриця("+ rows +"x"+ cols+"):");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(String.format("%7.1f",matrix[i][j]));
            }
            System.out.println();
        }
    }

    public Matrix transpose() {
        Matrix transposed = new Matrix(this.cols, this.rows);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                transposed.matrix[j][i] = this.matrix[i][j];
            }
        }
        return transposed;
    }

    public float suma() {
        float totalSum = 0;
        for (int j = 0; j < this.cols; j++) {
            float maxInColumn = this.matrix[0][j];
            for (int i = 1; i < this.rows; i++) {
                if (this.matrix[i][j] > maxInColumn) {
                    maxInColumn = this.matrix[i][j];
                }
            }
            totalSum += maxInColumn;
        }
        return totalSum;
    }
}

