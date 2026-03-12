import java.util.List;

public class Evaluator {
    Perceptron perceptron;
    List<double[]> trainingData;
    List<double[]> testData;

    public Evaluator(String trainingFile, String testFile) {
        this.trainingData = ReadData.readData(trainingFile);
        this.testData = ReadData.readData(testFile);
    }

    public void setPerceptron(Perceptron perceptron) {
        this.perceptron = perceptron;
    }

    public String evaluate(){
        double tp = 0;
        double tn = 0;
        double fp = 0;
        double fn = 0;
        for (double[] vector : testData) {
            double[] x = new double[vector.length-1];
            System.arraycopy(vector, 0, x, 0, vector.length-1);
            int d = (int)vector[vector.length-1];
            int y = perceptron.compute(x);

            if (d == 1 && y == 1) {
                tp += 1;
            }else if (d == 0 && y == 0) {
                tn += 1;
            }else if (d == 0 && y == 1) {
                fp += 1;
            }else if (d == 1 && y == 0) {
                fn += 1;
            }
        }

        double accuracy = tp / (tp + tn + fp + fn);
        double precision = tp / (tp + fp);
        double recall = tp / (tp + fn);
        double fMiara = (2*precision*recall)/(precision+recall);

        precision = Double.isNaN(precision) ? 0 : precision;
        recall = Double.isNaN(recall) ? 0 : recall;
        fMiara = Double.isNaN(fMiara) ? 0 : fMiara;

        return String.format(
                        "Dokładność = %.2f%%\n" +
                        "Precyzja = %.2f\n" +
                        "Pełność = %.2f\n" +
                        "F-miara = %.2f\n\n",
                accuracy*100, precision, recall, fMiara
        );
    }
}
