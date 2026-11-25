package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dex {
    public Object a;
    public int b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ vhi h;

    public dex(vhi vhiVar) {
        this.h = vhiVar;
    }

    public final void a() {
        long jD;
        long j;
        if (((m2b) this.h.c).q() != 2 || !((m2b) this.h.c).p() || ((m2b) this.h.c).r() != 0) {
            if (this.f) {
                ((n3y) this.h.h).g(1);
            }
            this.f = false;
            return;
        }
        avy avyVarL = ((m2b) this.h.c).l();
        Object objL = avyVarL.p() ? null : avyVarL.l(((m2b) this.h.c).i());
        int iF = ((m2b) this.h.c).f();
        int iG = ((m2b) this.h.c).g();
        m2b m2bVar = (m2b) this.h.c;
        m2bVar.X();
        if (m2bVar.x()) {
            ihq ihqVar = m2bVar.n0;
            jD = ihqVar.k.equals(ihqVar.b) ? va20.c0(m2bVar.n0.q) : m2bVar.o();
        } else {
            jD = m2bVar.d();
        }
        long jMax = Math.max(0L, jD - ((m2b) this.h.c).j());
        m2b m2bVar2 = (m2b) this.h.c;
        m2bVar2.X();
        long jMax2 = Math.max(0L, va20.c0(m2bVar2.n0.r) - jMax);
        if (objL != null && iF == -1) {
            jD -= va20.c0(avyVarL.g(objL, (suy) this.h.g).e);
        }
        ((h3y) this.h.f).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f && Objects.equals(objL, this.a) && iF == this.b && iG == this.c) {
            j = 600000;
            if (jD == this.d && jMax2 == this.e) {
                if (jElapsedRealtime - this.g >= 600000) {
                    ((g2b) this.h.e).b.S(new ExoPlaybackException(2, new StuckPlayerException(1, 600000), 1003));
                    return;
                }
                return;
            }
        } else {
            j = 600000;
        }
        this.f = true;
        this.g = jElapsedRealtime;
        this.a = objL;
        this.b = iF;
        this.c = iG;
        this.d = jD;
        this.e = jMax2;
        ((n3y) this.h.h).g(1);
        ((n3y) this.h.h).a.sendEmptyMessageDelayed(1, j);
    }
}
