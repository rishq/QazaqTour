package defpackage;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xq60 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public /* synthetic */ AtomicReference c;
    public /* synthetic */ uq60 d;

    public xq60(uq60 uq60Var, AtomicReference atomicReference) {
        this.c = atomicReference;
        this.d = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                uq60 uq60Var = this.d;
                AtomicReference atomicReference = this.c;
                Bundle bundleD = uq60Var.K1().q.d();
                ou60 ou60VarQ = ((ln60) uq60Var.c).q();
                ou60VarQ.S1();
                ou60VarQ.Y1();
                ou60VarQ.c2(new hb4(ou60VarQ, atomicReference, ou60VarQ.n2(false), bundleD, (byte) 15));
                return;
            default:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference2 = this.c;
                            ln60 ln60Var = (ln60) this.d.c;
                            wu30 wu30Var = ln60Var.h;
                            String strB2 = ln60Var.o().b2();
                            wu30Var.getClass();
                            atomicReference2.set(wu30Var.c2(strB2, se40.N));
                            this.c.notify();
                        } catch (Throwable th) {
                            this.c.notify();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public /* synthetic */ xq60() {
    }
}
