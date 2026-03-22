package ian.choe.bandmate.model;

import lombok.Data;

@Data
public class BandVid {
    private Integer id;
    private String title;
    private String category;
    private String description;
    private String imageUrl;
    private Integer upvotes;
    private Integer views;
    private String uploaderUsername;
    private String uploaderProfileImg;
}