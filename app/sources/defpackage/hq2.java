package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hq2 implements fgn {
    public static final hq2 a = new hq2();
    public static final evc b = evc.a("packageName");
    public static final evc c = evc.a("versionName");
    public static final evc d = evc.a("appBuildVersion");
    public static final evc e = evc.a("deviceManufacturer");
    public static final evc f = evc.a("currentProcessDetails");
    public static final evc g = evc.a("appProcessDetails");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        q21 q21Var = (q21) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, q21Var.a);
        ggnVar.a(c, q21Var.b);
        ggnVar.a(d, q21Var.c);
        ggnVar.a(e, Build.MANUFACTURER);
        ggnVar.a(f, q21Var.d);
        ggnVar.a(g, q21Var.e);
    }
}
