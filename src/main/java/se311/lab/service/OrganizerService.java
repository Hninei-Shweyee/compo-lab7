package se311.lab.service;

import se311.lab.entity.Organizer;
import java.util.List;

public interface  OrganizerService {
    Integer getOrganizerSize();
    List<Organizer> getOrganizers(Integer pageSize, Integer page);
    Organizer getOrganizer(Long id);
}
