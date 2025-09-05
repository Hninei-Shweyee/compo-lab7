package se311.lab.dao;

import org.springframework.stereotype.Repository;
import se311.lab.entity.Organizer;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OrganizerDaoImpl implements OrganizerDao {

    private final List<Organizer> organizers = new ArrayList<>();

    @PostConstruct
    void seed() {
        // sample data
        organizers.add(new Organizer(1L, "Tech Mart", "123 Main St"));
        organizers.add(new Organizer(2L, "Sunrise Org", "45 River Rd"));
        organizers.add(new Organizer(3L, "Green Events", "9 Oak Ave"));
        organizers.add(new Organizer(4L, "Blue Sky Co", "88 Sunset Blvd"));
        organizers.add(new Organizer(5L, "Nova Group", "5 Galaxy Way"));
    }

    @Override
    public Integer getOrganizerSize() {
        return organizers.size();
    }

    @Override
    public List<Organizer> getOrganizers(Integer pageSize, Integer page) {
        // defaults
        int size = (pageSize == null || pageSize <= 0) ? organizers.size() : pageSize;
        int p = (page == null || page <= 0) ? 1 : page;

        int from = (p - 1) * size;
        if (from >= organizers.size()) return new ArrayList<>();

        int to = Math.min(from + size, organizers.size());
        return new ArrayList<>(organizers.subList(from, to));
    }

    @Override
    public Organizer getOrganizer(Long id) {
        if (id == null) return null;
        for (Organizer o : organizers) {
            if (id.equals(o.getId())) return o;
        }
        return null;
    }
}
