package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sy40 implements q150, g150 {
    public final Context b;
    public final gt40 c;
    public final fp50 d;
    public final VersionInfoParcel e;
    public lg50 f;
    public boolean g;
    public final hg50 h;

    public sy40(Context context, gt40 gt40Var, fp50 fp50Var, VersionInfoParcel versionInfoParcel, hg50 hg50Var) {
        this.b = context;
        this.c = gt40Var;
        this.d = fp50Var;
        this.e = versionInfoParcel;
        this.h = hg50Var;
    }

    @Override // defpackage.q150
    public final synchronized void D0() {
        boolean z;
        if (((Boolean) qb40.d.c.a(xa40.X4)).booleanValue()) {
            hg50 hg50Var = this.h;
            synchronized (hg50Var) {
                z = hg50Var.f != null;
            }
        }
        if (z) {
            this.h.b();
        } else {
            if (this.g) {
                return;
            }
            a();
        }
    }

    @Override // defpackage.g150
    public final synchronized void L() {
        boolean z;
        gt40 gt40Var;
        if (((Boolean) qb40.d.c.a(xa40.X4)).booleanValue()) {
            hg50 hg50Var = this.h;
            synchronized (hg50Var) {
                z = hg50Var.f != null;
            }
        }
        if (z) {
            this.h.a();
            return;
        }
        if (!this.g) {
            a();
        }
        if (!this.d.T || this.f == null || (gt40Var = this.c) == null) {
            return;
        }
        gt40Var.c("onSdkImpression", new j52(0));
    }

    public final synchronized void a() {
        gg50 gg50Var;
        fg50 fg50Var;
        try {
            if (this.d.T && this.c != null) {
                Context context = this.b;
                u4u u4uVar = g470.A.v;
                if (u4u.l(context)) {
                    VersionInfoParcel versionInfoParcel = this.e;
                    String str = versionInfoParcel.c + "." + versionInfoParcel.d;
                    sk40 sk40Var = this.d.V;
                    String str2 = sk40Var.o() + (-1) != 1 ? "javascript" : null;
                    if (sk40Var.o() == 1) {
                        fg50Var = fg50.VIDEO;
                        gg50Var = gg50.DEFINED_BY_JAVASCRIPT;
                    } else {
                        fp50 fp50Var = this.d;
                        fg50 fg50Var2 = fg50.HTML_DISPLAY;
                        gg50Var = fp50Var.e == 1 ? gg50.ONE_PIXEL : gg50.BEGIN_TO_RENDER;
                        fg50Var = fg50Var2;
                    }
                    this.f = u4u.g(str, this.c.u(), str2, gg50Var, fg50Var, this.d.l0);
                    View viewK = this.c.K();
                    lg50 lg50Var = this.f;
                    if (lg50Var != null) {
                        xt50 xt50Var = lg50Var.a;
                        if (((Boolean) qb40.d.c.a(xa40.W4)).booleanValue()) {
                            u4u.j(xt50Var, this.c.u());
                            for (View view : this.c.b0()) {
                                u4u u4uVar2 = g470.A.v;
                                u4u.p(new z250(xt50Var, view, (byte) 5));
                            }
                        } else {
                            u4u.j(xt50Var, viewK);
                        }
                        this.c.Z0(this.f);
                        u4u u4uVar3 = g470.A.v;
                        u4u.k(xt50Var);
                        this.g = true;
                        this.c.c("onSdkLoaded", new j52(0));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
