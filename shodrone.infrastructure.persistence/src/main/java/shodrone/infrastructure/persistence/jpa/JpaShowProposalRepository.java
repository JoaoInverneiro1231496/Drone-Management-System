package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.TypedQuery;
import shodrone.customerManagement.domain.VATNumber;
import shodrone.infrastructure.Application;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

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
    public Iterable<ShowProposal> findShowByCustomer(String customerVAT) {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "JOIN p.showRequest r " +
                        "JOIN r.customer c " +
                        "WHERE p.status = 'ACCEPTED' AND c.vat = :customerVAT",
                ShowProposal.class
        );
        query.setParameter("customerVAT", VATNumber.valueOf(customerVAT));
        return query.getResultList();
    }

    @Override
    public Iterable<ShowProposal> findOpenProposalsByCustomer(String customerVAT) {
        final TypedQuery<ShowProposal> query = createQuery(
                "SELECT p FROM ShowProposal p " +
                        "JOIN p.showRequest r " +
                        "JOIN r.customer c " +
                        "WHERE p.status = 'OPEN' AND c.vat = :customerVAT",
                ShowProposal.class
        );
        query.setParameter("customerVAT", VATNumber.valueOf(customerVAT));
        return query.getResultList();
    }
}
