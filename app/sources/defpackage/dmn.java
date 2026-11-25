package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dmn extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ emn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dmn(emn emnVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = emnVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        emn emnVar = this.j;
        switch (b) {
            case 0:
                dmn dmnVar = new dmn(emnVar, continuation, (byte) 0);
                dmnVar.i = obj;
                return dmnVar;
            case 1:
                dmn dmnVar2 = new dmn(emnVar, continuation, (byte) 1);
                dmnVar2.i = obj;
                return dmnVar2;
            case 2:
                dmn dmnVar3 = new dmn(emnVar, continuation, (byte) 2);
                dmnVar3.i = obj;
                return dmnVar3;
            default:
                dmn dmnVar4 = new dmn(emnVar, continuation, (byte) 3);
                dmnVar4.i = obj;
                return dmnVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((dmn) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((dmn) create((xln) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((dmn) create((u9w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((dmn) create((lxm) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        byte b = this.h;
        emn emnVar = this.j;
        switch (b) {
            case 0:
                e6x e6xVar = emnVar.C;
                Pair pair = (Pair) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lxm lxmVar = (lxm) pair.b;
                int iIntValue = ((Number) pair.c).intValue();
                if (iIntValue <= 0 || !Intrinsics.f(lxmVar, jxm.c)) {
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, fmn.a((fmn) value, null, false, null, null, false, false, false, false, null, 6143)));
                } else {
                    do {
                        value2 = e6xVar.getValue();
                    } while (!e6xVar.k(value2, fmn.a((fmn) value2, null, false, null, null, false, false, false, false, new Integer(iIntValue), 6143)));
                }
                break;
            case 1:
                xln xlnVar = (xln) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = emnVar.C;
                if (xlnVar != null) {
                    do {
                        value4 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value4, fmn.a((fmn) value4, null, true, xlnVar, null, false, false, false, false, null, 8143)));
                } else {
                    do {
                        value3 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value3, fmn.a((fmn) value3, null, false, null, null, false, false, false, false, null, 8175)));
                }
                break;
            case 2:
                u9w u9wVar = (u9w) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = emnVar.C;
                do {
                    value5 = e6xVar3.getValue();
                } while (!e6xVar3.k(value5, fmn.a((fmn) value5, null, false, null, u9wVar, false, false, false, false, null, 8127)));
                break;
            default:
                lxm lxmVar2 = (lxm) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = emnVar.C;
                do {
                    value6 = e6xVar4.getValue();
                } while (!e6xVar4.k(value6, fmn.a((fmn) value6, null, false, null, null, !Intrinsics.f(lxmVar2, jxm.c), false, false, false, null, 8063)));
                break;
        }
        return Unit.a;
    }
}
