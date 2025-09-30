package br.com.hackathon.queueservice.adapters.out.persistence;

import br.com.hackathon.queueservice.adapters.out.persistence.entity.QueueEntryEntity;
import br.com.hackathon.queueservice.adapters.out.persistence.repo.SpringDataQueueRepository;
import br.com.hackathon.queueservice.domain.*;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Example;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class QueuePersistenceAdapterTest {

    @Test
    void save_shouldMapDomainToEntity_andBack() {
        var jpa = mock(SpringDataQueueRepository.class);
        var adapter = new QueuePersistenceAdapter(jpa);

        var now = OffsetDateTime.parse("2025-01-01T10:00:00Z");
        var entry = QueueEntry.builder()
                .cpf("123").risk(RiskLevel.ALTO).status(QueueStatus.WAITING)
                .enqueuedAt(now).lastUpdatedAt(now).build();

        when(jpa.save(any())).thenAnswer(inv -> {
            QueueEntryEntity e = inv.getArgument(0);
            e.setId(10L);
            return e;
        });

        var saved = adapter.save(entry);
        assertThat(saved.getId()).isEqualTo(10L);
        assertThat(saved.getCpf()).isEqualTo("123");
    }

    @Test
    void findActiveByCpf_shouldMapEntityToDomain() {
        var jpa = mock(SpringDataQueueRepository.class);
        var adapter = new QueuePersistenceAdapter(jpa);

        var e = QueueEntryEntity.builder()
                .id(1L).cpf("111").risk(RiskLevel.MEDIO).status(QueueStatus.CONFIRMED)
                .enqueuedAt(OffsetDateTime.parse("2025-01-01T00:00:00Z"))
                .lastUpdatedAt(OffsetDateTime.parse("2025-01-01T00:10:00Z")).build();

        when(jpa.findFirstByCpfAndStatusInOrderByEnqueuedAtAsc(eq("111"), anyList()))
                .thenReturn(Optional.of(e));

        var opt = adapter.findActiveByCpf("111");
        assertThat(opt).isPresent();
        assertThat(opt.get().getStatus()).isEqualTo(QueueStatus.CONFIRMED);
    }

    @Test
    void findActiveByRiskOrdered_shouldMapList() {
        var jpa = mock(SpringDataQueueRepository.class);
        var adapter = new QueuePersistenceAdapter(jpa);

        var e1 = QueueEntryEntity.builder().id(1L).cpf("A").risk(RiskLevel.ALTO)
                .status(QueueStatus.WAITING).enqueuedAt(OffsetDateTime.now()).lastUpdatedAt(OffsetDateTime.now()).build();
        var e2 = QueueEntryEntity.builder().id(2L).cpf("B").risk(RiskLevel.ALTO)
                .status(QueueStatus.WAITING).enqueuedAt(OffsetDateTime.now()).lastUpdatedAt(OffsetDateTime.now()).build();

        when(jpa.findByRiskAndStatusInOrderByEnqueuedAtAsc(eq(RiskLevel.ALTO), anyList()))
                .thenReturn(List.of(e1, e2));

        var list = adapter.findActiveByRiskOrdered(RiskLevel.ALTO);
        assertThat(list).hasSize(2);
        assertThat(list.get(0).getCpf()).isEqualTo("A");
    }

    @Test
    void findAllActiveOrdered_shouldMapList() {
        var jpa = mock(SpringDataQueueRepository.class);
        var adapter = new QueuePersistenceAdapter(jpa);

        var e1 = QueueEntryEntity.builder().id(1L).cpf("A").risk(RiskLevel.MEDIO)
                .status(QueueStatus.WAITING).enqueuedAt(OffsetDateTime.now()).lastUpdatedAt(OffsetDateTime.now()).build();

        when(jpa.findByStatusInOrderByRiskDescEnqueuedAtAsc(anyList()))
                .thenReturn(List.of(e1));

        var list = adapter.findAllActiveOrdered();
        assertThat(list).hasSize(1);
        assertThat(list.get(0).getRisk()).isEqualTo(RiskLevel.MEDIO);
    }
}
