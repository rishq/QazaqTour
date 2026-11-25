package defpackage;

import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ikd extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ikd(b bVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = bVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b bVar = this.k;
        switch (b) {
            case 0:
                ikd ikdVar = new ikd(bVar, continuation, (byte) 0);
                ikdVar.j = obj;
                return ikdVar;
            default:
                ikd ikdVar2 = new ikd(bVar, continuation, (byte) 1);
                ikdVar2.j = obj;
                return ikdVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ikd) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b bVar = this.k;
        switch (b) {
            case 0:
                to6 to6Var = (to6) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.j = to6Var;
                    this.i = true;
                    if (cn1.I(1100L, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                to6Var.getClass();
                ijc ijcVar = bVar.k;
                ijcVar.getClass();
                ijc.f(ijcVar, to6Var, tkd.a);
                return Unit.a;
            default:
                to6 to6Var2 = (to6) this.j;
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    to6Var2.getClass();
                    ijc ijcVar2 = bVar.k;
                    ijcVar2.getClass();
                    ijc.f(ijcVar2, to6Var2, ukd.a);
                    bVar.K6(to6Var2, false);
                    bVar.N6(false);
                    this.j = null;
                    this.i = true;
                    g830 g830Var = bVar.o;
                    wfe wfeVar = wfe.b;
                    a6b a6bVar = new a6b(1, null, (byte) 3);
                    gb1 gb1Var = new gb1(bVar, null, (byte) 4);
                    hkd hkdVar = new hkd(bVar, (Continuation) null, (byte) 0);
                    g830Var.getClass();
                    Object objH = g830.h(g830Var, wfeVar, a6bVar, gb1Var, hkdVar, this);
                    if (objH != obj2) {
                        objH = Unit.a;
                    }
                    if (objH == obj2) {
                        return obj2;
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
