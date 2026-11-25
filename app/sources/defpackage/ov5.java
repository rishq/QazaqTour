package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ov5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ hvb j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov5(hvb hvbVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = hvbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        hvb hvbVar = this.j;
        switch (b) {
            case 0:
                ov5 ov5Var = new ov5(hvbVar, continuation, (byte) 0);
                ov5Var.i = obj;
                return ov5Var;
            case 1:
                ov5 ov5Var2 = new ov5(hvbVar, continuation, (byte) 1);
                ov5Var2.i = obj;
                return ov5Var2;
            default:
                ov5 ov5Var3 = new ov5(hvbVar, continuation, (byte) 2);
                ov5Var3.i = obj;
                return ov5Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ov5) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ov5) create((ai0) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ov5) create((i7w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ai0 ai0Var;
        byte b = this.h;
        byte b2 = 1;
        hvb hvbVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair.c).booleanValue();
                if (zBooleanValue != zBooleanValue2) {
                    e6x e6xVar = hvbVar.p;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, i7w.a((i7w) value, null, false, zBooleanValue2, 3)));
                    if (zBooleanValue2) {
                        hvbVar.m = ((s5w) hvbVar.n.b.getValue()).f;
                    } else {
                        hvbVar.c.I4(new stb(hvbVar, b2));
                        hvbVar.m = null;
                    }
                }
                break;
            case 1:
                ai0 ai0Var2 = (ai0) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z = hvbVar.k;
                if (!z && ai0Var2 == ai0.List) {
                    hvbVar.k = true;
                } else if (z && (ai0Var = hvbVar.l) != ai0Var2) {
                    hvbVar.f.d(ai0Var2, ai0Var, u3c.Swipe);
                }
                hvbVar.l = ai0Var2;
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hvbVar.c.I4(new b6a((Object) hvbVar, obj2, (byte) 16));
                break;
        }
        return Unit.a;
    }
}
