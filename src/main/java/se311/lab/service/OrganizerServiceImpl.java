package se311.lab.service;

import org.springframework.stereotype.Service;
import se311.lab.dao.OrganizerDao;
import se311.lab.entity.Organizer;

import java.util.List;

@Service
public class OrganizerServiceImpl implements OrganizerService {

    private final OrganizerDao organizerDao;

    public OrganizerServiceImpl(OrganizerDao organizerDao) {  // Spring injects this
        this.organizerDao = organizerDao;
    }

    @Override
    public Integer getOrganizerSize() {
        return organizerDao.getOrganizerSize();
    }

    @Override
    public List<Organizer> getOrganizers(Integer pageSize, Integer page) {
        return organizerDao.getOrganizers(pageSize, page);
    }

    @Override
    public Organizer getOrganizer(Long id) {
        return organizerDao.getOrganizer(id);
    }
}
