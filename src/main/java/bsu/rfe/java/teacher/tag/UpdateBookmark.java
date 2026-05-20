package bsu.rfe.java.teacher.tag;

import bsu.rfe.java.teacher.entity.Ad;
import bsu.rfe.java.teacher.entity.User;
import bsu.rfe.java.teacher.entity.UserList;
import bsu.rfe.java.teacher.helper.UserListHelper;
import java.io.IOException;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.PageContext;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class UpdateBookmark extends SimpleTagSupport {

    private Ad ad;
    private String action;

    public void setAd(Ad ad) {
        this.ad = ad;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void doTag() throws JspException, IOException {
        String errorMessage = null;
        User currentUser = (User) getJspContext().getAttribute("authUser", PageContext.SESSION_SCOPE);
        UserList userList = (UserList) getJspContext().getAttribute("users", PageContext.APPLICATION_SCOPE);
        if (currentUser == null) {
            errorMessage = "Добавлять объявления в закладки могут только зарегистрированные пользователи!";
        } else if (ad == null) {
            errorMessage = "Объявление не найдено!";
        }
        if (errorMessage == null) {
            if ("remove".equals(action)) {
                currentUser.removeBookmark(ad);
            } else {
                currentUser.addBookmark(ad);
            }
            UserListHelper.saveUserList(userList);
        }
        getJspContext().setAttribute("errorMessage", errorMessage, PageContext.SESSION_SCOPE);
    }
}
