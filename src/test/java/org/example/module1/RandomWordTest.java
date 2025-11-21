package org.example.module1;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;


class RandomWordTest {
    @Test
    void testRandomWordAnimals() {
        String input = "ant\nbear\ncat\ndog\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        RandomWord.main(new String[]{});
    }

    @Test
    void testRandomWord() {
        String input = "Anitha\nNani\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        RandomWord.main(new String[]{});
    }

    @Test
    void testRandomToss() {
        String input = "Head\nTail\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        RandomWord.main(new String[]{});
    }
}