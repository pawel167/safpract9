package com.examples.tasks.first;

public class Fish extends Pet{
    Fish() {
        setPawsCount(0);
    }

    @Override
    public void giveVoice() {
        System.out.println("Буль-буль");
    }
}
