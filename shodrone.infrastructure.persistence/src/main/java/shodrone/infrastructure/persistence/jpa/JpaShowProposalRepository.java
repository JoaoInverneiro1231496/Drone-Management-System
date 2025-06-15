package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.infrastructure.Application;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.domain.ShowProposalStatus;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public class JpaShowProposalRepository extends JpaAutoTxRepository<ShowProposal, Long, Long>
    implements ShowProposalRepository {

    public JpaShowProposalRepository(final TransactionalContext autoTx) {
        super(autoTx, "id");
    }

    public JpaShowProposalRepository(final String puName) {
        super(puName, Application.settings().extendedPersistenceProperties(), "id");
    }

    @Override
    public Iterable<ShowProposal> findWithoutVideoByCustomer(String customerVAT) {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "JOIN p.showRequest r " +
                        "JOIN r.customer c " +
                        "WHERE p.video IS NULL AND c.vat = :customerVAT",
                ShowProposal.class
        );
        query.setParameter("customerVAT", VATNumber.valueOf(customerVAT));
        return query.getResultList();
    }

    @Override
    public Iterable<ShowProposal> findShowByCustomerAndStatus(String customerVAT, String status) {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "JOIN p.showRequest r " +
                        "JOIN r.customer c " +
                        "WHERE p.status = :status AND c.vat = :customerVAT",
                ShowProposal.class
        );
        query.setParameter("status", ShowProposalStatus.valueOf(status));
        query.setParameter("customerVAT", VATNumber.valueOf(customerVAT));
        return query.getResultList();
    }

    @Override
    public Iterable<ShowProposal> findTestedShowProposals() {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p WHERE p.status = :status",
                ShowProposal.class
        );
        query.setParameter("status", ShowProposalStatus.TESTED);
        return query.getResultList();
    }

    @Override
    public Iterable<ShowProposal> findTestedAndWithDocumentShowProposals() {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "WHERE p.status = :status AND p.document IS NOT NULL",
                ShowProposal.class
        );
        query.setParameter("status", ShowProposalStatus.TESTED);
        return query.getResultList();
    }

    @Override
    public Iterable<ShowProposal> findScheduledShows(String customerVAT) {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "JOIN p.showRequest r " +
                        "JOIN r.customer c " +
                        "WHERE p.status = :status AND " +
                        "c.vat = :customerVAT AND" +
                        "(p.date.date > :today OR " +
                        "(p.date.date = :today AND p.date.time >= :nowTime))",
                ShowProposal.class
        );

        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();

        query.setParameter("status", ShowProposalStatus.SCHEDULED);
        query.setParameter("today", today);
        query.setParameter("nowTime", nowTime);
        query.setParameter("customerVAT", VATNumber.valueOf(customerVAT));

        return query.getResultList();
    }
}
