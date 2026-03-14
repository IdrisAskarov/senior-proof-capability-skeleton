package com.seniorproof.ai.dto;

public class FixEvidence {
    private FixType fixType;
    private String quote;
    private int startOffset;
    private int endOffset;

    public FixType getFixType() { return fixType; }
    public void setFixType(FixType fixType) { this.fixType = fixType; }
    public String getQuote() { return quote; }
    public void setQuote(String quote) { this.quote = quote; }
    public int getStartOffset() { return startOffset; }
    public void setStartOffset(int startOffset) { this.startOffset = startOffset; }
    public int getEndOffset() { return endOffset; }
    public void setEndOffset(int endOffset) { this.endOffset = endOffset; }
}
