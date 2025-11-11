package com.examples.tasks.first;

public abstract class Pet {
    private Integer pawsCount;

    Pet() {

    }

    public void sleep(){
        System.out.println("Сплю");
    }

    public void play(){
        System.out.println("Играю");
    }

    public abstract void giveVoice();

    public Integer getPawsCount() {
        return pawsCount;
    }

    public void setPawsCount(Integer pawsCount) {
        this.pawsCount = pawsCount;
    }
}
