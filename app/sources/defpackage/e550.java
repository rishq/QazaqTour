package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e550 implements q150, y070, g150 {
    public final Context b;
    public final gt40 c;
    public final fp50 d;
    public final VersionInfoParcel e;
    public final hg50 f;
    public lg50 g;

    public e550(Context context, gt40 gt40Var, fp50 fp50Var, VersionInfoParcel versionInfoParcel, hg50 hg50Var) {
        this.b = context;
        this.c = gt40Var;
        this.d = fp50Var;
        this.e = versionInfoParcel;
        this.f = hg50Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        gt40 gt40Var;
        gg50 gg50Var;
        fg50 fg50Var;
        fp50 fp50Var = this.d;
        if (!fp50Var.T || (gt40Var = this.c) == null) {
            return;
        }
        u4u u4uVar = g470.A.v;
        if (u4u.l(this.b)) {
            if (a()) {
                this.f.b();
                return;
            }
            VersionInfoParcel versionInfoParcel = this.e;
            String str = versionInfoParcel.c + "." + versionInfoParcel.d;
            sk40 sk40Var = fp50Var.V;
            String str2 = sk40Var.o() + (-1) != 1 ? "javascript" : null;
            if (sk40Var.o() == 1) {
                fg50Var = fg50.VIDEO;
                gg50Var = gg50.DEFINED_BY_JAVASCRIPT;
            } else {
                gg50Var = fp50Var.Y == 2 ? gg50.UNSPECIFIED : gg50.BEGIN_TO_RENDER;
                fg50Var = fg50.HTML_DISPLAY;
            }
            this.g = u4u.g(str, gt40Var.u(), str2, gg50Var, fg50Var, fp50Var.l0);
            View viewK = gt40Var.K();
            lg50 lg50Var = this.g;
            if (lg50Var != null) {
                xt50 xt50Var = lg50Var.a;
                if (((Boolean) qb40.d.c.a(xa40.W4)).booleanValue()) {
                    u4u.j(xt50Var, gt40Var.u());
                    for (View view : gt40Var.b0()) {
                        u4u u4uVar2 = g470.A.v;
                        u4u.p(new z250(xt50Var, view, (byte) 5));
                    }
                } else {
                    u4u.j(xt50Var, viewK);
                }
                gt40Var.Z0(this.g);
                u4u u4uVar3 = g470.A.v;
                u4u.k(xt50Var);
                gt40Var.c("onSdkLoaded", new j52(0));
            }
        }
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        this.g = null;
    }

    @Override // defpackage.g150
    public final void L() {
        gt40 gt40Var;
        if (a()) {
            this.f.a();
        } else {
            if (this.g == null || (gt40Var = this.c) == null) {
                return;
            }
            if (((Boolean) qb40.d.c.a(xa40.a5)).booleanValue()) {
                gt40Var.c("onSdkImpression", new j52(0));
            }
        }
    }

    public final boolean a() {
        f2w f2wVar;
        if (!((Boolean) qb40.d.c.a(xa40.X4)).booleanValue()) {
            return false;
        }
        hg50 hg50Var = this.f;
        synchronized (hg50Var) {
            f2wVar = hg50Var.f;
        }
        return f2wVar != null;
    }

    @Override // defpackage.y070
    public final void i1() {
        gt40 gt40Var;
        if (((Boolean) qb40.d.c.a(xa40.a5)).booleanValue() || (gt40Var = this.c) == null) {
            return;
        }
        if (this.g != null || a()) {
            if (this.g != null) {
                gt40Var.c("onSdkImpression", new j52(0));
            } else {
                this.f.a();
            }
        }
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }

    @Override // defpackage.y070
    public final void g0() {
    }

    @Override // defpackage.y070
    public final void l0() {
    }
}
