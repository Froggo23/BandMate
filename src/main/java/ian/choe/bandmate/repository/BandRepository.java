package ian.choe.bandmate.repository;

import ian.choe.bandmate.model.BandVid;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class BandRepository {
    // NEED TO CHANGE img_url -> something else. thinking of alternative

    private final JdbcTemplate jdbcTemplate;

    public BandRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<BandVid> findMusicByQuery(String query, int count, int start) {
        String sql = "SELECT * FROM public.music WHERE title ILIKE ? OR description ILIKE ? ORDER BY id DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BandVid.class), "%" + query + "%", "%" + query + "%", count, start);
    }

    public List<BandVid> findAllMusic(int count, int start) {
        String sql = "SELECT * FROM music ORDER BY id DESC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BandVid.class), count, start);
    }

    public long countMusicByQuery(String query) {
        String sql = "SELECT COUNT(*) FROM music WHERE title ILIKE ? OR description ILIKE ?";
        return jdbcTemplate.queryForObject(sql, Long.class, "%" + query + "%", "%" + query + "%");
    }

    public long countAllMusic() {
        String sql = "SELECT COUNT(*) FROM music";
        return jdbcTemplate.queryForObject(sql, Long.class);
    }

    public BandVid findMusicById(int musicId) {
        String sql = "SELECT a.*, u.username AS uploaderUsername, u.profile_img AS uploaderProfileImg " +
                "FROM music a " +
                "LEFT JOIN users u ON a.uploader_username = u.username " +
                "WHERE a.id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(BandVid.class), musicId);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public void save(String title, String tags, String description, String imageUrl, String username) {
        String sql = "INSERT INTO music (title, category, description, image_url, uploader_username) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, title, tags, description, imageUrl, username);
    }
}
