package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    private Feline feline;

    @Test
    public void getSoundShouldReturnMeow() {
        Cat cat = new Cat(feline);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodShouldDelegateToPredator() throws Exception {
        when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);
        List<String> food = cat.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
        verify(feline, times(1)).eatMeat();
    }

    @Test
    public void getFoodShouldThrowWhenPredatorThrows() throws Exception {
        when(feline.eatMeat()).thenThrow(new Exception("boom"));

        Cat cat = new Cat(feline);

        try {
            cat.getFood();
            fail("Expected exception");
        } catch (Exception e) {
            assertEquals("boom", e.getMessage());
        }

        verify(feline, times(1)).eatMeat();
    }
}
