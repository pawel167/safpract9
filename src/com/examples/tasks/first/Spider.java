package com.examples.tasks.first;

public class Spider extends Pet{
    Spider() {
        setPawsCount(8);
    }

    @Override
    public void giveVoice() {
        System.out.println("Шшш-шшш");
    }

}
