package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tap extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ vap j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tap(vap vapVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = vapVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        vap vapVar = this.j;
        switch (b) {
            case 0:
                return new tap(vapVar, continuation, (byte) 0);
            case 1:
                return new tap(vapVar, continuation, (byte) 1);
            case 2:
                tap tapVar = new tap(vapVar, continuation, (byte) 2);
                tapVar.i = ((Boolean) obj).booleanValue();
                return tapVar;
            default:
                return new tap(vapVar, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((tap) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((tap) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((tap) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((tap) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object value;
        Object objB;
        Object value2;
        byte b = this.h;
        byte b2 = 12;
        vap vapVar = this.j;
        byte b3 = 1;
        byte b4 = 3;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    kpe kpeVar = vapVar.j;
                    ffe ffeVar = ffe.b;
                    this.i = true;
                    objA = kpeVar.a(ffeVar, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                i1r i1rVar = (i1r) objA;
                e6x e6xVar = vapVar.r;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, xap.a((xap) value, null, i1rVar, false, 95)));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    yif yifVar = vapVar.f;
                    ffe ffeVar2 = ffe.b;
                    this.i = true;
                    objB = ((zif) yifVar).b(ffeVar2, this);
                    if (objB == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                if (((Boolean) objB).booleanValue()) {
                    boolean zIsConnected = vapVar.g.isConnected();
                    tfj tfjVar = vapVar.i;
                    if (zIsConnected) {
                        tfj.i(tfjVar, "ParkDownloadEducationViewModel", "onDownloadClick: user is plus, starting download", null, 12);
                        ln1.f0(a930.G(vapVar), null, null, new tap(vapVar, continuation, b4), 3);
                    } else {
                        tfj.i(tfjVar, "ParkDownloadEducationViewModel", "onDownloadClick: Device is offline", null, 12);
                        e6x e6xVar2 = vapVar.r;
                        do {
                            value2 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value2, xap.a((xap) value2, qap.OFFLINE, null, false, 111)));
                    }
                } else {
                    tfj.i(vapVar.i, "ParkDownloadEducationViewModel", "onDownloadClick: user is not plus, showing upsell", null, 12);
                    oap oapVar = vapVar.e;
                    map mapVar = new map();
                    mr4 mr4VarG = a930.G(vapVar);
                    oapVar.getClass();
                    ln1.f0(mr4VarG, null, null, new xko(oapVar, continuation, mapVar, b2), 3);
                    ln1.f0(a930.G(vapVar), null, null, new sno(vapVar, continuation, b3), 3);
                }
                return Unit.a;
            case 2:
                boolean z3 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z3) {
                    tfj.i(vapVar.i, "ParkDownloadEducationViewModel", "showProUpsell: user upgraded to plus, starting download", null, 12);
                    ln1.f0(a930.G(vapVar), null, null, new tap(vapVar, continuation, b4), 3);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ybp ybpVar = vapVar.d;
                    php phpVar = new php(((Number) vapVar.m.getValue()).longValue(), (String) vapVar.n.getValue(), ((ntk) vapVar.o.getValue()).a(), ((Number) vapVar.p.getValue()).intValue());
                    this.i = true;
                    if (ybpVar.j(phpVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                oap oapVar2 = vapVar.e;
                mr4 mr4VarG2 = a930.G(vapVar);
                oapVar2.getClass();
                ln1.f0(mr4VarG2, null, null, new xko(oapVar2, continuation, lap.a, b2), 3);
                return Unit.a;
        }
    }
}
