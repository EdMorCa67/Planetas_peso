package com.teamrocket.app.golfstrokes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest{

    @BeforeEach
    void constructorCreatesPlayerObject() {
        Player playerMJ = new Player("MJ",(byte) 0);
        assertNotNull(playerMJ);
    }


    @Test
    void constructorGetnamesAndStrokes(){
        Player playerMJ = new player (name:"MJ",(byte) 0)
    }
}