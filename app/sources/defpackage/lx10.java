package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lx10 {
    public final Context a;
    public final Resources b;
    public final hm2 c;

    public lx10(Context context, Resources resources, hm2 hm2Var) {
        resources.getClass();
        hm2Var.getClass();
        this.a = context;
        this.b = resources;
        this.c = hm2Var;
    }

    public static kx10 a(kx10 kx10Var, boolean z) {
        kx10Var.getClass();
        return kx10.a(kx10Var, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, null, null, 0, 0, false, null, z, null, 805306367);
    }

    public static kx10 b(kx10 kx10Var, boolean z, Throwable th) {
        l3j l3jVar;
        kx10Var.getClass();
        if (th == null) {
            l3jVar = pt10.b;
        } else {
            l3jVar = th instanceof IOException ? qt10.b : qt10.c;
        }
        return kx10.a(kx10Var, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, l3jVar, z, null, false, false, false, null, null, null, null, 0, 0, false, null, false, null, 1073692671);
    }
}
