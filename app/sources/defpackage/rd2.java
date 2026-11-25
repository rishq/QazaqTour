package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rd2(Object obj, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 0;
        switch (this.b) {
            case 0:
                vd2 vd2Var = (vd2) this.d;
                long j = this.c;
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1010, new uk8(fz0VarN, j, b));
                break;
            case 1:
                ((se3) this.d).c.invoke(Long.valueOf(this.c));
                break;
            case 2:
                ((mv8) this.d).a(this.c, true);
                break;
            case 3:
                old oldVar = (old) this.d;
                long j2 = this.c;
                rxu rxuVar = oldVar.d;
                if (rxuVar.h == pxu.SETTLING) {
                    rxuVar.a(j2, mxu.USER_INTERRUPTED);
                } else {
                    rxuVar.b();
                }
                rxuVar.h = pxu.CANDIDATE;
                rxuVar.i = "";
                rxuVar.j = j2;
                rxuVar.k = rxuVar.b.d() - (SystemClock.uptimeMillis() - rxuVar.j);
                break;
            default:
                eri eriVar = (eri) this.d;
                long j3 = this.c;
                if (!eriVar.e) {
                    if (j3 > 0) {
                        long j4 = eriVar.g;
                        long j5 = j3 + j4;
                        if (j5 < j4) {
                            j5 = Long.MAX_VALUE;
                        }
                        eriVar.g = j5;
                        if (!eriVar.f) {
                            eriVar.f = true;
                            eriVar.d.e(eriVar.c, eriVar);
                        } else {
                            Object obj = eriVar.h;
                            if (obj != null) {
                                eriVar.a(obj);
                                eriVar.h = null;
                            }
                        }
                    } else {
                        eriVar.e = true;
                        if (eriVar.f) {
                            eriVar.d.j(eriVar);
                            eriVar.f = false;
                        }
                        eriVar.h = null;
                        eriVar.b.onError(new IllegalArgumentException("Non-positive request"));
                    }
                    break;
                }
                break;
        }
    }
}
