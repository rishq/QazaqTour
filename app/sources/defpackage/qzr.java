package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qzr extends i410 {
    public static final z6h c;
    public static final z6h d;
    public final s39 b = new s39(new pk5((byte) 24));

    static {
        q410 q410Var = q410.COMMON;
        c = oie.I(q410Var, false, null, 5).i(a7h.FLEXIBLE_LOWER_BOUND);
        d = oie.I(q410Var, false, null, 5).i(a7h.FLEXIBLE_UPPER_BOUND);
    }

    @Override // defpackage.i410
    public final c410 d(vmh vmhVar) {
        vmhVar.getClass();
        return new d410(h(vmhVar, new z6h(q410.COMMON, false, false, null, 62)));
    }

    public final Pair g(vcw vcwVar, x9l x9lVar, z6h z6hVar) {
        if (vcwVar.c0().getParameters().isEmpty()) {
            return new Pair(vcwVar, Boolean.FALSE);
        }
        if (zkh.z(vcwVar)) {
            c410 c410Var = (c410) vcwVar.R().get(0);
            sc20 sc20VarA = c410Var.a();
            vmh vmhVarB = c410Var.b();
            vmhVarB.getClass();
            return new Pair(isg.Z(vcwVar.a0(), vcwVar.c0(), a.c(new d410(h(vmhVarB, z6hVar), sc20VarA)), vcwVar.d0()), Boolean.FALSE);
        }
        if (hzg.D(vcwVar)) {
            return new Pair(oua.c(mua.ERROR_RAW_TYPE, vcwVar.c0().toString()), Boolean.FALSE);
        }
        kuk kukVarR = x9lVar.R(this);
        kukVarR.getClass();
        t210 t210VarA0 = vcwVar.a0();
        y210 y210VarF = x9lVar.f();
        y210VarF.getClass();
        List parameters = x9lVar.f().getParameters();
        parameters.getClass();
        List<t310> list = parameters;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (t310 t310Var : list) {
            t310Var.getClass();
            s39 s39Var = this.b;
            arrayList.add(pk5.B(t310Var, z6hVar, s39Var, s39Var.C(t310Var, z6hVar)));
        }
        return new Pair(isg.b0(t210VarA0, y210VarF, arrayList, vcwVar.d0(), kukVarR, new c1(x9lVar, this, vcwVar, z6hVar)), Boolean.TRUE);
    }

    public final vmh h(vmh vmhVar, z6h z6hVar) {
        do4 do4VarC = vmhVar.c0().C();
        if (do4VarC instanceof t310) {
            return h(this.b.C((t310) do4VarC, z6hVar.h(true)), z6hVar);
        }
        if (!(do4VarC instanceof x9l)) {
            lr6.i(do4VarC, "Unexpected declaration kind: ");
            return null;
        }
        do4 do4VarC2 = bb20.O0(vmhVar).c0().C();
        if (do4VarC2 instanceof x9l) {
            Pair pairG = g(bb20.h0(vmhVar), (x9l) do4VarC, c);
            vcw vcwVar = (vcw) pairG.b;
            boolean zBooleanValue = ((Boolean) pairG.c).booleanValue();
            Pair pairG2 = g(bb20.O0(vmhVar), (x9l) do4VarC2, d);
            vcw vcwVar2 = (vcw) pairG2.b;
            return (zBooleanValue || ((Boolean) pairG2.c).booleanValue()) ? new rzr(vcwVar, vcwVar2) : isg.A(vcwVar, vcwVar2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + do4VarC2 + "\" while for lower it's \"" + do4VarC + '\"').toString());
    }
}
