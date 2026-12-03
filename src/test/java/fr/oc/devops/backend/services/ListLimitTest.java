package fr.oc.devops.backend.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ListLimitTest {

    @Test
    void keepsTheRequestedLimitUpToTheMaximum() {
        Assertions.assertEquals(2, ListLimit.of(2));
    }

    @Test
    void capsTheRequestedLimitToTheMaximum() {
        Assertions.assertEquals(ListLimit.MAX, ListLimit.of(500));
    }

    @Test
    void usesTheMaximumWithoutAValidLimit() {
        Assertions.assertEquals(ListLimit.MAX, ListLimit.of(null));
        Assertions.assertEquals(ListLimit.MAX, ListLimit.of(0));
    }
}
