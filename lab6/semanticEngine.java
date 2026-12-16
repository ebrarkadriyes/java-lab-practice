package lab6;

public class semanticEngine {
    public static double[] processSequence(embeddingLayer layer, int[] tokens) throws IllegalArgumentException{
        double[] encoded = layer.encodeSequence(tokens);
        if(layer instanceof meanPoolingEmbedder){
            meanPoolingEmbedder dclayer = (meanPoolingEmbedder)layer;
            dclayer.printLayerType();
        }
        layer.printVector(encoded);
        if(layer instanceof maxPoolingEmbedder){
            maxPoolingEmbedder dclayer = (maxPoolingEmbedder)layer;
            dclayer.printStrongFeatures(encoded, 3.0);
        }
        return encoded;
    }
}
