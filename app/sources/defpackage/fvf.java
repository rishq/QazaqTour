package defpackage;

import android.os.SystemClock;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fvf {
    public int a;
    public boolean b;
    public long c;
    public final Object d;

    public fvf(svf svfVar, long j, int i) {
        this.d = svfVar;
        this.c = j;
        this.a = i;
        this.b = (svfVar instanceof pvf) && ((pvf) svfVar).n;
    }

    public void a() {
        vhi vhiVar = (vhi) this.d;
        n3y n3yVar = (n3y) vhiVar.h;
        m2b m2bVar = (m2b) vhiVar.c;
        int iR = m2bVar.r();
        if (!m2bVar.p() || m2bVar.q() == 1 || m2bVar.q() == 4 || iR == 0 || iR == 1) {
            if (this.b) {
                n3yVar.g(4);
            }
            this.b = false;
            return;
        }
        ((h3y) vhiVar.f).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.b && this.a == iR) {
            if (jElapsedRealtime - this.c >= 600000) {
                ((g2b) vhiVar.e).b.S(new ExoPlaybackException(2, new StuckPlayerException(4, 600000), 1003));
                return;
            }
            return;
        }
        this.b = true;
        this.c = jElapsedRealtime;
        this.a = iR;
        n3yVar.g(4);
        n3yVar.a.sendEmptyMessageDelayed(4, 600000L);
    }

    public fvf(vhi vhiVar) {
        this.d = vhiVar;
    }
}
