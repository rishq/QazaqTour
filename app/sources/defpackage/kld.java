package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kld implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ old c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;

    public /* synthetic */ kld(old oldVar, String str, long j, byte b) {
        this.b = b;
        this.c = oldVar;
        this.d = str;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.e;
        String str = this.d;
        old oldVar = this.c;
        switch (b) {
            case 0:
                rxu rxuVar = oldVar.d;
                pxu pxuVar = rxuVar.h;
                pxu pxuVar2 = pxu.CONFIRMED;
                if (pxuVar == pxuVar2 || pxuVar == pxu.SETTLING) {
                    rxuVar.i = str;
                    if (pxuVar == pxuVar2) {
                        rxuVar.h = pxu.SETTLING;
                        rxuVar.n = j;
                        rxuVar.m = 0L;
                    }
                    rxuVar.g.b(j);
                }
                break;
            default:
                rxu rxuVar2 = oldVar.d;
                int i = qxu.a[rxuVar2.h.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                k530.a();
                            } else {
                                rxuVar2.a(rxuVar2.g.a, mxu.NAVIGATION_INTERRUPTED);
                                rxuVar2.c(j);
                            }
                        }
                        break;
                    } else {
                        long j2 = rxuVar2.j;
                        if (j <= rxuVar2.f + j2) {
                            rxuVar2.h = pxu.CONFIRMED;
                            rxuVar2.o = j;
                            long jF = ixr.f((j2 + rxuVar2.e) - SystemClock.uptimeMillis(), 0L, rxuVar2.e);
                            xp30 xp30Var = rxuVar2.a;
                            vke vkeVar = rxuVar2.l;
                            vkeVar.getClass();
                            xp30Var.y().removeCallbacks(vkeVar);
                            xp30Var.y().postDelayed(vkeVar, jF);
                        } else {
                            rxuVar2.c(j);
                        }
                    }
                } else {
                    rxuVar2.c(j);
                }
                rxuVar2.i = str;
                break;
        }
    }
}
