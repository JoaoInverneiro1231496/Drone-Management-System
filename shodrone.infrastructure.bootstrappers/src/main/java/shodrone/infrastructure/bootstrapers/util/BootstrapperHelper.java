package shodrone.infrastructure.bootstrapers.util;

import eapli.framework.domain.model.DomainEntity;

public class BootstrapperHelper {
    public static <T> T getLastElement(final Iterable<T> elements) {
        T lastElement = null;

        for (T element : elements) {
            lastElement = element;
        }

        return lastElement;
    }

    public static <T extends DomainEntity<I>, I extends Comparable<I>> T getElementByIdentity(final Iterable<T> elements, final I identity) {
        for (T element : elements) {
            if (element.identity().compareTo(identity) == 0) {
                return element;
            }
        }

        return null;
    }
}
