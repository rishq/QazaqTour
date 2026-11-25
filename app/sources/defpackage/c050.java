package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c050 implements k250, s450 {
    public final Context b;
    public final dq50 c;
    public final VersionInfoParcel d;
    public final mp60 e;
    public final pb50 f;
    public final is50 g;

    public c050(Context context, dq50 dq50Var, VersionInfoParcel versionInfoParcel, mp60 mp60Var, pb50 pb50Var, is50 is50Var) {
        this.b = context;
        this.c = dq50Var;
        this.d = versionInfoParcel;
        this.e = mp60Var;
        this.f = pb50Var;
        this.g = is50Var;
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) {
        if (((Boolean) qb40.d.c.a(xa40.U3)).booleanValue()) {
            c();
        }
    }

    public final void c() {
        if (((Boolean) qb40.d.c.a(xa40.T3)).booleanValue()) {
            String str = this.c.f;
            gp40 gp40VarN = this.e.n();
            g470.A.j.P(this.b, this.d, false, gp40VarN, gp40VarN.d, str, null, this.g, null, null);
        }
        this.f.b();
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        c();
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
    }

    @Override // defpackage.s450
    public final void b(String str) {
    }
}
