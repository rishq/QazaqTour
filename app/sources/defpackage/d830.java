package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d830 extends lwx implements Function1 {
    public final /* synthetic */ g830 h;
    public final /* synthetic */ pee i;
    public final /* synthetic */ c2r j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d830(g830 g830Var, pee peeVar, c2r c2rVar, long j, Continuation continuation) {
        super(1, continuation);
        this.h = g830Var;
        this.i = peeVar;
        this.j = c2rVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new d830(this.h, this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((d830) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new cgu(new so8((byte) 10, this.k, (Object) this.h, (Object) this.i, (Object) this.j, (Continuation) null));
    }
}
