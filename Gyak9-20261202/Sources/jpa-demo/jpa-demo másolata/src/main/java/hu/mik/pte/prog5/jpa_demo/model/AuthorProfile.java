package hu.mik.pte.prog5.jpa_demo.model;

public class AuthorProfile {

    private Long authorId;

    private Author author;

    private String bio;

    private String website;

    protected AuthorProfile() {
    }

    public AuthorProfile(Author author, String bio, String website) {
        this.author = author;
        this.bio = bio;
        this.website = website;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public Author getAuthor() {
        return author;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    @Override
    public String toString() {
        return "AuthorProfile[authorId=" + authorId + "]";
    }
}
