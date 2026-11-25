package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hw8 extends lwx implements Function2 {
    public oiv h;
    public iw8 i;
    public nhy j;
    public int k;
    public long l;
    public byte m;
    public final /* synthetic */ iw8 n;
    public final /* synthetic */ int o;
    public final /* synthetic */ long p;
    public final /* synthetic */ nhy q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw8(iw8 iw8Var, int i, long j, nhy nhyVar, Continuation continuation) {
        super(2, continuation);
        this.n = iw8Var;
        this.o = i;
        this.p = j;
        this.q = nhyVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new hw8(this.n, this.o, this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hw8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        iw8 iw8Var;
        nhy nhyVar;
        int i;
        long j;
        oiv oivVar;
        Throwable th;
        Object obj2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.m;
        try {
            if (b == 0) {
                hzg.W(obj);
                iw8Var = this.n;
                siv sivVar = iw8Var.g;
                this.h = sivVar;
                this.i = iw8Var;
                nhyVar = this.q;
                this.j = nhyVar;
                i = this.o;
                this.k = i;
                long j2 = this.p;
                this.l = j2;
                this.m = (byte) 1;
                if (sivVar.d(this) != vo6Var) {
                    j = j2;
                    oivVar = sivVar;
                }
                return vo6Var;
            }
            if (b != 1) {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj2 = this.h;
                try {
                    hzg.W(obj);
                    obj2 = obj2;
                    dw8 dw8Var = (dw8) obj;
                    ((riv) obj2).h();
                    return dw8Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((riv) obj2).h();
                    throw th;
                }
            }
            j = this.l;
            i = this.k;
            nhyVar = this.j;
            iw8Var = this.i;
            oiv oivVar2 = this.h;
            hzg.W(obj);
            oivVar = oivVar2;
            tfj.b(iw8Var.c.a(), "ARFinder-DEM--DemTerrainRepositoryImpl", "[" + i + "] (delay " + (System.currentTimeMillis() - j) + ") Fetching " + nhyVar, null, 12);
            this.h = oivVar;
            this.i = null;
            this.j = null;
            this.m = (byte) 2;
            Object objA = iw8Var.a(nhyVar, this);
            if (objA != vo6Var) {
                oiv oivVar3 = oivVar;
                obj = objA;
                obj2 = oivVar3;
                dw8 dw8Var2 = (dw8) obj;
                ((riv) obj2).h();
                return dw8Var2;
            }
            return vo6Var;
        } catch (Throwable th3) {
            oiv oivVar4 = oivVar;
            th = th3;
            obj2 = oivVar4;
            ((riv) obj2).h();
            throw th;
        }
    }
}
