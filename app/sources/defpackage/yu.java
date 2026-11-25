package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ bv j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu(bv bvVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bvVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        bv bvVar = this.j;
        switch (b) {
            case 0:
                yu yuVar = new yu(bvVar, continuation, (byte) 0);
                yuVar.i = obj;
                return yuVar;
            default:
                yu yuVar2 = new yu(bvVar, continuation, (byte) 1);
                yuVar2.i = obj;
                return yuVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yu) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yu) create((cv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        bv bvVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.c).booleanValue();
                e6x e6xVar = bvVar.i;
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue2 && !zBooleanValue);
                e6xVar.getClass();
                e6xVar.m(null, boolValueOf);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                bvVar.g.l((cv) obj2);
                break;
        }
        return Unit.a;
    }
}
