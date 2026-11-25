package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class spk implements ni20 {
    public final /* synthetic */ wpk b;

    public spk(wpk wpkVar) {
        this.b = wpkVar;
    }

    @Override // defpackage.ni20
    public final void a() {
        wpk wpkVar = this.b;
        Surface surface = wpkVar.A2;
        if (surface != null) {
            vd2 vd2Var = wpkVar.h2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new li((Object) vd2Var, (Object) surface, SystemClock.elapsedRealtime(), (byte) 5));
            }
            wpkVar.D2 = true;
        }
    }

    @Override // defpackage.ni20
    public final void c() {
        wpk wpkVar = this.b;
        if (wpkVar.A2 != null) {
            wpkVar.U0(0, 1);
        }
    }

    @Override // defpackage.ni20
    public final void d() {
        q2b q2bVar = this.b.I;
        if (q2bVar != null) {
            q2bVar.a();
        }
    }

    @Override // defpackage.ni20
    public final void b(pi20 pi20Var) {
    }
}
