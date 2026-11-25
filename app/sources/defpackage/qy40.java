package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qy40 implements s540 {
    public final gt40 b;
    public final Executor c;
    public final AtomicReference d = new AtomicReference();

    public qy40(gt40 gt40Var, Executor executor) {
        this.b = gt40Var;
        this.c = executor;
    }

    @Override // defpackage.s540
    public final synchronized void H(r540 r540Var) {
        if (this.b != null) {
            if (((Boolean) qb40.d.c.a(xa40.ic)).booleanValue()) {
                if (r540Var.j) {
                    AtomicReference atomicReference = this.d;
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        Executor executor = this.c;
                        gt40 gt40Var = this.b;
                        Objects.requireNonNull(gt40Var);
                        executor.execute(new ot40(gt40Var, (byte) 1));
                        return;
                    }
                }
                if (!r540Var.j) {
                    AtomicReference atomicReference2 = this.d;
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference2.getAndSet(bool2))) {
                        Executor executor2 = this.c;
                        gt40 gt40Var2 = this.b;
                        Objects.requireNonNull(gt40Var2);
                        executor2.execute(new ot40(gt40Var2, (byte) 2));
                    }
                }
            }
        }
    }
}
