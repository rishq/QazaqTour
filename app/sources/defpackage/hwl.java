package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hwl extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hwl(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = 5;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                hwl hwlVar = new hwl(i, (Continuation) obj5, (byte) 0);
                hwlVar.i = zBooleanValue;
                hwlVar.k = (cwl) obj2;
                hwlVar.l = (gwl) obj3;
                hwlVar.j = zBooleanValue2;
                return hwlVar.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                hwl hwlVar2 = new hwl(i, (Continuation) obj5, (byte) 1);
                hwlVar2.i = zBooleanValue3;
                hwlVar2.j = zBooleanValue4;
                hwlVar2.k = (f3r) obj3;
                hwlVar2.l = (saw) obj4;
                return hwlVar2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj4).booleanValue();
                hwl hwlVar3 = new hwl(i, (Continuation) obj5, (byte) 2);
                hwlVar3.k = (kxk) obj;
                hwlVar3.l = (pe1) obj2;
                hwlVar3.i = zBooleanValue5;
                hwlVar3.j = zBooleanValue6;
                return hwlVar3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                boolean z = this.i;
                cwl cwlVar = (cwl) this.k;
                gwl gwlVar = (gwl) this.l;
                boolean z2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ptv ptvVar = new ptv();
                ptvVar.add(new yvl(gwlVar.e));
                ptvVar.add(new zvl(gwlVar.d));
                vvl vvlVar = new vvl(gwlVar.f);
                if (z2) {
                    ptvVar.add(vvlVar);
                }
                wvl wvlVar = new wvl(gwlVar.a, gwlVar.b < 10);
                if (cwlVar.b) {
                    ptvVar.add(wvlVar);
                }
                xvl xvlVar = new xvl(gwlVar.c);
                if (cwlVar.a) {
                    ptvVar.add(xvlVar);
                }
                Unit unit = Unit.a;
                return new lwl(z, isg.d0(luv.a(ptvVar)));
            case 1:
                boolean z3 = this.i;
                boolean z4 = this.j;
                f3r f3rVar = (f3r) this.k;
                saw sawVar = (saw) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new s2m(z3 || z4, f3rVar, sawVar.a());
            default:
                kxk kxkVar = (kxk) this.k;
                pe1 pe1Var = (pe1) this.l;
                boolean z5 = this.i;
                boolean z6 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new m0w(z5 || (pe1Var instanceof me1) || (kxkVar instanceof hxk), z6 || (kxkVar instanceof ixk));
        }
    }
}
