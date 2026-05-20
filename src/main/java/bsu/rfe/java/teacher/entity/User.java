package bsu.rfe.java.teacher.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class User implements Serializable, Identifiable {

    private static final long serialVersionUID = -5363773994153628499L;

    private int id;
    private String login = "";
    private String name = "";
    private String password = "";
    private String email = "";
    private Set<Integer> bookmarkIds = new HashSet<Integer>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Integer> getBookmarkIds() {
        if (bookmarkIds == null) {
            bookmarkIds = new HashSet<Integer>();
        }
        return bookmarkIds;
    }

    public void setBookmarkIds(Set<Integer> bookmarkIds) {
        this.bookmarkIds = bookmarkIds;
    }

    public boolean isBookmarked(Ad ad) {
        return ad != null && getBookmarkIds().contains(ad.getId());
    }

    public void addBookmark(Ad ad) {
        if (ad != null) {
            getBookmarkIds().add(ad.getId());
        }
    }

    public void removeBookmark(Ad ad) {
        if (ad != null) {
            getBookmarkIds().remove(ad.getId());
        }
    }

    public int hashCode() {
        return id;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        User other = (User) obj;
        return id == other.id;
    }
}
