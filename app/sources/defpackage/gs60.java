package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gs60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ AtomicReference c;
    public final /* synthetic */ uq60 d;

    public /* synthetic */ gs60(uq60 uq60Var, AtomicReference atomicReference, byte b) {
        this.b = b;
        this.c = atomicReference;
        this.d = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference = this.c;
                            ln60 ln60Var = (ln60) this.d.c;
                            wu30 wu30Var = ln60Var.h;
                            String strB2 = ln60Var.o().b2();
                            wu30Var.getClass();
                            atomicReference.set(Boolean.valueOf(wu30Var.e2(strB2, se40.M)));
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
            default:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference2 = this.c;
                            ln60 ln60Var2 = (ln60) this.d.c;
                            atomicReference2.set(Long.valueOf(ln60Var2.h.a2(ln60Var2.o().b2(), se40.O)));
                            this.c.notify();
                        } catch (Throwable th3) {
                            this.c.notify();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }
}
