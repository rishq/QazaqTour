package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nql extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uql j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nql(uql uqlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uqlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new nql(this.j, continuation, (byte) 0);
            default:
                return new nql(this.j, continuation, (byte) 1);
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
        return ((nql) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uql uqlVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    List listA = uqlVar.f.a();
                    ArrayList arrayList = new ArrayList(jz4.q(10, listA));
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new v30(((lam) it.next()).a));
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList);
                    ycd ycdVarV = j740.v(ut3.e0(uqlVar.m.a.a(ggc.NavigatorBlueDotDetection), uqlVar.n.a.a(ggc.BlueDotMarkTrailComplete), uqlVar.t, uqlVar.f.a.b(r7o.d, Boolean.FALSE), uqlVar.d.u(), new r6f(null, (byte) 1)));
                    kf kfVar = new kf(ued.c(j740.v(new ubk(ycdVarV, (byte) 5)), new jz(continuation, uqlVar, new nfd(ycdVarV, new ced(ued.c(new ced(j740.w(cn1.i(((jtj) uqlVar.a).a()), new t9l((byte) 27), j740.g), new q1d(uqlVar, null, (byte) 22), (byte) 2), new k1g((Continuation) null, uqlVar, (byte) 7)), new cb9(2, continuation, (byte) 15)), new fd(3, continuation, (byte) 29)), (byte) 9)), (byte) 9);
                    ybk ybkVar = new ybk(uqlVar, setQ0, (byte) 7);
                    this.i = true;
                    if (kfVar.collect(ybkVar, this) == vo6Var) {
                        return vo6Var;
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (uqlVar.b(this) == vo6Var2) {
                        return vo6Var2;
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
