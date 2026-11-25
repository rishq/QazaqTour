package defpackage;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jj9 implements cj9 {
    public static final jj9 DISPOSED;
    public static final /* synthetic */ jj9[] b;

    static {
        jj9 jj9Var = new jj9("DISPOSED", 0);
        DISPOSED = jj9Var;
        b = new jj9[]{jj9Var};
    }

    public static boolean dispose(AtomicReference<cj9> atomicReference) {
        cj9 andSet;
        cj9 cj9Var = atomicReference.get();
        jj9 jj9Var = DISPOSED;
        if (cj9Var == jj9Var || (andSet = atomicReference.getAndSet(jj9Var)) == jj9Var) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(cj9 cj9Var) {
        return cj9Var == DISPOSED;
    }

    public static boolean replace(AtomicReference<cj9> atomicReference, cj9 cj9Var) {
        while (true) {
            cj9 cj9Var2 = atomicReference.get();
            if (cj9Var2 != DISPOSED) {
                while (!atomicReference.compareAndSet(cj9Var2, cj9Var)) {
                    if (atomicReference.get() != cj9Var2) {
                    }
                }
                return true;
            }
            if (cj9Var == null) {
                return false;
            }
            cj9Var.dispose();
            return false;
        }
    }

    public static void reportDisposableSet() {
        eo1.E(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<cj9> atomicReference, cj9 cj9Var) {
        while (true) {
            cj9 cj9Var2 = atomicReference.get();
            if (cj9Var2 == DISPOSED) {
                if (cj9Var == null) {
                    return false;
                }
                cj9Var.dispose();
                return false;
            }
            do {
                if (atomicReference.compareAndSet(cj9Var2, cj9Var)) {
                    if (cj9Var2 == null) {
                        return true;
                    }
                    cj9Var2.dispose();
                    return true;
                }
            } while (atomicReference.get() == cj9Var2);
        }
    }

    public static boolean setOnce(AtomicReference<cj9> atomicReference, cj9 cj9Var) {
        cn1.d0(cj9Var, "d is null");
        while (!atomicReference.compareAndSet(null, cj9Var)) {
            if (atomicReference.get() != null) {
                cj9Var.dispose();
                if (atomicReference.get() == DISPOSED) {
                    return false;
                }
                reportDisposableSet();
                return false;
            }
        }
        return true;
    }

    public static boolean trySet(AtomicReference<cj9> atomicReference, cj9 cj9Var) {
        while (!atomicReference.compareAndSet(null, cj9Var)) {
            if (atomicReference.get() != null) {
                if (atomicReference.get() != DISPOSED) {
                    return false;
                }
                cj9Var.dispose();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(cj9 cj9Var, cj9 cj9Var2) {
        if (cj9Var2 == null) {
            eo1.E(new NullPointerException("next is null"));
            return false;
        }
        if (cj9Var == null) {
            return true;
        }
        cj9Var2.dispose();
        reportDisposableSet();
        return false;
    }

    public static jj9 valueOf(String str) {
        return (jj9) Enum.valueOf(jj9.class, str);
    }

    public static jj9[] values() {
        return (jj9[]) b.clone();
    }

    @Override // defpackage.cj9
    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.cj9
    public void dispose() {
    }
}
