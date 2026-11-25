package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dsk extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ ry7 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ pg2 k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsk(double d, double d2, pg2 pg2Var, ry7 ry7Var, String str, Continuation continuation, boolean z, boolean z2) {
        super(2, continuation);
        this.i = ry7Var;
        this.j = str;
        this.k = pg2Var;
        this.l = d;
        this.m = d2;
        this.n = z;
        this.o = z2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new dsk(this.l, this.m, this.k, this.i, this.j, continuation, this.n, this.o);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((dsk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            ry7 ry7Var = this.i;
            da daVar = new da(this.j, ((sr1) ry7Var.c).c(), this.k, new Double(this.l), new Double(this.m), Boolean.valueOf(this.n), Boolean.valueOf(this.o));
            this.h = true;
            if (al6.a0(new snc((Object) ry7Var, (Object) daVar, continuation, (byte) 28), this) == vo6Var) {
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
    }
}
