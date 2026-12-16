package lab6;

import java.util.Arrays;

public abstract class embeddingLayer {
    protected int vocabSize;
    protected int embeddingDim;
    protected double[][] weights;

    //constructor
    public embeddingLayer(double[][] weights){
        if(weights==null || weights.length==0 || weights[0].length==0){
            throw new IllegalArgumentException();
        }
        this.weights=weights;
        this.vocabSize=weights.length;
        this.embeddingDim=weights[0].length;
    }

    //methods
    public double[] lookUp(int tokenID) throws IllegalArgumentException{
        if(tokenID<0 || tokenID >= this.vocabSize){
            throw new IllegalArgumentException();
        }
        return this.weights[tokenID];
    }
    public void printVector(double[] vec){
        System.out.println("Embedding Vector: " + Arrays.toString(vec));
    }
    public abstract double[] encodeSequence(int[] tokenIDs) throws IllegalArgumentException;
}
