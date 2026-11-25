package defpackage;

import android.os.SystemClock;
import androidx.compose.runtime.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kz6 extends b2p {
    public b2p f;
    public final b2p g;
    public final zh6 h;
    public final int i;
    public final boolean j;
    public boolean m;
    public final hqw k = b.b(0);
    public long l = -1;
    public final fqw n = b.a(1.0f);
    public final uhl o = b.d(null, vlf.t);

    public kz6(b2p b2pVar, b2p b2pVar2, zh6 zh6Var, int i, boolean z) {
        this.f = b2pVar;
        this.g = b2pVar2;
        this.h = zh6Var;
        this.i = i;
        this.j = z;
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.n.h(f);
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        ((nqw) this.o).setValue(wz4Var);
    }

    @Override // defpackage.b2p
    public final long g() {
        b2p b2pVar = this.f;
        long jG = b2pVar != null ? b2pVar.g() : 0L;
        b2p b2pVar2 = this.g;
        long jG2 = b2pVar2 != null ? b2pVar2.g() : 0L;
        boolean z = jG != 9205357640488583168L;
        boolean z2 = jG2 != 9205357640488583168L;
        if (z && z2) {
            return o41.b(Math.max(bhw.e(jG), bhw.e(jG2)), Math.max(bhw.c(jG), bhw.c(jG2)));
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        boolean z = this.m;
        fqw fqwVar = this.n;
        b2p b2pVar = this.g;
        if (z) {
            j(yr9Var, b2pVar, fqwVar.g());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.l;
        if (j == -1) {
            this.l = jUptimeMillis;
            j = jUptimeMillis;
        }
        float f = (jUptimeMillis - j) / this.i;
        float fG = fqwVar.g() * ixr.c(f, 0.0f, 1.0f);
        float fG2 = this.j ? fqwVar.g() - fG : fqwVar.g();
        this.m = f >= 1.0f;
        j(yr9Var, this.f, fG2);
        j(yr9Var, b2pVar, fG);
        if (this.m) {
            this.f = null;
        } else {
            hqw hqwVar = this.k;
            hqwVar.h(hqwVar.g() + 1);
        }
    }

    public final void j(yr9 yr9Var, b2p b2pVar, float f) {
        if (b2pVar == null || f <= 0.0f) {
            return;
        }
        long jE = yr9Var.e();
        long jG = b2pVar.g();
        long jC0 = (jG == 9205357640488583168L || bhw.f(jG) || jE == 9205357640488583168L || bhw.f(jE)) ? jE : yg8.c0(jG, this.h.a(jG, jE));
        uhl uhlVar = this.o;
        if (jE == 9205357640488583168L || bhw.f(jE)) {
            b2pVar.e(yr9Var, jC0, f, (wz4) ((nqw) uhlVar).getValue());
            return;
        }
        float fE = (bhw.e(jE) - bhw.e(jC0)) / 2.0f;
        float fC = (bhw.c(jE) - bhw.c(jC0)) / 2.0f;
        ((s0f) yr9Var.B0().b).u(fE, fC, fE, fC);
        b2pVar.e(yr9Var, jC0, f, (wz4) ((nqw) uhlVar).getValue());
        s0f s0fVar = (s0f) yr9Var.B0().b;
        float f2 = -fE;
        float f3 = -fC;
        s0fVar.u(f2, f3, f2, f3);
    }
}
