package br.com.hackathon.queueservice.adapters.out.messaging;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MsgPropsTest {

    @Test
    void shouldExposeAllProperties() {
        var p = new MsgProps("a", "b", "c", "d", "e");
        assertThat(p.appointmentsExchange()).isEqualTo("a");
        assertThat(p.rkQueueUpdated()).isEqualTo("b");
        assertThat(p.triageExchange()).isEqualTo("c");
        assertThat(p.rkTriageDone()).isEqualTo("d");
        assertThat(p.queueTriageDone()).isEqualTo("e");
    }
}
