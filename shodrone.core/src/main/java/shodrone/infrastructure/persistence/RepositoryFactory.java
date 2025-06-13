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
package shodrone.infrastructure.persistence;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.domain.repositories.UserRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventConsumptionRepository;
import eapli.framework.infrastructure.pubsub.impl.simplepersistent.repositories.EventRecordRepository;
import shodrone.dslManagement.repositories.DSLVersionRepository;
import shodrone.categoryManagement.repositories.CategoryRepository;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.droneManagement.repositories.DroneRepository;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.figureManagement.repositories.FigureRepository;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.showRequestManagement.repositories.ShowRequestRepository;
import shodrone.showProposalPluginManagement.repositories.ShowProposalPluginRepository;
import shodrone.templateManagement.repositories.TemplateRepository;
import shodrone.userManagement.repositories.ShodroneUserRepository;

/**
 * The interface for the repository factory.
 *
 * @author Paulo Gandra Sousa
 */
public interface RepositoryFactory {

	/**
	 * Factory method to create a transactional context to use in the repositories
	 *
	 * @return
	 */
	TransactionalContext newTransactionalContext();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	UserRepository users(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	UserRepository users();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	ShodroneUserRepository shodroneUsers(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	ShodroneUserRepository shodroneUsers();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	CustomerRepository customers(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	CustomerRepository customers();

	EventConsumptionRepository eventConsumption();

	EventRecordRepository eventRecord();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	ShowRequestRepository showRequests(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	ShowRequestRepository showRequests();


	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	FigureRepository figures(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	FigureRepository figures();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	CategoryRepository categories(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	CategoryRepository categories();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	TemplateRepository templates(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	TemplateRepository templates();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	ShowProposalRepository showProposals(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	ShowProposalRepository showProposals();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	DroneModelRepository droneModels(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	DroneModelRepository droneModels();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	DroneRepository drones(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	DroneRepository drones();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	DSLVersionRepository dslVersions(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	DSLVersionRepository dslVersions();

	/**
	 * @param autoTx the transactional context to enroll
	 *
	 * @return
	 */
	ShowProposalPluginRepository showProposalPlugins(TransactionalContext autoTx);

	/**
	 * repository will be created in auto transaction mode
	 *
	 * @return
	 */
	ShowProposalPluginRepository showProposalPlugins();
}
