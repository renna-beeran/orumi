package io.github.rennabeeran.orumi.plan;

public enum ItemSize {
    SMALL(1), MEDIUM(2), BIG(3);

    private final int marks;

    ItemSize(int marks){
        this.marks = marks;
    }

    public int getMarks(){
        return marks;
    }
}
