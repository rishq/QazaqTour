package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sdd extends lwx implements y3e {
    public d3s h;
    public els i;
    public d3s j;
    public boolean k;
    public /* synthetic */ to6 l;
    public /* synthetic */ add m;
    public final /* synthetic */ long n;
    public final /* synthetic */ ycd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdd(long j, ycd ycdVar, Continuation continuation) {
        super(3, continuation);
        this.n = j;
        this.o = ycdVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        sdd sddVar = new sdd(this.n, this.o, (Continuation) obj3);
        sddVar.l = (to6) obj;
        sddVar.m = (add) obj2;
        return sddVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        els elsVar;
        d3s d3sVarM;
        d3s d3sVar;
        to6 to6Var = this.l;
        add addVar = this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.k;
        byte b = 1;
        Continuation continuation = null;
        if (!z) {
            hzg.W(obj);
            zbr zbrVarM = hzg.M(to6Var, null, -1, new pdd(this.o, continuation, b), 1);
            elsVar = new els();
            d3sVarM = hzg.M(to6Var, null, 0, new z32(this.n, null), 1);
            d3sVar = zbrVarM;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d3sVarM = this.j;
            elsVar = this.i;
            d3sVar = this.h;
            hzg.W(obj);
        }
        while (elsVar.b != o41.e) {
            wdv wdvVar = new wdv(getContext());
            wdvVar.g(d3sVar.l(), new md9(elsVar, d3sVarM, (Continuation) null));
            wdvVar.g(d3sVarM.k(), new oa0((Object) elsVar, (Object) addVar, continuation, (byte) 15));
            this.l = null;
            this.m = addVar;
            this.h = d3sVar;
            this.i = elsVar;
            this.j = d3sVarM;
            this.k = true;
            if (wdv.d(wdvVar, this) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }
}
