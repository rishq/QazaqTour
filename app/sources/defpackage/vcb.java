package defpackage;

import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vcb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ExploreFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vcb(byte b, ExploreFragment exploreFragment, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = exploreFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ExploreFragment exploreFragment = this.j;
        switch (b) {
            case 0:
                return new vcb((byte) 0, exploreFragment, continuation);
            default:
                return new vcb((byte) 1, exploreFragment, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((vcb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((vcb) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        r3c r3cVarU4;
        byte b = this.h;
        ExploreFragment exploreFragment = this.j;
        switch (b) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    yko ykoVar = (yko) exploreFragment.U().o;
                    uad uadVarX = exploreFragment.X();
                    this.i = true;
                    hgc hgcVar = ykoVar.b.b;
                    Object objR = uq50.r(j740.v(new nfd(hgcVar.a(ggc.LayerMenuRedesign), hgcVar.a(ggc.MultiSelectOverlays), new x00(3, null, (byte) 12))), new q93(ykoVar, uadVarX, null), this);
                    if (objR != obj2) {
                        objR = Unit.a;
                    }
                    if (objR == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    dgh[] dghVarArr = ExploreFragment.O;
                    q3c q3cVarW = exploreFragment.W();
                    this.i = true;
                    q3cVarW.k3(mpb.a);
                    b6x b6xVar = q3cVarW.d;
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        ((r3c) b6xVar.U4()).getClass();
                        ug5 ug5Var = q3cVarW.l;
                        r3cVarU4 = q3cVarW.U4();
                        ug5Var.getClass();
                    } while (!e6xVar.k(value, ug5.u(r3cVarU4)));
                    e6x e6xVar2 = q3cVarW.n2;
                    Boolean bool = Boolean.FALSE;
                    e6xVar2.getClass();
                    e6xVar2.m(null, bool);
                    Unit unit = Unit.a;
                    vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                    if (unit == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
