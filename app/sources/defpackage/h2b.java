package defpackage;

import android.media.MediaFormat;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h2b implements mh20, u34, viq {
    public mh20 b;
    public u34 c;
    public mh20 d;
    public u34 e;

    @Override // defpackage.viq
    public final void a(int i, Object obj) {
        if (i == 7) {
            this.b = (mh20) obj;
            return;
        }
        if (i == 8) {
            this.c = (u34) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        axw axwVar = (axw) obj;
        if (axwVar == null) {
            this.d = null;
            this.e = null;
        } else {
            this.d = axwVar.getVideoFrameMetadataListener();
            this.e = axwVar.getCameraMotionListener();
        }
    }

    @Override // defpackage.u34
    public final void b(long j, float[] fArr) {
        u34 u34Var = this.e;
        if (u34Var != null) {
            u34Var.b(j, fArr);
        }
        u34 u34Var2 = this.c;
        if (u34Var2 != null) {
            u34Var2.b(j, fArr);
        }
    }

    @Override // defpackage.u34
    public final void c() {
        u34 u34Var = this.e;
        if (u34Var != null) {
            u34Var.c();
        }
        u34 u34Var2 = this.c;
        if (u34Var2 != null) {
            u34Var2.c();
        }
    }

    @Override // defpackage.mh20
    public final void d(long j, long j2, a aVar, MediaFormat mediaFormat) {
        mh20 mh20Var = this.d;
        if (mh20Var != null) {
            mh20Var.d(j, j2, aVar, mediaFormat);
        }
        mh20 mh20Var2 = this.b;
        if (mh20Var2 != null) {
            mh20Var2.d(j, j2, aVar, mediaFormat);
        }
    }
}
