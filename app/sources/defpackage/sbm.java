package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sbm extends lwx implements y3e {
    public /* synthetic */ v30 h;
    public /* synthetic */ b40.a i;

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        sbm sbmVar = new sbm(3, (Continuation) obj3);
        sbmVar.h = (v30) obj;
        sbmVar.i = (b40.a) obj2;
        return sbmVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        v30 v30Var = this.h;
        b40.a aVar = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new Pair(v30Var, aVar);
    }
}
