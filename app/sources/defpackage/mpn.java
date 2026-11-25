package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mpn extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpn(wpn wpnVar, long j, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.l = wpnVar;
        this.j = j;
        this.m = str;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                boolean z = this.k;
                return new mpn((wpn) this.l, this.j, (String) obj2, z, continuation);
            case 1:
                return new mpn(this.j, this.k, (zt9) obj2, continuation);
            default:
                return new mpn(this.k, (qbx) this.l, this.j, (uhl) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((mpn) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        zt9 zt9Var;
        Object value;
        Object value2;
        ArrayList arrayList;
        byte b = this.h;
        Object obj2 = this.m;
        long j = this.j;
        boolean z = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    m4w m4wVar = ((wpn) this.l).p;
                    exn exnVar = new exn(j, (String) obj2, z);
                    this.i = true;
                    if (m4wVar.emit(exnVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    Long l = new Long(j);
                    Continuation continuation = null;
                    if (!hzg.J(new Long(l.longValue()))) {
                        l = null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (!z) {
                        boolValueOf = null;
                    }
                    zt9 zt9Var2 = (zt9) obj2;
                    if (l != null && boolValueOf != null) {
                        long jLongValue = l.longValue();
                        n640 n640Var = (n640) zt9Var2.c;
                        this.l = zt9Var2;
                        this.i = true;
                        obj = ln1.K0((io6) n640Var.f, new pa1(n640Var, jLongValue, continuation, (byte) 3), this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                        zt9Var = zt9Var2;
                    }
                    return Unit.a;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zt9Var = (zt9) this.l;
                hzg.W(obj);
                ph phVar = (ph) obj;
                if (Intrinsics.f(phVar, nh.a) || Intrinsics.f(phVar, mh.a)) {
                    e6x e6xVar = (e6x) zt9Var.f;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, rh.a));
                } else {
                    if (!(phVar instanceof oh)) {
                        k530.a();
                        return null;
                    }
                    e6x e6xVar2 = (e6x) zt9Var.f;
                    do {
                        value2 = e6xVar2.getValue();
                        List<ch> list = ((oh) phVar).a;
                        arrayList = new ArrayList(jz4.q(10, list));
                        for (ch chVar : list) {
                            long j2 = chVar.a;
                            String str = chVar.b;
                            String str2 = chVar.c;
                            String str3 = chVar.d;
                            String str4 = chVar.e;
                            boolean z4 = chVar.f;
                            bh bhVar = chVar.g;
                            arrayList.add(new uh(j2, str, str2, str3, str4, z4, new th(bhVar.a, bhVar.b)));
                        }
                    } while (!e6xVar2.k(value2, new qh(arrayList)));
                }
                return Unit.a;
            default:
                qbx qbxVar = (qbx) this.l;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    if (!z) {
                        return Unit.a;
                    }
                    this.i = true;
                    if (qbxVar.c(j, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                h0p h0pVar = qbxVar.a;
                if (h0pVar.p() >= h0pVar.m() - 1) {
                    ((Function0) ((uhl) obj2).getValue()).invoke();
                } else {
                    qbxVar.b(qbxVar.e.g() + 1);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpn(long j, boolean z, zt9 zt9Var, Continuation continuation) {
        super(2, continuation);
        this.j = j;
        this.k = z;
        this.m = zt9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpn(boolean z, qbx qbxVar, long j, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.k = z;
        this.l = qbxVar;
        this.j = j;
        this.m = uhlVar;
    }
}
