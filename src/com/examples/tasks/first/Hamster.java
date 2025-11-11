package com.examples.tasks.first;

public class Hamster extends Pet{
    Hamster() {
        setPawsCount(4);
    }

    @Override
    public void giveVoice() {
        System.out.println("Хрум-хрум");
    }

    public void hideFood(){
        System.out.println("Вся еда - в щёчках!");
    }
}
