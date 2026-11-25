package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qkj extends lwx implements Function1 {
    public final /* synthetic */ rkj h;
    public final /* synthetic */ elj i;
    public final /* synthetic */ float j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkj(rkj rkjVar, elj eljVar, float f, boolean z, Continuation continuation) {
        super(1, continuation);
        this.h = rkjVar;
        this.i = eljVar;
        this.j = f;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new qkj(this.h, this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((qkj) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        rkj rkjVar = this.h;
        ((nqw) rkjVar.j).setValue(this.i);
        rkjVar.k(this.j);
        rkjVar.i(1);
        rkjVar.j(false);
        if (this.k) {
            ((nqw) rkjVar.m).setValue(Long.MIN_VALUE);
        }
        return Unit.a;
    }
}
