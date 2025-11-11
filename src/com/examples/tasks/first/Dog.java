package com.examples.tasks.first;

public class Dog extends Pet{
    Dog() {
        setPawsCount(4);
    }

    @Override
    public void giveVoice() {
        System.out.println("Гав");
    }

    public void bringStick(){
        System.out.println("Принёс палочку, какой хороший мальчик");
    }
}
