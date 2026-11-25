package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e89 {
    public final Context a;

    public e89(Context context) {
        this.a = context;
    }

    public static /* synthetic */ tfg b(e89 e89Var, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5 = (i & 4) != 0;
        if ((i & 8) != 0) {
            z3 = false;
        }
        return e89Var.a(z, z2, z5, z3, (i & 16) != 0 ? false : z4);
    }

    public final tfg a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean zC = c("com.instagram.android");
        boolean z6 = c("com.facebook.katana") && !(z5 && zC);
        nyv nyvVar = nyv.e;
        if (!z4) {
            nyvVar = null;
        }
        qyv qyvVar = qyv.e;
        if (!z2) {
            qyvVar = null;
        }
        ryv ryvVar = ryv.e;
        if (!zC) {
            ryvVar = null;
        }
        pyv pyvVar = pyv.e;
        if (!z6) {
            pyvVar = null;
        }
        uyv uyvVar = uyv.e;
        if (!c("com.zhiliaoapp.musically")) {
            uyvVar = null;
        }
        oyv oyvVar = oyv.e;
        if (!z) {
            oyvVar = null;
        }
        return isg.c0(w52.v(new vyv[]{nyvVar, qyvVar, ryvVar, pyvVar, uyvVar, syv.e, oyvVar, z3 ? tyv.e : null}));
    }

    public final boolean c(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            this.a.getPackageManager().getPackageInfo(str, 0);
            fctVar = Boolean.TRUE;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            fctVar = Boolean.FALSE;
        }
        return ((Boolean) fctVar).booleanValue();
    }
}
