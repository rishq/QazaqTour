package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aqr {
    public final hz0 a;
    public final ype b;
    public final s9 c;

    public aqr(hz0 hz0Var, ype ypeVar, s9 s9Var) {
        hz0Var.getClass();
        ypeVar.getClass();
        s9Var.getClass();
        this.a = hz0Var;
        this.b = ypeVar;
        this.c = s9Var;
    }

    public final void a(mx0 mx0Var) {
        mx0Var.getClass();
        boolean zP = nh60.p(this.b.a);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        str.getClass();
        this.a.b(new bar(Boolean.valueOf(zP), str, mx0Var));
    }
}
