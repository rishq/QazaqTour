package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x7j {
    public static final x7j b = new x7j(new y7j(new LocaleList(new Locale[0])));
    public final y7j a;

    public x7j(y7j y7jVar) {
        this.a = y7jVar;
    }

    public static x7j a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return new x7j(new y7j(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x7j) {
            return this.a.equals(((x7j) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
