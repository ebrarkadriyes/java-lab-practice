package lab6;

public class dotProductMetric implements vectorMetric {
    @Override
    public double computeSimilarity(double[] vecA, double[] vecB) throws IllegalArgumentException{
        if(vecA==null || vecB==null || vecA.length != vecB.length){
            throw new IllegalArgumentException();
        }
        double result=0;
        for(int i=0;i<vecA.length;i++){
            result += vecA[i]*vecB[i];
        }
        return result;
    }
}
