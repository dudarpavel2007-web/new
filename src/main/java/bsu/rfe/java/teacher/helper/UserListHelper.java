package bsu.rfe.java.teacher.helper;

import bsu.rfe.java.teacher.entity.UserList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.servlet.ServletContext;

public abstract class UserListHelper {

    private static final String USERS_FILENAME = "WEB-INF/users.dat";
    private static String usersPath = null;

    public static UserList readUserList(ServletContext context) {
        try {
            usersPath = context.getRealPath(USERS_FILENAME);
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(usersPath));
            return (UserList) in.readObject();
        } catch (Exception e) {
            return new UserList();
        }
    }

    public static void saveUserList(UserList users) {
        synchronized (users) {
            try {
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(usersPath));
                out.writeObject(users);
                out.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
