package bsu.rfe.java.teacher.tag;

import bsu.rfe.java.teacher.entity.Ad;
import bsu.rfe.java.teacher.entity.AdList;
import bsu.rfe.java.teacher.entity.User;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.PageContext;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class GetAds extends SimpleTagSupport {

    private int id = 0;
    private String range;
    private String sort;
    private char dir;
    private String var;

    public void setId(int id) {
        this.id = id;
    }

    public void setRange(String range) {
        this.range = range == null ? null : range.toLowerCase();
    }

    public void setSort(String sort) {
        this.sort = sort == null ? null : sort.toLowerCase();
    }

    public void setDir(char dir) {
        this.dir = Character.toLowerCase(dir);
    }

    public void setVar(String var) {
        this.var = var;
    }

    public void doTag() throws JspException, IOException {
        final AdList adList = (AdList) getJspContext().getAttribute("ads", PageContext.APPLICATION_SCOPE);
        if (id > 0) {
            for (Ad ad : adList.getAds()) {
                if (ad.getId() == id) {
                    getJspContext().setAttribute(var, ad, PageContext.PAGE_SCOPE);
                }
            }
        } else {
            final User authUser = (User) getJspContext().getAttribute("authUser", PageContext.SESSION_SCOPE);
            ArrayList<Ad> sortedList = new ArrayList<Ad>();
            for (Ad ad : adList.getAds()) {
                if (isVisible(ad, authUser)) {
                    sortedList.add(ad);
                }
            }
            Comparator<Ad> comparator = new Comparator<Ad>() {
                public int compare(Ad ad1, Ad ad2) {
                    int result;
                    if ("date".equals(sort)) {
                        result = ad1.getLastModified().compareTo(ad2.getLastModified());
                    } else if ("subject".equals(sort)) {
                        result = ad1.getSubject().compareTo(ad2.getSubject());
                    } else {
                        result = ad1.getAuthor().getName().compareTo(ad2.getAuthor().getName());
                    }
                    if (dir == 'd') {
                        result = -result;
                    }
                    return result;
                }
            };
            if (sortedList.size() == 0) {
                getJspContext().setAttribute(var, null, PageContext.PAGE_SCOPE);
            } else {
                Collections.sort(sortedList, comparator);
                getJspContext().setAttribute(var, sortedList, PageContext.PAGE_SCOPE);
            }
        }
    }

    private boolean isVisible(Ad ad, User authUser) {
        if ("my".equals(range)) {
            return authUser != null && authUser.getId() == ad.getAuthorId();
        }
        if ("bookmarks".equals(range)) {
            return authUser != null && authUser.getBookmarkIds().contains(ad.getId());
        }
        return true;
    }
}
