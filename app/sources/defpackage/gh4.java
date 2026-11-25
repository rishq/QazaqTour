package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gh4 implements r5e {
    public final CoroutineContext b;
    public final int c;
    public final im3 d;

    public gh4(CoroutineContext coroutineContext, int i, im3 im3Var) {
        this.b = coroutineContext;
        this.c = i;
        this.d = im3Var;
    }

    @Override // defpackage.ycd
    public Object collect(add addVar, Continuation continuation) {
        Object objA0 = al6.a0(new ed1(addVar, this, null, (byte) 2), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.r5e
    public final ycd e(CoroutineContext coroutineContext, int i, im3 im3Var) {
        CoroutineContext coroutineContext2 = this.b;
        CoroutineContext coroutineContextPlus = coroutineContext.plus(coroutineContext2);
        im3 im3Var2 = im3.SUSPEND;
        im3 im3Var3 = this.d;
        int i2 = this.c;
        if (im3Var == im3Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            im3Var = im3Var3;
        }
        return (Intrinsics.f(coroutineContextPlus, coroutineContext2) && i == i2 && im3Var == im3Var3) ? this : h(coroutineContextPlus, i, im3Var);
    }

    public String f() {
        return null;
    }

    public abstract Object g(acr acrVar, Continuation continuation);

    public abstract gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var);

    public ycd i() {
        return null;
    }

    public d3s j(to6 to6Var) {
        int i = this.c;
        if (i == -3) {
            i = -2;
        }
        yo6 yo6Var = yo6.ATOMIC;
        oa0 oa0Var = new oa0(this, null, (byte) 10);
        zbr zbrVar = new zbr(go6.b(to6Var, this.b), ut3.I(i, this.d, null, 4), true, true);
        yo6Var.invoke(oa0Var, zbrVar, zbrVar);
        return zbrVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strF = f();
        if (strF != null) {
            arrayList.add(strF);
        }
        h hVar = h.b;
        CoroutineContext coroutineContext = this.b;
        if (coroutineContext != hVar) {
            arrayList.add("context=" + coroutineContext);
        }
        int i = this.c;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        im3 im3Var = im3.SUSPEND;
        im3 im3Var2 = this.d;
        if (im3Var2 != im3Var) {
            arrayList.add("onBufferOverflow=" + im3Var2);
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return u.o(sb, CollectionsKt.b0(arrayList, ", ", null, null, null, 62), ']');
    }
}
