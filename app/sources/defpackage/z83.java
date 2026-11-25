package defpackage;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z83 {
    public static final bx9 a = new bx9(new au1((byte) 16), (byte) 1);
    public static Boolean b;

    public static final void a(vf1 vf1Var, ioy ioyVar, fqd fqdVar, List list, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Executor executor = (Executor) wceVar.n(a);
        if (executor == null || !c(vf1Var.c.length())) {
            wceVar.F0(-517090505);
            wceVar.w(false);
        } else {
            wceVar.F0(-518737659);
            try {
                executor.execute(new x83(ioyVar, (huh) wceVar.n(lm5.n), list, vf1Var, (j39) wceVar.n(lm5.h), fqdVar, (byte) 0));
            } catch (RejectedExecutionException unused) {
            }
            wceVar.w(false);
        }
    }

    public static final void b(String str, ioy ioyVar, fqd fqdVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Executor executor = (Executor) wceVar.n(a);
        if (executor == null || !c(str.length())) {
            wceVar.F0(1255914055);
            wceVar.w(false);
        } else {
            wceVar.F0(1254298614);
            try {
                executor.execute(new y83(ioyVar, (huh) wceVar.n(lm5.n), str, (j39) wceVar.n(lm5.h), fqdVar, (byte) 0));
            } catch (RejectedExecutionException unused) {
            }
            wceVar.w(false);
        }
    }

    public static final boolean c(int i) {
        if (i >= 8 && i < 1000) {
            Boolean boolValueOf = b;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                b = boolValueOf;
            }
            if (boolValueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
