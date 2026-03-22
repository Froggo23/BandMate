package ian.choe.bandmate.controller;

import ian.choe.bandmate.model.BandVid;
import ian.choe.bandmate.service.CommentService;
import ian.choe.bandmate.service.BandService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

public class BandController {
    private final BandService bandService;
    private final CommentService commentService;
    public BandController(BandService bandService, CommentService commentService) { this.bandService = bandService; this.commentService = commentService; }

    @GetMapping("/")
    public String home(Model model, // <- 이거뭐임
                       @RequestParam(name = "page", defaultValue = "1") int page,
                       @RequestParam(name = "query", required = false) String query,
                       HttpServletResponse response){
        List<BandVid> musicList = bandService.getMusic(page, query);
        int totalPages = bandService.getTotalPages(query);

        model.addAttribute("musicList", musicList);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("currentPage", page);
        model.addAttribute("query", query);

        return "home";
    }
}
