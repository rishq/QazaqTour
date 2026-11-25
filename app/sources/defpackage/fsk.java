package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fsk extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ ry7 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ double k;
    public final /* synthetic */ double l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ pg2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fsk(double d, double d2, pg2 pg2Var, ry7 ry7Var, String str, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.i = ry7Var;
        this.j = str;
        this.k = d;
        this.l = d2;
        this.m = z;
        this.n = z2;
        this.o = pg2Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        boolean z = this.n;
        fsk fskVar = new fsk(this.k, this.l, this.o, this.i, this.j, continuation, this.m, z);
        fskVar.h = obj;
        return fskVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fsk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        to6 to6Var = (to6) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return ln1.f0(to6Var, null, null, new esk(this.k, this.l, this.o, this.i, this.j, null, this.m, this.n), 3);
    }
}
