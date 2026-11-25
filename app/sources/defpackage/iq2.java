package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iq2 implements fgn {
    public static final iq2 a = new iq2();
    public static final evc b = evc.a("appId");
    public static final evc c = evc.a("deviceModel");
    public static final evc d = evc.a("sessionSdkVersion");
    public static final evc e = evc.a("osVersion");
    public static final evc f = evc.a("logEnvironment");
    public static final evc g = evc.a("androidAppInfo");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        wp1 wp1Var = (wp1) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, wp1Var.a);
        ggnVar.a(c, Build.MODEL);
        ggnVar.a(d, "2.0.6");
        ggnVar.a(e, Build.VERSION.RELEASE);
        ggnVar.a(f, wp1Var.b);
        ggnVar.a(g, wp1Var.c);
    }
}
