package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.hls.SampleQueueMappingException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fwf implements rgu {
    public final int a;
    public final jwf b;
    public int c = -1;

    public fwf(jwf jwfVar, int i) {
        this.b = jwfVar;
        this.a = i;
    }

    @Override // defpackage.rgu
    public final void b() throws IOException {
        int i = this.c;
        jwf jwfVar = this.b;
        if (i == -2) {
            jwfVar.v();
            throw new SampleQueueMappingException(d6e.B("Unable to bind a sample queue to TrackGroup with MIME type ", jwfVar.J.a(this.a).d[0].p, "."));
        }
        if (i == -1) {
            jwfVar.G();
            return;
        }
        if (i != -3) {
            jwfVar.G();
            iwf iwfVar = jwfVar.w[i];
            pxm pxmVar = iwfVar.h;
            if (pxmVar == null || pxmVar.w() != 1) {
                return;
            }
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionT = iwfVar.h.t();
            drmSession$DrmSessionExceptionT.getClass();
            throw drmSession$DrmSessionExceptionT;
        }
    }

    @Override // defpackage.rgu
    public final int c(anc ancVar, ai8 ai8Var, int i) {
        a aVar;
        if (this.c == -3) {
            ai8Var.b(4);
            return -4;
        }
        if (g()) {
            int i2 = this.c;
            jwf jwfVar = this.b;
            ArrayList arrayList = jwfVar.o;
            if (!jwfVar.D()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((jvf) arrayList.get(i4)).k;
                        int length = jwfVar.w.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (jwfVar.O[i6] && jwfVar.w[i6].v() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    String str = va20.a;
                    if (i4 > arrayList.size() || i4 < 0) {
                        qfu.e();
                        return 0;
                    }
                    if (i4 != 0) {
                        arrayList.subList(0, i4).clear();
                    }
                    jvf jvfVar = (jvf) arrayList.get(0);
                    a aVar2 = jvfVar.d;
                    if (!aVar2.equals(jwfVar.H)) {
                        kt9 kt9Var = jwfVar.l;
                        kt9Var.a(new qoi(kt9Var, new jqk(1, jwfVar.c, aVar2, jvfVar.e, jvfVar.f, va20.c0(jvfVar.g), -9223372036854775807L), (byte) 11));
                    }
                    jwfVar.H = aVar2;
                }
                if (arrayList.isEmpty() || ((jvf) arrayList.get(0)).f()) {
                    int iW = jwfVar.w[i2].w(ancVar, ai8Var, i, jwfVar.U);
                    if (iW == -5) {
                        a aVarD = (a) ancVar.d;
                        aVarD.getClass();
                        if (i2 == jwfVar.C) {
                            int iE = j62.E(jwfVar.w[i2].v());
                            while (i3 < arrayList.size() && ((jvf) arrayList.get(i3)).k != iE) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                aVar = ((jvf) arrayList.get(i3)).d;
                            } else {
                                aVar = jwfVar.G;
                                aVar.getClass();
                            }
                            aVarD = aVarD.d(aVar);
                        }
                        ancVar.d = aVarD;
                    }
                    return iW;
                }
            }
        }
        return -3;
    }

    @Override // defpackage.rgu
    public final boolean d() {
        if (this.c == -3) {
            return true;
        }
        if (!g()) {
            return false;
        }
        int i = this.c;
        jwf jwfVar = this.b;
        return !jwfVar.D() && jwfVar.w[i].s(jwfVar.U);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // defpackage.rgu
    public final int e(long j) throws Throwable {
        Object next;
        Object objF;
        if (!g()) {
            return 0;
        }
        int i = this.c;
        jwf jwfVar = this.b;
        if (jwfVar.D()) {
            return 0;
        }
        iwf iwfVar = jwfVar.w[i];
        int iQ = iwfVar.q(j, jwfVar.U);
        ArrayList arrayList = jwfVar.o;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                objF = next;
            } else {
                objF = null;
            }
        } else if (arrayList.isEmpty()) {
            objF = null;
        } else {
            objF = u.f(1, arrayList);
        }
        jvf jvfVar = (jvf) objF;
        if (jvfVar != null && !jvfVar.f()) {
            iQ = Math.min(iQ, jvfVar.e(i) - iwfVar.o());
        }
        iwfVar.B(iQ);
        return iQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void f() {
        ln1.w(this.c == -1);
        jwf jwfVar = this.b;
        jwfVar.v();
        jwfVar.L.getClass();
        int[] iArr = jwfVar.L;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 != -1) {
            boolean[] zArr = jwfVar.O;
            if (zArr[i2]) {
                i2 = -2;
            } else {
                zArr[i2] = true;
            }
        } else if (jwfVar.K.contains(jwfVar.J.a(i))) {
            i2 = -3;
        } else {
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean g() {
        int i = this.c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }
}
