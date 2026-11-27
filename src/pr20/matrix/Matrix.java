package pr20.matrix;

public class Matrix<T extends Number> {
    private final T[][] elements;
    private final int rows;
    private final int columns;

    public Matrix(T[][] elements) {
        if (elements.length == 0 || elements[0].length == 0) {
            throw new IllegalArgumentException("Матрица должна содержать хотя бы один элемент.");
        }

        rows = elements.length;
        columns = elements[0].length;
        for (int row = 1; row < rows; row++) {
            if (elements[row].length != columns) {
                throw new IllegalArgumentException("У всех строк должна быть одинаковая длина.");
            }
        }
        this.elements = elements;
    }

    public Matrix<Double> add(Matrix<T> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                double first = elements[row][column].doubleValue();
                double second = other.elements[row][column].doubleValue();
                result[row][column] = first + second;
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> subtract(Matrix<T> other) {
        checkSameSize(other);
        Double[][] result = new Double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                double first = elements[row][column].doubleValue();
                double second = other.elements[row][column].doubleValue();
                result[row][column] = first - second;
            }
        }
        return new Matrix<>(result);
    }

    public Matrix<Double> multiply(Matrix<T> other) {
        if (columns != other.rows) {
            throw new IllegalArgumentException("Число столбцов первой матрицы должно равняться числу строк второй.");
        }

        Double[][] result = new Double[rows][other.columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < other.columns; column++) {
                double sum = 0;
                for (int index = 0; index < columns; index++) {
                    double first = elements[row][index].doubleValue();
                    double second = other.elements[index][column].doubleValue();
                    double product = first * second;
                    sum = sum + product;
                }
                result[row][column] = sum;
            }
        }
        return new Matrix<>(result);
    }

    private void checkSameSize(Matrix<T> other) {
        if (rows != other.rows || columns != other.columns) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать.");
        }
    }

    void print() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                System.out.print(elements[row][column] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Integer[][] first = {{1, 2}, {3, 4}};
        Integer[][] second = {{5, 6}, {7, 8}};
        Matrix<Integer> leftMatrix = new Matrix<>(first);
        Matrix<Integer> rightMatrix = new Matrix<>(second);

        System.out.println("Сумма");
        Matrix<Double> sum = leftMatrix.add(rightMatrix);
        sum.print();
        System.out.println("Разность");
        Matrix<Double> difference = leftMatrix.subtract(rightMatrix);
        difference.print();
        System.out.println("Произведение");
        Matrix<Double> product = leftMatrix.multiply(rightMatrix);
        product.print();
    }
}
