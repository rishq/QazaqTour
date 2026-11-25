package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a900 extends lwx implements d4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a900(Continuation continuation, byte b) {
        super(6, continuation);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Integer num = (Integer) this.k;
                obe obeVar = (obe) this.l;
                b800 b800Var = (b800) this.m;
                boolean z = this.i;
                boolean z2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new pce(obeVar, b800Var.a, num != null ? num.intValue() : b800Var.b, b800Var.b, !z, z2);
            default:
                boolean z3 = this.i;
                ipe ipeVar = (ipe) this.k;
                boolean z4 = this.j;
                List list = (List) this.l;
                bpn bpnVar = (bpn) this.m;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i1r i1rVar = null;
                if (!z3) {
                    return null;
                }
                if (ipeVar instanceof hpe) {
                    i1rVar = ((hpe) ipeVar).a;
                } else if (!ipeVar.equals(gpe.a)) {
                    k530.a();
                    return null;
                }
                return new fgj(i1rVar, list, bpnVar, z4);
        }
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                a900 a900Var = new a900((Continuation) obj6, (byte) 0);
                a900Var.k = (Integer) obj;
                a900Var.l = (obe) obj2;
                a900Var.m = (b800) obj3;
                a900Var.i = zBooleanValue;
                a900Var.j = zBooleanValue2;
                return a900Var.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                a900 a900Var2 = new a900((Continuation) obj6, (byte) 1);
                a900Var2.i = zBooleanValue3;
                a900Var2.k = (ipe) obj2;
                a900Var2.j = zBooleanValue4;
                a900Var2.l = (List) obj4;
                a900Var2.m = (bpn) obj5;
                return a900Var2.invokeSuspend(Unit.a);
        }
    }
}
