package entity;

public class Video {

    private int id;

    private String title;

    private String description;

    private String youtubeId;

    private int views;

    public Video() {
    }

    public Video(int id,
                 String title,
                 String description,
                 String youtubeId,
                 int views) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.youtubeId = youtubeId;
        this.views = views;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getYoutubeId() {
        return youtubeId;
    }

    public void setYoutubeId(String youtubeId) {
        this.youtubeId = youtubeId;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }
}