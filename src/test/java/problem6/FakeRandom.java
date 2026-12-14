package problem6;

import java.util.Random;

// substitut de Random: nextDouble() retorna sempre el número que li posa el test
public class FakeRandom extends Random {

    // 0.0 fa que passi qualsevol cosa probable, 0.99 que no en passi cap
    double number = 0.99;

    @Override
    public double nextDouble() {
        return number;
    }
}
