package com.yakuzadle.yakuzadle.enums;

public enum Clue {
    FALSE("False",0),
    TRUE("True",1),
    CLOSE("Close",2),
    LATER("Higher",3),
    EARLIER("Lower",4),
    SAME_DATE("Same date",5);

    public final String name;
    public final int value;

    private Clue(String name, int value) {
        this.name = name;
        this.value = value;
    }


    

}
