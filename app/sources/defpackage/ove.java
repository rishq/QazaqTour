package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ove extends lwx implements Function2 {
    public final /* synthetic */ byte h = 2;
    public boolean i;
    public final /* synthetic */ ijc j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ vie l;
    public final /* synthetic */ pau m;
    public final /* synthetic */ b1u n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(ijc ijcVar, vr7 vr7Var, vie vieVar, pau pauVar, b1u b1uVar, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.j = ijcVar;
        this.k = vr7Var;
        this.l = vieVar;
        this.m = pauVar;
        this.n = b1uVar;
        this.o = i;
        this.p = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                int i = this.o;
                int i2 = this.p;
                return new ove(this.j, this.l, (vr7) obj2, this.m, this.n, i, i2, continuation);
            case 1:
                int i3 = this.o;
                int i4 = this.p;
                return new ove(this.j, (vr7) obj2, this.l, this.m, this.n, i3, i4, continuation);
            default:
                return new ove(this.o, this.p, this.j, this.l, this.n, (b1u) obj2, this.m, continuation);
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
        return ((ove) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objZ;
        w0u w0uVar;
        cuq cuqVar;
        Object objZ2;
        w0u w0uVar2;
        cuq cuqVar2;
        Object objX;
        w0u w0uVar3;
        cuq cuqVar3;
        byte b = this.h;
        int i = this.p;
        int i2 = this.o;
        Object obj2 = this.k;
        b1u b1uVar = this.n;
        pau pauVar = this.m;
        vie vieVar = this.l;
        ijc ijcVar = this.j;
        switch (b) {
            case 0:
                vr7 vr7Var = (vr7) obj2;
                Object n7uVar = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    zxm zxmVar = (zxm) ijcVar.b;
                    vie vieVarC = vr7Var.b().c();
                    this.i = true;
                    objZ = zxmVar.z(vieVar, vieVarC, pauVar, this);
                    if (objZ != n7uVar) {
                    }
                    return n7uVar;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objZ = obj;
                fnw fnwVar = (fnw) objZ;
                if (fnwVar == null) {
                    return n7u.c;
                }
                hnw hnwVar = fnwVar.a;
                List list = hnwVar.a;
                vei veiVarB = a.b();
                veiVarB.addAll(list);
                if (!Intrinsics.f(vr7Var.b().c(), CollectionsKt.d0(list))) {
                    veiVarB.addAll(x2j.S((vie) CollectionsKt.d0(list), vr7Var.b().c()));
                }
                vei veiVarA = a.a(veiVarB);
                List listS = x2j.S(b1uVar.c(), (vie) CollectionsKt.U(list));
                tr7 tr7Var = vr7.a;
                vie vieVar2 = (vie) CollectionsKt.U(list);
                ur7 ur7Var = ur7.FreeDraw;
                vieVar2.getClass();
                uos uosVar = tos.a;
                ceh cehVarB = uosVar.b(w0u.class);
                if (cehVarB.equals(uosVar.b(w0u.class))) {
                    w0uVar = new w0u(vieVar2);
                } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                    w0uVar = (w0u) new x0u(vieVar2);
                } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                    w0uVar = (w0u) new a1u(vieVar2);
                } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                    w0uVar = (w0u) new y0u(vieVar2);
                } else {
                    if (!cehVarB.equals(uosVar.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(w0u.class).A()));
                        return null;
                    }
                    w0uVar = (w0u) new z0u(vieVar2);
                }
                if (listS.isEmpty()) {
                    tr7Var.getClass();
                    cuqVar = tr7.b;
                } else {
                    double[][] dArrM0 = x2j.m0(x2j.a0(listS));
                    List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                    Double dValueOf = Double.valueOf(100000.0d);
                    cuqVar = new cuq(dArrM0, new guq(listJ, iz4.j(dValueOf, dValueOf)));
                }
                d7u d7uVar = new d7u(i2, new sr7(w0uVar, cuqVar, listS, ur7Var));
                b1u b1uVarB = vr7Var.b();
                ur7 ur7Var2 = ur7.SmartTap;
                tr7Var.getClass();
                n7uVar = new n7u(iz4.j(d7uVar, new d7u(i, tr7.a(b1uVarB, veiVarA, ur7Var2))), hnwVar.b);
                return n7uVar;
            case 1:
                vr7 vr7Var2 = (vr7) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    zxm zxmVar2 = (zxm) ijcVar.b;
                    vie vieVarC2 = vr7Var2.b().c();
                    this.i = true;
                    objZ2 = zxmVar2.z(vieVarC2, vieVar, pauVar, this);
                    if (objZ2 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objZ2 = obj;
                }
                fnw fnwVar2 = (fnw) objZ2;
                if (fnwVar2 == null) {
                    return n7u.c;
                }
                hnw hnwVar2 = fnwVar2.a;
                List list2 = hnwVar2.a;
                vei veiVarB2 = a.b();
                if (!Intrinsics.f(vr7Var2.b().c(), CollectionsKt.U(list2))) {
                    veiVarB2.addAll(x2j.S(vr7Var2.b().c(), (vie) CollectionsKt.U(list2)));
                }
                veiVarB2.addAll(list2);
                vei veiVarA2 = a.a(veiVarB2);
                List listS2 = x2j.S((vie) CollectionsKt.d0(list2), b1uVar.c());
                tr7 tr7Var2 = vr7.a;
                vie vieVar3 = (vie) CollectionsKt.d0(list2);
                ur7 ur7Var3 = ur7.SmartTap;
                vieVar3.getClass();
                uos uosVar2 = tos.a;
                ceh cehVarB2 = uosVar2.b(w0u.class);
                if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                    w0uVar2 = new w0u(vieVar3);
                } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                    w0uVar2 = (w0u) new x0u(vieVar3);
                } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                    w0uVar2 = (w0u) new a1u(vieVar3);
                } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                    w0uVar2 = (w0u) new y0u(vieVar3);
                } else {
                    if (!cehVarB2.equals(uosVar2.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(w0u.class).A()));
                        return null;
                    }
                    w0uVar2 = (w0u) new z0u(vieVar3);
                }
                if (veiVarA2.isEmpty()) {
                    tr7Var2.getClass();
                    cuqVar2 = tr7.b;
                } else {
                    vei veiVar = ur7Var3 == ur7.FreeDraw ? veiVarA2 : null;
                    double[][] dArrM1 = x2j.m0(veiVar != null ? x2j.a0(veiVar) : veiVarA2);
                    List listJ2 = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                    Double dValueOf2 = Double.valueOf(100000.0d);
                    cuqVar2 = new cuq(dArrM1, new guq(listJ2, iz4.j(dValueOf2, dValueOf2)));
                }
                d7u d7uVar2 = new d7u(i2, new sr7(w0uVar2, cuqVar2, veiVarA2, ur7Var3));
                ur7 ur7Var4 = ur7.FreeDraw;
                tr7Var2.getClass();
                return new n7u(iz4.j(d7uVar2, new d7u(i, tr7.a(b1uVar, listS2, ur7Var4))), hnwVar2.b);
            default:
                Object n7uVar2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zxm zxmVar3 = (zxm) ijcVar.b;
                    this.i = true;
                    objX = zxmVar3.x(vieVar, pauVar, this);
                    if (objX != n7uVar2) {
                    }
                    return n7uVar2;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objX = obj;
                fnw fnwVar3 = (fnw) objX;
                if (fnwVar3 == null) {
                    return n7u.c;
                }
                hnw hnwVar3 = fnwVar3.a;
                b1u b1uVar2 = (b1u) obj2;
                vie vieVar4 = (vie) CollectionsKt.U(hnwVar3.a);
                List listS3 = x2j.S(b1uVar.c(), vieVar4);
                List listS4 = x2j.S(vieVar4, b1uVar2.c());
                tr7 tr7Var3 = vr7.a;
                ur7 ur7Var5 = ur7.FreeDraw;
                uos uosVar3 = tos.a;
                ceh cehVarB3 = uosVar3.b(w0u.class);
                if (cehVarB3.equals(uosVar3.b(w0u.class))) {
                    w0uVar3 = new w0u(vieVar4);
                } else if (cehVarB3.equals(uosVar3.b(x0u.class))) {
                    w0uVar3 = (w0u) new x0u(vieVar4);
                } else if (cehVarB3.equals(uosVar3.b(a1u.class))) {
                    w0uVar3 = (w0u) new a1u(vieVar4);
                } else if (cehVarB3.equals(uosVar3.b(y0u.class))) {
                    w0uVar3 = (w0u) new y0u(vieVar4);
                } else {
                    if (!cehVarB3.equals(uosVar3.b(z0u.class))) {
                        k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(w0u.class).A()));
                        return null;
                    }
                    w0uVar3 = (w0u) new z0u(vieVar4);
                }
                if (listS3.isEmpty()) {
                    tr7Var3.getClass();
                    cuqVar3 = tr7.b;
                } else {
                    double[][] dArrM2 = x2j.m0(x2j.a0(listS3));
                    List listJ3 = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                    Double dValueOf3 = Double.valueOf(100000.0d);
                    cuqVar3 = new cuq(dArrM2, new guq(listJ3, iz4.j(dValueOf3, dValueOf3)));
                }
                d7u d7uVar3 = new d7u(i2, new sr7(w0uVar3, cuqVar3, listS3, ur7Var5));
                tr7Var3.getClass();
                n7uVar2 = new n7u(iz4.j(d7uVar3, new d7u(i, tr7.a(b1uVar2, listS4, ur7Var5))), hnwVar3.b);
                return n7uVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(int i, int i2, ijc ijcVar, vie vieVar, b1u b1uVar, b1u b1uVar2, pau pauVar, Continuation continuation) {
        super(2, continuation);
        this.j = ijcVar;
        this.l = vieVar;
        this.m = pauVar;
        this.n = b1uVar;
        this.k = b1uVar2;
        this.o = i;
        this.p = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ove(ijc ijcVar, vie vieVar, vr7 vr7Var, pau pauVar, b1u b1uVar, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.j = ijcVar;
        this.l = vieVar;
        this.k = vr7Var;
        this.m = pauVar;
        this.n = b1uVar;
        this.o = i;
        this.p = i2;
    }
}
