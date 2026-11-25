package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.alltrails.alltrails.app.AllTrailsApplication;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b8j {
    public static final v2y a = myh.b(new a8j((byte) 0));

    public static String a() {
        String country = w2l.j.T0().getCountry();
        if (TextUtils.isDigitsOnly(country)) {
            return null;
        }
        return country;
    }

    public static Context b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        AllTrailsApplication allTrailsApplication = applicationContext instanceof AllTrailsApplication ? (AllTrailsApplication) applicationContext : null;
        if (!(allTrailsApplication != null ? allTrailsApplication.d.d() : false) && !v7j.a()) {
            return context;
        }
        Locale locale = (Locale) a.getValue();
        locale.getClass();
        Locale.setDefault(locale);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }
}
