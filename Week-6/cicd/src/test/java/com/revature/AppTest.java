package com.revature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.revature.App.createMessage;

public class AppTest {

    @Test
    public void testCreateMessage(){
        Assertions.assertEquals("Hello world!", createMessage());
    }

}
