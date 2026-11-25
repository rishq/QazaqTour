package defpackage;

import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m640 extends vp60 {
    public long e;
    public String f;

    @Override // defpackage.vp60
    public final boolean X1() {
        Calendar calendar = Calendar.getInstance();
        this.e = ((long) (calendar.get(16) + calendar.get(15))) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f = d6e.o(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    public final long Y1() {
        V1();
        return this.e;
    }

    public final String Z1() {
        V1();
        return this.f;
    }
}
