package defpackage;

import androidx.compose.foundation.MutationInterruptedException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kil {
    public final AtomicReference a = new AtomicReference(null);
    public final oil b = uq50.f();

    public static Object a(kil kilVar, Function1 function1, lwx lwxVar) {
        fil filVar = fil.Default;
        kilVar.getClass();
        return al6.a0(new gya(filVar, kilVar, function1, null, (byte) 1), lwxVar);
    }

    public final void b(hil hilVar) {
        while (true) {
            AtomicReference atomicReference = this.a;
            hil hilVar2 = (hil) atomicReference.get();
            if (hilVar2 != null && hilVar.a.compareTo(hilVar2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(hilVar2, hilVar)) {
                    if (hilVar2 != null) {
                        hilVar2.b.a(new MutationInterruptedException());
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == hilVar2);
        }
    }
}
