public static void main(String[] args) {
    int rows = 3;
    int cols = 3;

    Matrix m = new Matrix(rows, cols);
    m.fillRandom();
    m.print1();

    Matrix transposed = m.transpose();
    System.out.println("Транспонована матриця:");
    transposed.print1();

    float sum = m.suma();
    System.out.printf("Сума: %.1f", sum);
}
