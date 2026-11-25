package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z01 extends lwx implements y3e {
    public final /* synthetic */ byte h = 0;
    public /* synthetic */ float i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z01(hb1 hb1Var, float f, fqw fqwVar, Continuation continuation) {
        super(3, continuation);
        this.j = hb1Var;
        this.i = f;
        this.k = fqwVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        to6 to6Var = (to6) obj;
        switch (this.h) {
            case 0:
                float fFloatValue = ((Number) obj2).floatValue();
                z01 z01Var = new z01((d21) this.k, (Continuation) obj3);
                z01Var.j = to6Var;
                z01Var.i = fFloatValue;
                return z01Var.invokeSuspend(Unit.a);
            default:
                long j = ((z1o) obj2).a;
                return new z01((hb1) this.j, this.i, (fqw) this.k, (Continuation) obj3).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0((to6) this.j, null, null, new y01((d21) obj2, this.i, null, (byte) 0), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                float fFloatValue = ((Number) ((hb1) this.j).e()).floatValue() * this.i;
                float f = fbc.a;
                ((fqw) obj2).h(fFloatValue);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z01(d21 d21Var, Continuation continuation) {
        super(3, continuation);
        this.k = d21Var;
    }
}
