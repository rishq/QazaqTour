package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j2n extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ k2n j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2n(k2n k2nVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = k2nVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        k2n k2nVar = this.j;
        switch (b) {
            case 0:
                j2n j2nVar = new j2n(k2nVar, continuation, (byte) 0);
                j2nVar.i = obj;
                return j2nVar;
            case 1:
                j2n j2nVar2 = new j2n(k2nVar, continuation, (byte) 1);
                j2nVar2.i = obj;
                return j2nVar2;
            case 2:
                j2n j2nVar3 = new j2n(k2nVar, continuation, (byte) 2);
                j2nVar3.i = obj;
                return j2nVar3;
            default:
                j2n j2nVar4 = new j2n(k2nVar, continuation, (byte) 3);
                j2nVar4.i = obj;
                return j2nVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((j2n) create((a3n) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((j2n) create((a3n) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((j2n) create((x2n) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((j2n) create((x2n) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        k2n k2nVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                a3n a3nVar = (a3n) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ir5 ir5Var = k2nVar.c;
                a3nVar.getClass();
                return ir5.s(a3nVar, new i1m(ir5Var, (byte) 27));
            case 1:
                a3n a3nVar2 = (a3n) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ir5 ir5Var2 = k2nVar.c;
                a3nVar2.getClass();
                return ir5.s(a3nVar2, new i1m(ir5Var2, (byte) 26));
            case 2:
                x2n x2nVar = (x2n) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                x2nVar.getClass();
                return new u2n(x2nVar.a, x2nVar.b);
            default:
                x2n x2nVar2 = (x2n) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                x2nVar2.getClass();
                return new u2n(x2nVar2.a, x2nVar2.b);
        }
    }
}
