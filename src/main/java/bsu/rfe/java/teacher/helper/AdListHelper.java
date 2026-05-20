package bsu.rfe.java.teacher.helper;

import bsu.rfe.java.teacher.entity.AdList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.servlet.ServletContext;

public abstract class AdListHelper {

    private static final String ADS_FILENAME = "WEB-INF/ads.dat";
    private static String adsPath = null;

    public static AdList readAdList(ServletContext context) {
        try {
            adsPath = context.getRealPath(ADS_FILENAME);
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(adsPath));
            return (AdList) in.readObject();
        } catch (Exception e) {
            return new AdList();
        }
    }

    public static void saveAdList(AdList ads) {
        synchronized (ads) {
            try {
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(adsPath));
                out.writeObject(ads);
                out.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
