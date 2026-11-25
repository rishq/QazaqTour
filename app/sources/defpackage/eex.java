package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eex {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ vhi h;

    public eex(vhi vhiVar, int i) {
        this.h = vhiVar;
        this.a = i;
    }

    public final void a() {
        vhi vhiVar = this.h;
        n3y n3yVar = (n3y) vhiVar.h;
        m2b m2bVar = (m2b) vhiVar.c;
        if (!m2bVar.w()) {
            if (this.f) {
                n3yVar.g(2);
            }
            this.f = false;
            return;
        }
        avy avyVarL = m2bVar.l();
        Object objL = avyVarL.p() ? null : avyVarL.l(m2bVar.i());
        int iF = m2bVar.f();
        int iG = m2bVar.g();
        long j = m2bVar.j();
        if (objL != null && iF == -1) {
            j -= va20.c0(avyVarL.g(objL, (suy) vhiVar.g).e);
        }
        ((h3y) vhiVar.f).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.f;
        int i = this.a;
        if (z && Objects.equals(objL, this.b) && iF == this.c && iG == this.d && j == this.e) {
            if (jElapsedRealtime - this.g >= i) {
                ((g2b) vhiVar.e).b.S(new ExoPlaybackException(2, new StuckPlayerException(2, i), 1003));
                return;
            }
            return;
        }
        this.f = true;
        this.g = jElapsedRealtime;
        this.b = objL;
        this.c = iF;
        this.d = iG;
        this.e = j;
        n3yVar.g(2);
        n3yVar.a.sendEmptyMessageDelayed(2, i);
    }
}
