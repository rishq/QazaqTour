package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xxs extends a implements ko6 {
    public final /* synthetic */ am5 b;
    public final /* synthetic */ yxs c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xxs(am5 am5Var, yxs yxsVar) {
        super(jo6.b);
        this.b = am5Var;
        this.c = yxsVar;
    }

    @Override // defpackage.ko6
    public final void handleException(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        am5 am5Var = this.b;
        yxs yxsVar = this.c;
        am5Var.k(yxsVar, th);
        CoroutineContext coroutineContext2 = yxsVar.c;
        jo6 jo6Var = jo6.b;
        ko6 ko6Var = (ko6) coroutineContext2.get(jo6Var);
        if (ko6Var != null) {
            ko6Var.handleException(coroutineContext, th);
            return;
        }
        ko6 ko6Var2 = (ko6) yxsVar.b.get(jo6Var);
        if (ko6Var2 == null) {
            throw th;
        }
        ko6Var2.handleException(coroutineContext, th);
    }
}
