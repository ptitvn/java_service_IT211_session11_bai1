package com.example.bai1;

import com.example.bai1.logistics.ShippingFeeCalculator;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void testWeightUnderOrEqual1_DistanceUnder10() {
        double fee = calculator.calculateFee(1.0, 5.0);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void testWeightGreaterThan1Integer_DistanceBetween10And50() {
        double fee = calculator.calculateFee(3.0, 20.0);
        // 50k + (2kg * 10k) = 70k; distance = (20-10)*5000 = 50k; total = 120k
        assertThat(fee).isEqualTo(120000);
    }

    @Test
    void testWeightFractional_DistanceOver50() {
        double fee = calculator.calculateFee(1.5, 60.0);
        // weight: ceil(0.5)=1 extra → 50k+10k=60k
        // distance: 40*5000=200k + (60-50)*4000=40k → 240k
        // total = 300k
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    void testDistanceExactly10And50() {
        double fee10 = calculator.calculateFee(1.0, 10.0);
        assertThat(fee10).isEqualTo(50000);

        double fee50 = calculator.calculateFee(1.0, 50.0);
        assertThat(fee50).isEqualTo(250000);
    }

    @Test
    void testInvalidInputThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
