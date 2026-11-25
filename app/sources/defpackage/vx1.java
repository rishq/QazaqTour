package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vx1 extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ ky1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(ky1 ky1Var, Continuation continuation) {
        super(3, continuation);
        this.k = ky1Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        vx1 vx1Var = new vx1(this.k, (Continuation) obj3);
        vx1Var.i = zBooleanValue;
        vx1Var.j = zBooleanValue2;
        return vx1Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.i;
        boolean z2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z3 = this.h;
        if (!z3) {
            hzg.W(obj);
            if (!z || !z2) {
                return null;
            }
            kpe kpeVar = this.k.j;
            xee xeeVar = xee.b;
            this.i = z;
            this.j = z2;
            this.h = true;
            obj = kpeVar.a(xeeVar, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return new pph((i1r) obj);
    }
}
