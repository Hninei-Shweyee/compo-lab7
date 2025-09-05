package se311.lab.rest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se311.lab.entity.Organizer;
import se311.lab.service.OrganizerService;

import java.util.List;

@RestController
@RequestMapping("/organizers")
public class OrganizerController {

    private final OrganizerService organizerService;

    public OrganizerController(OrganizerService organizerService) {
        this.organizerService = organizerService;
    }

    // GET /organizers?pagesize=2&page=1
    @GetMapping
    public List<Organizer> list(
            @RequestParam(name = "pagesize", required = false) Integer pageSize,
            @RequestParam(name = "page", required = false) Integer page) {
        return organizerService.getOrganizers(pageSize, page);
    }

    // GET /organizers/size
    @GetMapping("/size")
    public Integer size() {
        return organizerService.getOrganizerSize();
    }

    // GET /organizers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Organizer> get(@PathVariable Long id) {
        Organizer o = organizerService.getOrganizer(id);
        return (o == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(o);
    }
}
