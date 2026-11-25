package defpackage;

import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rir implements rgu {
    public final int a;
    public final boolean b;
    public final /* synthetic */ tir c;

    public rir(tir tirVar, int i, boolean z) {
        this.c = tirVar;
        this.a = i;
        this.b = z;
    }

    @Override // defpackage.rgu
    public final int a() {
        return this.b ? 4 : 0;
    }

    @Override // defpackage.rgu
    public final void b() {
        int i = this.a;
        tir tirVar = this.c;
        qgu qguVar = tirVar.v[i];
        pxm pxmVar = qguVar.h;
        if (pxmVar != null && pxmVar.w() == 1) {
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionT = qguVar.h.t();
            drmSession$DrmSessionExceptionT.getClass();
            throw drmSession$DrmSessionExceptionT;
        }
        mq50 mq50Var = tirVar.m;
        int iG = tirVar.e.g(tirVar.F);
        IOException iOException = (IOException) mq50Var.e;
        if (iOException != null) {
            throw iOException;
        }
        w1j w1jVar = (w1j) mq50Var.d;
        if (w1jVar != null) {
            if (iG == Integer.MIN_VALUE) {
                iG = w1jVar.b;
            }
            IOException iOException2 = w1jVar.f;
            if (iOException2 != null && w1jVar.g > iG) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.rgu
    public final int c(anc ancVar, ai8 ai8Var, int i) {
        tir tirVar = this.c;
        if (tirVar.G()) {
            return -3;
        }
        int i2 = this.a;
        tirVar.A(i2);
        int iW = tirVar.v[i2].w(ancVar, ai8Var, i, tirVar.S);
        if (iW == -3) {
            tirVar.B(i2);
        }
        return iW;
    }

    @Override // defpackage.rgu
    public final boolean d() {
        tir tirVar = this.c;
        return !tirVar.G() && tirVar.v[this.a].s(tirVar.S);
    }

    @Override // defpackage.rgu
    public final int e(long j) throws Throwable {
        tir tirVar = this.c;
        if (tirVar.G()) {
            return 0;
        }
        int i = this.a;
        tirVar.A(i);
        qgu qguVar = tirVar.v[i];
        int iQ = qguVar.q(j, tirVar.S);
        qguVar.B(iQ);
        if (iQ == 0) {
            tirVar.B(i);
        }
        return iQ;
    }
}
