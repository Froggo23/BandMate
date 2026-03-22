package ian.choe.bandmate.controller;
import ian.choe.bandmate.model.BandVid;
import ian.choe.bandmate.service.BandService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public class BandRestController {
    private final BandService bandService;
    public BandRestController(BandService bandService) { this.bandService = bandService; }

    @GetMapping("/music/{id}")
    public BandVid getMusicById(@PathVariable int id) {
        return bandService.getMusicById(id);
    }
}
