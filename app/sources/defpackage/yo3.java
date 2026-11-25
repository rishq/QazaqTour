package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yo3 extends oro implements nro {
    public final mb3 i;
    public final fkl j;
    public final opv k;
    public cmr l;
    public y79 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo3(evd evdVar, fcj fcjVar, z9l z9lVar, cmr cmrVar, uo3 uo3Var) {
        super(z9lVar, evdVar);
        evdVar.getClass();
        z9lVar.getClass();
        uo3Var.getClass();
        this.i = uo3Var;
        kmr kmrVar = cmrVar.e;
        kmrVar.getClass();
        imr imrVar = cmrVar.f;
        imrVar.getClass();
        fkl fklVar = new fkl(kmrVar, imrVar);
        this.j = fklVar;
        x79 x79Var = new x79(this, (byte) 0);
        uo3Var.getClass();
        opv opvVar = new opv();
        opvVar.b = fklVar;
        opvVar.c = uo3Var;
        opvVar.d = x79Var;
        List list = cmrVar.h;
        list.getClass();
        List list2 = list;
        int iA = rjk.a(jz4.q(10, list2));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list2) {
            linkedHashMap.put(szr.u((fkl) opvVar.b, ((flr) obj).f), obj);
        }
        opvVar.e = linkedHashMap;
        this.k = opvVar;
        this.l = cmrVar;
    }

    public final void s0(b79 b79Var) {
        b79Var.getClass();
        cmr cmrVar = this.l;
        if (cmrVar == null) {
            k530.f("Repeated call to DeserializedPackageFragmentImpl::initialize");
            return;
        }
        this.l = null;
        bmr bmrVar = cmrVar.g;
        bmrVar.getClass();
        this.m = new y79(this, bmrVar, this.j, this.i, null, b79Var, "scope of " + this, new e6(this, (byte) 21));
    }

    @Override // defpackage.oro, defpackage.fh8, defpackage.df1
    public final String toString() {
        StringBuilder sb = new StringBuilder("builtins package fragment for ");
        sb.append(this.g);
        sb.append(" from ");
        int i = y69.a;
        z9l z9lVarC = w69.c(this);
        z9lVarC.getClass();
        sb.append(z9lVarC);
        return sb.toString();
    }

    @Override // defpackage.nro
    public final kuk w() {
        y79 y79Var = this.m;
        if (y79Var != null) {
            return y79Var;
        }
        Intrinsics.l("_memberScope");
        throw null;
    }
}
