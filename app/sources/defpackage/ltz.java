package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ltz extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ hb1 i;
    public final /* synthetic */ hb1 j;
    public final /* synthetic */ float k;
    public final /* synthetic */ hb1 l;
    public final /* synthetic */ hb1 m;
    public final /* synthetic */ float n;
    public final /* synthetic */ hb1 o;
    public final /* synthetic */ hb1 p;
    public final /* synthetic */ e1i q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltz(hb1 hb1Var, hb1 hb1Var2, float f, hb1 hb1Var3, hb1 hb1Var4, float f2, hb1 hb1Var5, hb1 hb1Var6, e1i e1iVar, Continuation continuation) {
        super(2, continuation);
        this.i = hb1Var;
        this.j = hb1Var2;
        this.k = f;
        this.l = hb1Var3;
        this.m = hb1Var4;
        this.n = f2;
        this.o = hb1Var5;
        this.p = hb1Var6;
        this.q = e1iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ltz ltzVar = new ltz(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        ltzVar.h = obj;
        return ltzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ltz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        to6 to6Var = (to6) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Continuation continuation = null;
        ln1.f0(to6Var, null, null, new mw9(this.i, continuation, (byte) 5), 3);
        ln1.f0(to6Var, null, null, new nw9(this.j, this.k, null, (byte) 2), 3);
        ln1.f0(to6Var, null, null, new mw9(this.l, continuation, (byte) 6), 3);
        ln1.f0(to6Var, null, null, new nw9(this.m, this.n, null, (byte) 3), 3);
        ln1.f0(to6Var, null, null, new mw9(this.o, continuation, (byte) 7), 3);
        ln1.f0(to6Var, null, null, new mw9(this.p, continuation, (byte) 8), 3);
        ln1.f0(to6Var, null, null, new psn(this.q, continuation, (byte) 4), 3);
        return Unit.a;
    }
}
