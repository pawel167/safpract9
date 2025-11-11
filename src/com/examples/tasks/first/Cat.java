package com.examples.tasks.first;

public class Cat extends Pet{
    Cat() {
        setPawsCount(4);
    }

    @Override
    public void giveVoice() {
        System.out.println("Мяу");
    }

    public void catchMouse() {
        System.out.println("Поймала мышку!");
    }
}
