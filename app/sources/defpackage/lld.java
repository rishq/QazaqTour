package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lld implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ old c;

    public /* synthetic */ lld(old oldVar, byte b) {
        this.b = b;
        this.c = oldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        old oldVar = this.c;
        switch (b) {
            case 0:
                rxu rxuVar = oldVar.d;
                if (rxuVar.h == pxu.SETTLING) {
                    rxuVar.g.b(SystemClock.uptimeMillis());
                    break;
                }
                break;
            case 1:
                oldVar.d.b();
                break;
            case 2:
                boolean z = oldVar.m;
                if (z) {
                    if (z) {
                        oldVar.a(pld.SETTLED, oldVar.q);
                    }
                    oldVar.d();
                } else if (!oldVar.l) {
                    oldVar.d();
                } else {
                    oldVar.p = true;
                    oldVar.k.b(SystemClock.uptimeMillis());
                }
                break;
            case 3:
                oldVar.p = false;
                if (oldVar.l) {
                    pvv pvvVar = oldVar.k;
                    if (pvvVar.b) {
                        pvvVar.e();
                    }
                }
                break;
            default:
                boolean z2 = oldVar.m;
                if (!z2) {
                    if (oldVar.l) {
                        oldVar.a(pld.INTERRUPTED, TimeUnit.MILLISECONDS.toNanos(SystemClock.uptimeMillis()));
                    }
                } else if (z2) {
                    oldVar.a(pld.SETTLED, oldVar.q);
                }
                break;
        }
    }
}
