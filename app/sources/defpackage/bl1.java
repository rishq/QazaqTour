package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl1 {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static x7j b(Configuration configuration) {
        return x7j.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(x7j x7jVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(x7jVar.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, x7j x7jVar) {
        configuration.setLocales(LocaleList.forLanguageTags(x7jVar.a.a.toLanguageTags()));
    }
}
