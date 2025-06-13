/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package shodrone.infrastructure.persistence.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.authz.repositories.impl.jpa.JpaAutoTxUserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.jpa.JpaAutoTxEventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.jpa.JpaAutoTxEventRecordRepository;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.categoryManagement.repositories.CategoryRepository;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.Application;
import shodrone.infrastructure.persistence.RepositoryFactory;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.repositories.ShodroneUserRepository;

/**
 * The repository factory for JPA repositories.
 * <p>
 * This is the concrete factory in the Abstract Factory (GoF) pattern
 * </p>
 *
 * @author nuno 21/03/16
 */
public class JpaRepositoryFactory implements RepositoryFactory {

	@Override
	public UserRepository users(final TransactionalContext autoTx) {
		return new JpaAutoTxUserRepository(autoTx);
	}

	@Override
	public UserRepository users() {
		return new JpaAutoTxUserRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}

	@Override
	public ShodroneUserRepository shodroneUsers(TransactionalContext autoTx) {
		return new JpaShodroneUserRepository(autoTx);
	}

	@Override
	public ShodroneUserRepository shodroneUsers() {
		return new JpaShodroneUserRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public CustomerRepository customers(TransactionalContext autoTx) {
		return new JpaCustomerRepository(autoTx);
	}

	@Override
	public CustomerRepository customers() {
		return new JpaCustomerRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public ShowRequestRepository showRequests(TransactionalContext autoTx) {return new JpaShowRequestRepository(autoTx);}

	@Override
	public ShowRequestRepository showRequests() {
		return new JpaShowRequestRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public FigureRepository figures(TransactionalContext autoTx) {
		return new JpaFigureRepository(autoTx);
	}

	@Override
	public FigureRepository figures() {
		return new JpaFigureRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public CategoryRepository categories(TransactionalContext autoTx) {return new JpaCategoryRepository(autoTx);}

	@Override
	public CategoryRepository categories() {
		return new JpaCategoryRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public TemplateRepository templates(TransactionalContext autoTx) {
		return new JpaTemplateRepository(autoTx);
	}

	@Override
	public TemplateRepository templates() {
		return new JpaTemplateRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public ShowProposalRepository showProposals(TransactionalContext autoTx) {
		return new JpaShowProposalRepository(autoTx);
	}

	@Override
	public ShowProposalRepository showProposals() {
		return new JpaShowProposalRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public DroneModelRepository droneModels(TransactionalContext autoTx) {
		return new JpaDroneModelRepository(autoTx);
	}

	@Override
	public DroneModelRepository droneModels() {
		return new JpaDroneModelRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public DroneRepository drones(TransactionalContext autoTx) {return new JpaDroneRepository(autoTx);}

	@Override
	public DroneRepository drones() {
		return new JpaDroneRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public DSLVersionRepository dslVersions(TransactionalContext autoTx) {
		return new JpaDSLVersionRepository(autoTx);
	}

	@Override
	public DSLVersionRepository dslVersions() {
		return new JpaDSLVersionRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public ShowProposalPluginRepository showProposalPlugins(TransactionalContext autoTx) {
		return new JpaShowProposalPluginRepository(autoTx);
	}

	@Override
	public ShowProposalPluginRepository showProposalPlugins() {
		return new JpaShowProposalPluginRepository(Application.settings().persistenceUnitName());
	}

	@Override
	public TransactionalContext newTransactionalContext() {
		return JpaAutoTxRepository.buildTransactionalContext(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}

	@Override
	public EventConsumptionRepository eventConsumption() {
		return new JpaAutoTxEventConsumptionRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}

	@Override
	public EventRecordRepository eventRecord() {
		return new JpaAutoTxEventRecordRepository(Application.settings().persistenceUnitName(),
				Application.settings().extendedPersistenceProperties());
	}
}
