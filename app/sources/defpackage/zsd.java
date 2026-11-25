package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zsd extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ long l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zsd(long j, Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.m = obj;
        this.l = j;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                long j = this.l;
                zsd zsdVar = new zsd(j, (ctd) obj4, (Continuation) obj3, (byte) 0);
                zsdVar.j = (add) obj;
                zsdVar.k = obj2;
                return zsdVar.invokeSuspend(Unit.a);
            case 1:
                long j2 = this.l;
                zsd zsdVar2 = new zsd(j2, (imi) obj4, (Continuation) obj3, (byte) 1);
                zsdVar2.j = (add) obj;
                zsdVar2.k = obj2;
                return zsdVar2.invokeSuspend(Unit.a);
            case 2:
                long j3 = this.l;
                zsd zsdVar3 = new zsd(j3, (vl40) obj4, (Continuation) obj3, (byte) 2);
                zsdVar3.j = (add) obj;
                zsdVar3.k = obj2;
                return zsdVar3.invokeSuspend(Unit.a);
            case 3:
                long j4 = ((z1o) obj2).a;
                zsd zsdVar4 = new zsd((xsq) this.k, (fbi) obj4, (Continuation) obj3);
                zsdVar4.j = (s3r) obj;
                zsdVar4.l = j4;
                return zsdVar4.invokeSuspend(Unit.a);
            case 4:
                long j5 = this.l;
                zsd zsdVar5 = new zsd(j5, (cmw) obj4, (Continuation) obj3, (byte) 4);
                zsdVar5.j = (add) obj;
                zsdVar5.k = obj2;
                return zsdVar5.invokeSuspend(Unit.a);
            default:
                long j6 = this.l;
                zsd zsdVar6 = new zsd(j6, (hys) obj4, (Continuation) obj3, (byte) 5);
                zsdVar6.j = (add) obj;
                zsdVar6.k = obj2;
                return zsdVar6.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ycd gv6Var;
        byte b = this.h;
        byte b2 = 0;
        byte b3 = 3;
        int i = 2;
        Object obj2 = this.m;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    add addVar = (add) this.j;
                    cgu cguVar = new cgu(new q1(this.k, obj2, this.l, (Continuation) null, (byte) 4));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, cguVar, this) == vo6Var) {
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
            case 1:
                long j = this.l;
                o220 o220Var = ((imi) obj2).c;
                add addVar2 = (add) this.j;
                Object obj3 = this.k;
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((Number) obj3).intValue();
                    xdd xddVarE = ((p320) o220Var).e(j);
                    x220 x220VarD = ((p320) o220Var).d(j);
                    fd fdVar = new fd((int) b3, continuation, (byte) 21);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar2);
                    Object objH = ln1.H(addVar2, new ted((b4e) fdVar, continuation, (byte) 4), this, va6.e, new ycd[]{xddVarE, x220VarD});
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    add addVar3 = (add) this.j;
                    ((Number) this.k).intValue();
                    Continuation continuation2 = null;
                    xdd xddVar = new xdd(new cgu(new wc1((vl40) obj2, this.l, continuation2, (byte) 9)), new dwk(b3, continuation2, b2), (byte) 1);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar3, xddVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                e6x e6xVar = ((fbi) obj2).c;
                xsq xsqVar = (xsq) this.k;
                s3r s3rVar = (s3r) this.j;
                long j2 = this.l;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    xsqVar.a.setValue(new Float(Float.intBitsToFloat((int) (j2 >> 32))));
                    e6xVar.m(null, Boolean.TRUE);
                    this.j = null;
                    this.l = j2;
                    this.i = true;
                    if (s3rVar.u(this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                xsqVar.a.setValue(null);
                e6xVar.m(null, Boolean.FALSE);
                return Unit.a;
            case 4:
                add addVar4 = (add) this.j;
                Object obj5 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ycd gv6Var2 = !((Boolean) obj5).booleanValue() ? new gv6(Boolean.FALSE, (byte) 2) : mwr.F(((cmw) obj2).a.a, false, new String[]{"table_smart_download"}, new jc8(this.l, b3));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar4, gv6Var2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar5 = (add) this.j;
                Object obj6 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    if (((Boolean) obj6).booleanValue()) {
                        gv6Var = new ced(j740.v(new ycn(((y1q) ((hys) obj2).d).b.c(this.l), (byte) 11)), new p0w(i, continuation, b3));
                    } else {
                        gv6Var = new gv6(Boolean.FALSE, (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar5, gv6Var, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsd(xsq xsqVar, fbi fbiVar, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 3;
        this.k = xsqVar;
        this.m = fbiVar;
    }
}
