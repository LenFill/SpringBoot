package salamatov.springboot_lr5.service;

import org.junit.jupiter.api.Test;
import salamatov.springboot_lr5.model.Positions;

import java.time.Year;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class AnnualBonusServiceImplTest {

    @Test
    void calculate() {
        // given
        Positions position = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.00;
        // when
        double result = new AnnualBonusServiceImpl()
                .calculate(position, salary, bonus, workDays);
        // then
        double expected = 360493.8271604938;
        assertThat(result).isEqualTo(expected);
    }
    @Test
    void calculateQuarterlyForManager() {
        AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();
        double result = service.calculateQuarterly(Positions.TL, 100000, 2.0, 250);
        double expected = Year.now().isLeap() ? 190320.0 : 189800.0;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyForDeveloper() {
        AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();
        double result = service.calculateQuarterly(Positions.DEV, 100000, 2.0, 250);
        assertThat(result).isZero();
    }
}