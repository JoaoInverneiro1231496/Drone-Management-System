/*
 * Copyright (c) 2013-2024 the original author or authors.
 *
 * MIT License
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package shodrone.infrastructure.persistence.inmemory;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.authz.repositories.impl.inmemory.InMemoryUserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import shodrone.DSLPluginManagement.repositories.DSLPluginRepository;
import shodrone.DSLVersionManagement.repositories.DSLVersionRepository;
import shodrone.categoryManagement.repositories.CategoryRepository;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.infrastructure.bootstrapers.ShodroneBootstrapper;
import shodrone.infrastructure.persistence.RepositoryFactory;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.repositories.ShodroneUserRepository;

/**
 * @author nuno on 20/03/16.
 */
public class InMemoryRepositoryFactory implements RepositoryFactory {

	@Override
	public UserRepository users(final TransactionalContext tx) {
		return new InMemoryUserRepository();
	}

	@Override
	public UserRepository users() {
		return users(null);
	}

	@Override
	public ShodroneUserRepository shodroneUsers(TransactionalContext autoTx) {
		return new InMemoryShodroneUserRepository();
	}

	@Override
	public ShodroneUserRepository shodroneUsers() {
		return shodroneUsers(null);
	}

	@Override
	public CustomerRepository customers(TransactionalContext autoTx) {
		return new InMemoryCustomerRepository();
	}

	@Override
	public CustomerRepository customers() {
		return customers(null);
	}

	@Override
	public ShowRequestRepository showRequests(TransactionalContext autoTx) {return new InMemoryShowRequestRepository();}

	@Override
	public ShowRequestRepository showRequests() {return showRequests(null);}

	@Override
	public FigureRepository figures(TransactionalContext autoTx) {
		return new InMemoryFigureRepository();
	}

	@Override
	public FigureRepository figures() {
		return figures(null);
	}

	@Override
	public CategoryRepository categories(TransactionalContext autoTx) {return new InMemoryCategoryRepository();}

	@Override
	public CategoryRepository categories() {return categories(null);}

	@Override
	public TemplateRepository templates(TransactionalContext autoTx) {
		return new InMemoryTemplateRepository();
	}

	@Override
	public TemplateRepository templates() {
		return templates(null);
	}

	@Override
	public ShowProposalRepository showProposals(TransactionalContext autoTx) {
		return new InMemoryShowProposalRepository();
	}

	@Override
	public ShowProposalRepository showProposals() {
		return showProposals(null);
	}

	@Override
	public DroneModelRepository droneModels(TransactionalContext autoTx) {
		return new InMemoryDroneModelRepository();
	}

	@Override
	public DroneModelRepository droneModels() {return droneModels(null);}

	@Override
	public DroneRepository drones(TransactionalContext autoTx) {return new InMemoryDroneRepository();}

	@Override
	public DroneRepository drones() {return drones(null);}

	@Override
	public DSLVersionRepository dslVersions(TransactionalContext autoTx) {
		return new InMemoryDSLVersionRepository();
	}

	@Override
	public DSLVersionRepository dslVersions() {
		return dslVersions(null);
	}

	@Override
	public DSLPluginRepository dslPlugins(TransactionalContext autoTx) {
		return new InMemoryDSLPluginRepository();
	}

	@Override
	public DSLPluginRepository dslPlugins() {
		return dslPlugins(null);
	}

	@Override
	public TransactionalContext newTransactionalContext() {
		// In memory does not support transactions
		return null;
	}

	@Override
	public EventConsumptionRepository eventConsumption() {
		throw new IllegalStateException("Not implemented yet.");
	}

	@Override
	public EventRecordRepository eventRecord() {
		throw new IllegalStateException("Not implemented yet.");
	}
}
