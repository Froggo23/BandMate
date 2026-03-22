package ian.choe.bandmate.service;

import ian.choe.bandmate.model.BandVid;
import ian.choe.bandmate.repository.BandRepository;

import java.util.List;

public class BandService {
    private final BandRepository bandRepository;
    private final CommentService commentService;
    public BandService(BandRepository bandRepository) { this.bandRepository = bandRepository; this.commentService = new CommentService(); }

    public List<BandVid> getMusic(int page, String query) {
        int count = 5;
        int start = (page - 1) * count;
        if (query != null && !query.isEmpty()) {
            return bandRepository.findMusicByQuery(query, count, start);
        } else {
            return bandRepository.findAllMusic(count, start);
        }
    }

    public int getTotalPages(String query) {
        int count = 5;
        long totalMusic;
        if (query != null && !query.isEmpty()) {
            totalMusic = bandRepository.countMusicByQuery(query);
        } else {
            totalMusic = bandRepository.countAllMusic();
        }
        return (int) Math.ceil((double) totalMusic / count);
    }

    public BandVid getMusicById(int musicId) {
        return bandRepository.findMusicById(musicId);
    }

    public void saveMusic(String title, String tags, String description, String imageUrl, String username) {
        bandRepository.save(title, tags, description, imageUrl, username);
    }


}
