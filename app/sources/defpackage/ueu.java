package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ueu implements pe5, uin, ifw {
    public final /* synthetic */ CoroutineContext b;
    public final /* synthetic */ Function2 c;

    public /* synthetic */ ueu(CoroutineContext coroutineContext, Function2 function2) {
        this.b = coroutineContext;
        this.c = function2;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        CoroutineContext coroutineContextA = go6.a(h.b, this.b, true);
        jq8 jq8Var = pi9.b;
        if (coroutineContextA != jq8Var && coroutineContextA.get(e.m1) == null) {
            coroutineContextA = coroutineContextA.plus(jq8Var);
        }
        ffu ffuVar = new ffu(coroutineContextA, qewVar);
        jj9.set(qewVar, new e74(new seu(ffuVar), (byte) 0));
        yo6.DEFAULT.invoke(this.c, ffuVar, ffuVar);
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        CoroutineContext coroutineContextA = go6.a(h.b, this.b, true);
        jq8 jq8Var = pi9.b;
        if (coroutineContextA != jq8Var && coroutineContextA.get(e.m1) == null) {
            coroutineContextA = coroutineContextA.plus(jq8Var);
        }
        teu teuVar = new teu(coroutineContextA, ee5Var);
        jj9.set(ee5Var, new e74(new seu(teuVar), (byte) 0));
        yo6.DEFAULT.invoke(this.c, teuVar, teuVar);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        CoroutineContext coroutineContextA = go6.a(h.b, this.b, true);
        jq8 jq8Var = pi9.b;
        if (coroutineContextA != jq8Var && coroutineContextA.get(e.m1) == null) {
            coroutineContextA = coroutineContextA.plus(jq8Var);
        }
        cfu cfuVar = new cfu(coroutineContextA, ihnVar);
        jj9.set(ihnVar, new e74(new seu(cfuVar), (byte) 0));
        yo6.DEFAULT.invoke(this.c, cfuVar, cfuVar);
    }
}
