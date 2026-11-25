package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ldm extends lwx implements d4e {
    public /* synthetic */ boolean h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldm(a aVar, Continuation continuation) {
        super(6, continuation);
        this.m = aVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        nl7 nl7Var;
        b40 map;
        wq10 user;
        boolean z = this.h;
        boolean z2 = this.i;
        boolean z3 = this.j;
        boolean z4 = this.k;
        boolean z5 = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (z3 && z4 && !z5) {
            return null;
        }
        a aVar = this.m;
        ws10 ws10Var = aVar.s.a.k;
        bf20 bf20Var = aVar.U1;
        boolean zR = ws10Var.r((bf20Var == null || (map = bf20Var.getMap()) == null || (user = map.getUser()) == null) ? 0L : user.getRemoteId());
        me7 me7Var = z2 ? me7.COLLAPSED : me7.EXPANDED;
        boolean z6 = !z;
        if (z3 && zR) {
            nl7Var = nl7.EDIT;
        } else {
            nl7Var = z3 ? nl7.CUSTOMIZE : nl7.BUILD;
        }
        return new re7(me7Var, z6, nl7Var);
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
        ldm ldmVar = new ldm(this.m, (Continuation) obj6);
        ldmVar.h = zBooleanValue;
        ldmVar.i = zBooleanValue2;
        ldmVar.j = zBooleanValue3;
        ldmVar.k = zBooleanValue4;
        ldmVar.l = zBooleanValue5;
        return ldmVar.invokeSuspend(Unit.a);
    }
}
