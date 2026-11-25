package defpackage;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rc50 implements k250, s450, q150 {
    public final Context b;
    public final pa50 c;

    public rc50(Context context, pa50 pa50Var) {
        this.b = context;
        this.c = pa50Var;
    }

    @Override // defpackage.q150
    public final void D0() {
        if (((Boolean) qb40.d.c.a(xa40.z4)).booleanValue()) {
            c(this.b);
        }
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) {
        if (((Boolean) qb40.d.c.a(xa40.y4)).booleanValue()) {
            c(this.b);
        }
    }

    public final void c(Context context) {
        if (((Boolean) qb40.d.c.a(xa40.v4)).booleanValue()) {
            qp40.a.execute(new l650(this, context, (byte) 3));
        }
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        if (((Boolean) qb40.d.c.a(xa40.x4)).booleanValue()) {
            c(this.b);
        }
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
    }

    @Override // defpackage.s450
    public final void b(String str) {
    }
}
