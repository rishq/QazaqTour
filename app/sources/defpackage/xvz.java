package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xvz extends lwx implements a4e {
    public w5u h;
    public boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ f3r k;
    public /* synthetic */ i4y l;
    public final /* synthetic */ yvz m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xvz(yvz yvzVar, Continuation continuation) {
        super(4, continuation);
        this.m = yvzVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        xvz xvzVar = new xvz(this.m, (Continuation) obj4);
        xvzVar.j = zBooleanValue;
        xvzVar.k = (f3r) obj2;
        xvzVar.l = (i4y) obj3;
        return xvzVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        w5u w5uVar;
        Object objA;
        boolean z = this.j;
        f3r f3rVar = this.k;
        i4y i4yVar = this.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.i;
        boolean z3 = true;
        if (!z2) {
            hzg.W(obj);
            if (!(f3rVar instanceof b3r) || !z) {
                return tvz.a;
            }
            w5uVar = yvz.f;
            y2r y2rVar = ((b3r) f3rVar).a;
            this.k = null;
            this.l = i4yVar;
            this.h = w5uVar;
            this.j = z;
            this.i = true;
            yvz yvzVar = this.m;
            objA = nw4.A(y2rVar, yvzVar.b, new lqw(yvzVar, (byte) 23), new ibc(yvz.g, yvz.h), this);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w5u w5uVar2 = this.h;
            hzg.W(obj);
            w5uVar = w5uVar2;
            objA = obj;
        }
        wvz wvzVar = (wvz) objA;
        w5uVar.getClass();
        cpy cpyVar = wvzVar.a;
        bpy bpyVar = new bpy(R.string.tdp_upsell_subtext_essentials);
        cpy cpyVar2 = wvzVar.b;
        cpy cpyVar3 = i4yVar != i4y.CONTROL ? wvzVar.c : null;
        if (i4yVar != i4y.TREATMENT_2 && i4yVar != i4y.TREATMENT_4) {
            z3 = false;
        }
        return new uvz(cpyVar, bpyVar, cpyVar2, yvz.i, cpyVar3, z3, (i4yVar == i4y.TREATMENT_3 || i4yVar == i4y.TREATMENT_4) ? wvzVar.d : null, wvzVar.e);
    }
}
