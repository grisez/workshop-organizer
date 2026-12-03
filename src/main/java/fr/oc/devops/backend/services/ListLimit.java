package fr.oc.devops.backend.services;

final class ListLimit {

    // Maximum documented by the "limit" parameter of the API specification
    static final int MAX = 100;

    private ListLimit() {
    }

    static int of(Integer requested) {
        return requested != null && requested > 0 ? Math.min(requested, MAX) : MAX;
    }
}
