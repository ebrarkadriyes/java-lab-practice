package lab6;

public class meanPoolingEmbedder extends embeddingLayer{
    //constructor
    public meanPoolingEmbedder(double[][] weights){
        super(weights);
    }
     //methods
     @Override
     public double[] encodeSequence(int[] tokenIDs) throws IllegalArgumentException{
        if(tokenIDs==null || tokenIDs.length==0){
            throw new IllegalArgumentException();
        }
        double[] result = new double[this.embeddingDim];
        for(int i = 0; i<tokenIDs.length;i++){
            double[] vectors = lookUp(tokenIDs[i]);
            for(int j = 0;j<this.embeddingDim;j++){
                result[j] += vectors[j];
            }
        }
        for(int j = 0;j<result.length;j++){
            result[j] /= tokenIDs.length;
        }
        return result;
     }

     public void printLayerType(){
        System.out.println("Strategy: Mean Pooling (Averaged Context)");
     }
}
