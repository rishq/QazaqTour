package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zmz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ snz j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zmz(snz snzVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = snzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        snz snzVar = this.j;
        switch (b) {
            case 0:
                zmz zmzVar = new zmz(snzVar, continuation, (byte) 0);
                zmzVar.i = obj;
                return zmzVar;
            case 1:
                zmz zmzVar2 = new zmz(snzVar, continuation, (byte) 1);
                zmzVar2.i = obj;
                return zmzVar2;
            default:
                zmz zmzVar3 = new zmz(snzVar, continuation, (byte) 2);
                zmzVar3.i = obj;
                return zmzVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((zmz) create((enz) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((zmz) create((vnz) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((zmz) create((zey) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        snz snzVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                enz enzVar = (enz) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                snzVar.p.l(snz.B6(enzVar.b.b, enzVar.c, enzVar.d));
                e6x e6xVar = snzVar.r;
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.f(enzVar.e, jxm.c) || !enzVar.h);
                e6xVar.getClass();
                e6xVar.m(null, boolValueOf);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                snzVar.l.l((vnz) obj2);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                snzVar.n.l((zey) obj2);
                break;
        }
        return Unit.a;
    }
}
