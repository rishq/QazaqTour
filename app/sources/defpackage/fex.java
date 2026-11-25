package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fex {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ vhi g;

    public fex(vhi vhiVar, int i) {
        this.g = vhiVar;
        this.a = i;
    }

    public final void a() {
        long jO;
        vhi vhiVar = this.g;
        suy suyVar = (suy) vhiVar.g;
        n3y n3yVar = (n3y) vhiVar.h;
        m2b m2bVar = (m2b) vhiVar.c;
        avy avyVarL = m2bVar.l();
        Object objL = avyVarL.p() ? null : avyVarL.l(m2bVar.i());
        int iF = m2bVar.f();
        int iG = m2bVar.g();
        long j = m2bVar.j();
        if (objL == null || iF != -1) {
            jO = iF != -1 ? m2bVar.o() : -9223372036854775807L;
        } else {
            avyVarL.g(objL, suyVar);
            j -= va20.c0(suyVar.e);
            jO = va20.c0(suyVar.d);
        }
        boolean zW = m2bVar.w();
        if (!zW || jO == -9223372036854775807L || j < jO) {
            n3yVar.g(3);
            if (zW && jO != -9223372036854775807L) {
                m2bVar.X();
                n3yVar.a.sendEmptyMessageDelayed(3, (int) Math.ceil((jO - j) / m2bVar.n0.o.a));
            }
            this.e = false;
            return;
        }
        ((h3y) vhiVar.f).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.e;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iF == this.c && iG == this.d) {
            if (jElapsedRealtime - this.f >= i) {
                ((g2b) vhiVar.e).b.S(new ExoPlaybackException(2, new StuckPlayerException(3, i), 1003));
                return;
            }
            return;
        }
        this.e = true;
        this.f = jElapsedRealtime;
        this.b = objL;
        this.c = iF;
        this.d = iG;
        n3yVar.g(3);
        n3yVar.a.sendEmptyMessageDelayed(3, i);
    }
}
