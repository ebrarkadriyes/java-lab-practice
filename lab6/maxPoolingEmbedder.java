package lab6;

public class maxPoolingEmbedder extends embeddingLayer{
    //constructor
    public maxPoolingEmbedder(double[][] weights){
        super(weights);
    }

    //methods
    @Override
    public double[] encodeSequence(int[] tokenIDs) throws IllegalArgumentException{
        if(tokenIDs==null || tokenIDs.length==0){
            throw new IllegalArgumentException();
        }
        double[] result = new double[this.embeddingDim];
        double[] firstvec = lookUp(tokenIDs[0]);
        for(int j = 0 ; j<result.length;j++){
            result[j] = firstvec[j];
        }
        for(int i = 1; i<tokenIDs.length; i++){
            double[] vectors = lookUp(tokenIDs[i]);
            for(int j = 0; j<vectors.length;j++){
                result[j] = Math.max(result[j], vectors[j]);
            }
        }
        return result;
    }

    public void printStrongFeatures(double[] vec, double threshold){
        int count=0;
        for(double a:vec){
            if(a >= threshold){
                count ++;
            }
        }
        System.out.println("Strong Features (>=" + threshold + "): " + count);
    }
}
