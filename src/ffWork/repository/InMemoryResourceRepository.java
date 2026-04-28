package ffWork.repository;

import ffWork.domain.resource.Resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryResourceRepository implements ResourceRepository {
    private final List<Resource> resources = new ArrayList<>();

    @Override
    public void add(Resource resource) {
        resources.add(resource);
    }

    @Override
    public Optional<Resource> findByName(String name) {
        for (Resource resource : resources) {
            if (resource.getName().equals(name)) {
                return Optional.of(resource);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Resource> findAll() {
        return List.copyOf(resources);
    }
}
