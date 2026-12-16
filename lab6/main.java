package lab6;

public class main {
    public static void main(String[] args) {
        double[][] weights = {
                { 1.0, 0.0, 2.0 },
                { 0.0, 3.0, 1.0 },
                { 2.0, 1.0, 0.0 },
                { 3.0, 2.0, 4.0 }
        };
        meanPoolingEmbedder a = new meanPoolingEmbedder(weights);
        maxPoolingEmbedder b = new maxPoolingEmbedder(weights);
        dotProductMetric c = new dotProductMetric();
        double[] vec = semanticEngine.processSequence(a, new int[] { 0, 2 });
        System.out.println("");
        double[] vec2 = semanticEngine.processSequence(b, new int[] { 1, 3 });
        System.out.println("");
        double similarity = c.computeSimilarity(vec, vec2);
        System.out.println("Dot Product Similarity: " + similarity);
        System.out.println("");
        try {
            semanticEngine.processSequence(a, new int[] { 0, 99 });
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: Out-of-vocabulary token ID detected!");
        }
    }

}
