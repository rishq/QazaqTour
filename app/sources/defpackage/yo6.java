package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yo6 {
    public static final yo6 ATOMIC;
    public static final yo6 DEFAULT;
    public static final yo6 LAZY;
    public static final yo6 UNDISPATCHED;
    public static final /* synthetic */ yo6[] b;
    public static final /* synthetic */ yra c;

    static {
        yo6 yo6Var = new yo6("DEFAULT", 0);
        DEFAULT = yo6Var;
        yo6 yo6Var2 = new yo6("LAZY", 1);
        LAZY = yo6Var2;
        yo6 yo6Var3 = new yo6("ATOMIC", 2);
        ATOMIC = yo6Var3;
        yo6 yo6Var4 = new yo6("UNDISPATCHED", 3);
        UNDISPATCHED = yo6Var4;
        yo6[] yo6VarArr = {yo6Var, yo6Var2, yo6Var3, yo6Var4};
        b = yo6VarArr;
        c = new yra(yo6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yo6 valueOf(String str) {
        return (yo6) Enum.valueOf(yo6.class, str);
    }

    public static yo6[] values() {
        return (yo6[]) b.clone();
    }

    public final <R, T> void invoke(Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r, Continuation<? super T> continuation) {
        Object objInvoke;
        int i = xo6.a[ordinal()];
        if (i == 1) {
            p45.c0(function2, r, continuation);
            return;
        }
        if (i == 2) {
            function2.getClass();
            continuation.getClass();
            Continuation continuationB = ozg.b(ozg.a(function2, r, continuation));
            Unit unit = Unit.a;
            ect ectVar = gct.c;
            continuationB.resumeWith(unit);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                return;
            }
            k530.a();
            return;
        }
        continuation.getClass();
        try {
            CoroutineContext context = continuation.getContext();
            Object objC = dry.c(context, null);
            try {
                if (function2 instanceof x23) {
                    p310.e(2, function2);
                    objInvoke = function2.invoke(r, continuation);
                } else {
                    objInvoke = ozg.c(function2, r, continuation);
                }
                dry.a(context, objC);
                if (objInvoke != vo6.COROUTINE_SUSPENDED) {
                    ect ectVar2 = gct.c;
                    continuation.resumeWith(objInvoke);
                }
            } catch (Throwable th) {
                dry.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            ect ectVar3 = gct.c;
            continuation.resumeWith(new fct(th));
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    public static /* synthetic */ void isLazy$annotations() {
    }
}
