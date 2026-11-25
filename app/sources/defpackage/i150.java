package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i150 {
    public static void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static /* synthetic */ boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, x460 x460Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(x460Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(x460Var) != obj && atomicReferenceFieldUpdater.get(x460Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static void c(Object obj) {
        if (obj != null) {
            return;
        }
        ea20.q();
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        qfu.e();
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        ea20.q();
    }
}
