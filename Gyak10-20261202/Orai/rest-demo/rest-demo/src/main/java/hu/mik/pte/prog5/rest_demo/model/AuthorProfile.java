package hu.mik.pte.prog5.rest_demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;

@Entity
public class AuthorProfile {

    @Id
    private Long authorId;

    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "author_id")
    private Author author;

    @Column(columnDefinition = "text")
    private String bio;

    @Column(length = 200)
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
