package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.domain.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PriorityPolicyTest {

    @Test
    void avgMinutes_shouldReturnConfiguredValues() {
        assertThat(PriorityPolicy.avgMinutesPerPatient(RiskLevel.ALTO)).isEqualTo(10);
        assertThat(PriorityPolicy.avgMinutesPerPatient(RiskLevel.MEDIO)).isEqualTo(15);
        assertThat(PriorityPolicy.avgMinutesPerPatient(RiskLevel.BAIXO)).isEqualTo(20);
    }

    @Test
    void weight_shouldReturnConfiguredValues() {
        assertThat(PriorityPolicy.weight(RiskLevel.ALTO)).isEqualTo(3);
        assertThat(PriorityPolicy.weight(RiskLevel.MEDIO)).isEqualTo(2);
        assertThat(PriorityPolicy.weight(RiskLevel.BAIXO)).isEqualTo(1);
    }
}
