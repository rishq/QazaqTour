package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bax implements Runnable {
    public final wbr b;
    public final o4x c;
    public final boolean d;
    public final int e;

    public bax(wbr wbrVar, o4x o4xVar, boolean z, int i) {
        wbrVar.getClass();
        o4xVar.getClass();
        this.b = wbrVar;
        this.c = o4xVar;
        this.d = z;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        la30 la30VarB;
        boolean z = this.d;
        wbr wbrVar = this.b;
        o4x o4xVar = this.c;
        if (z) {
            int i = this.e;
            wbrVar.getClass();
            String str = o4xVar.a.a;
            synchronized (wbrVar.k) {
                la30VarB = wbrVar.b(str);
            }
            zD = wbr.d(str, la30VarB, i);
        } else {
            int i2 = this.e;
            wbrVar.getClass();
            String str2 = o4xVar.a.a;
            synchronized (wbrVar.k) {
                try {
                    if (wbrVar.f.get(str2) != null) {
                        tgj.d().a(wbr.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) wbrVar.h.get(str2);
                        if (set != null && set.contains(o4xVar)) {
                            zD = wbr.d(str2, wbrVar.b(str2), i2);
                        }
                    }
                    zD = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        tgj.d().a(tgj.f("StopWorkRunnable"), "StopWorkRunnable for " + this.c.a.a + "; Processor.stopWork = " + zD);
    }
}
