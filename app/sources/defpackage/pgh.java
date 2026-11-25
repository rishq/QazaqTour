package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pgh {
    public static final pgh c;
    public static final pgh d;
    public final Map a;
    public final boolean b;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        c = new pgh(aaaVar, false);
        d = new pgh(aaaVar, true);
    }

    public pgh(Map map, boolean z) {
        map.getClass();
        this.a = map;
        this.b = z;
    }

    public final pgh a(boolean z) {
        if (z == this.b) {
            return this;
        }
        Map map = this.a;
        if (!map.isEmpty() || z) {
            return (map.isEmpty() && z) ? d : new pgh(map, z);
        }
        return c;
    }

    public final KTypeProjection b(fgh fghVar, rgh rghVar) {
        KTypeProjection kTypeProjectionD = d(fghVar, rghVar);
        boolean z = this.b;
        if (z) {
            fgh fghVar2 = kTypeProjectionD.b;
            return new KTypeProjection(fghVar2 != null ? eg4.G(fghVar2, fghVar2, false) : null, kTypeProjectionD.a);
        }
        if (!z) {
            return kTypeProjectionD;
        }
        k530.a();
        return null;
    }

    public final fgh c(fgh fghVar, String str) {
        fghVar.getClass();
        fgh fghVar2 = b(fghVar, rgh.INVARIANT).b;
        if (fghVar2 == null) {
            throw new IllegalStateException("Projection in top level type is not possible".concat(str != null ? ": ".concat(str) : ".").toString());
        }
        return fghVar2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0137  */
    /* JADX WARN: Code duplicated, block: B:102:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0140  */
    /* JADX WARN: Code duplicated, block: B:108:0x014c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    public final KTypeProjection d(fgh fghVar, rgh rghVar) {
        KTypeProjection kTypeProjectionD;
        cut cutVar;
        boolean z;
        boolean z2;
        p3 p3VarL;
        p3 p3Var;
        p3 p3Var2;
        fgh fghVarK;
        p3 p3VarM;
        p3 p3VarJ;
        Map map = this.a;
        if (map.isEmpty()) {
            return new KTypeProjection(fghVar, rghVar);
        }
        boolean z3 = fghVar instanceof p3;
        p3 p3Var3 = z3 ? (p3) fghVar : null;
        p3 p3VarJ2 = p3Var3 != null ? p3Var3.J() : null;
        p3 p3Var4 = z3 ? (p3) fghVar : null;
        p3 p3VarM2 = p3Var4 != null ? p3Var4.M() : null;
        if (p3VarJ2 != null && p3VarM2 != null) {
            KTypeProjection kTypeProjectionD2 = d(p3VarJ2, rghVar);
            fgh fghVar2 = kTypeProjectionD2.b;
            p3 p3Var5 = fghVar2 instanceof p3 ? (p3) fghVar2 : null;
            if (p3Var5 != null && (p3VarJ = p3Var5.J()) != null) {
                kTypeProjectionD2 = new KTypeProjection(p3VarJ, kTypeProjectionD2.a);
            }
            KTypeProjection kTypeProjectionD3 = d(p3VarM2, rghVar);
            fgh fghVar3 = kTypeProjectionD3.b;
            p3 p3Var6 = fghVar3 instanceof p3 ? (p3) fghVar3 : null;
            if (p3Var6 != null && (p3VarM = p3Var6.M()) != null) {
                kTypeProjectionD3 = new KTypeProjection(p3VarM, kTypeProjectionD3.a);
            }
            fgh fghVar4 = kTypeProjectionD3.b;
            fgh fghVar5 = kTypeProjectionD2.b;
            if (fghVar4 != null && fghVar5 != null) {
                return new KTypeProjection(d3j.A(fghVar5, fghVar4, ((p3) fghVar).H()), kTypeProjectionD2.a);
            }
            KTypeProjection.c.getClass();
            return KTypeProjection.d;
        }
        peh pehVarO = fghVar.o();
        if (pehVarO == null) {
            return new KTypeProjection(fghVar, rghVar);
        }
        KTypeProjection kTypeProjection = (KTypeProjection) map.get(pehVarO);
        if (kTypeProjection == null) {
            if (!fghVar.getArguments().isEmpty()) {
                List<KTypeProjection> arguments = fghVar.getArguments();
                ArrayList arrayList = new ArrayList(jz4.q(10, arguments));
                for (KTypeProjection kTypeProjection2 : arguments) {
                    rgh rghVar2 = kTypeProjection2.a;
                    fgh fghVar6 = kTypeProjection2.b;
                    if (fghVar6 == null || rghVar2 == null) {
                        KTypeProjection.c.getClass();
                        kTypeProjectionD = KTypeProjection.d;
                    } else {
                        kTypeProjectionD = d(fghVar6, rghVar2);
                    }
                    arrayList.add(kTypeProjectionD);
                }
                boolean zF = fghVar.f();
                List annotations = fghVar.getAnnotations();
                p3 p3Var7 = fghVar instanceof p3 ? (p3) fghVar : null;
                fghVar = e78.u(pehVarO, arrayList, zF, annotations, p3Var7 != null ? p3Var7.s() : null);
            }
            return new KTypeProjection(fghVar, rghVar);
        }
        fgh fghVar7 = kTypeProjection.b;
        rgh rghVar3 = kTypeProjection.a;
        if (fghVar7 == null || rghVar3 == null) {
            return kTypeProjection;
        }
        rgh rghVar4 = rgh.INVARIANT;
        if (rghVar3 != rghVar4) {
            if (rghVar != rghVar4 && rghVar3 != rghVar) {
                k530.f("CONFLICTING_PROJECTION");
                return null;
            }
            rghVar = rghVar3;
        }
        if (fghVar instanceof zmh) {
            zmh zmhVar = (zmh) fghVar;
            if (((!(zmhVar instanceof p3) || ((p3) zmhVar).J() == null) ? null : (cbd) zmhVar) == null) {
                if (fghVar7 instanceof p3) {
                    p3 p3Var8 = (p3) fghVar7;
                    p3 p3VarJ3 = p3Var8.J();
                    Boolean boolValueOf = p3VarJ3 != null ? Boolean.valueOf(p3VarJ3.f()) : null;
                    p3 p3VarM3 = p3Var8.M();
                    if (Intrinsics.f(boolValueOf, p3VarM3 != null ? Boolean.valueOf(p3VarM3.f()) : null)) {
                        cutVar = (cut) fghVar7;
                        z = false;
                        if (fghVar.f()) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        p3VarL = ((p3) cutVar).L(z2);
                        if (p3VarL != null) {
                            if (fghVar instanceof p3) {
                                p3Var = (p3) fghVar;
                            } else {
                                p3Var = null;
                            }
                            if (p3Var == null) {
                                if (cutVar instanceof p3) {
                                }
                                if (p3Var2 != null) {
                                    z = true;
                                }
                            } else {
                                if (cutVar instanceof p3) {
                                }
                                if (p3Var2 != null) {
                                    z = true;
                                }
                            }
                            fghVarK = p3VarL.K(z);
                        } else {
                            p3VarL.getClass();
                            fghVarK = p3VarL;
                        }
                    } else {
                        fghVarK = fghVar7;
                        if (fghVar.f()) {
                            cutVar = (cut) fghVar7;
                            z = false;
                            if (fghVar.f()) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            p3VarL = ((p3) cutVar).L(z2);
                            if (p3VarL != null) {
                                if (fghVar instanceof p3) {
                                    p3Var = (p3) fghVar;
                                } else {
                                    p3Var = null;
                                }
                                if (p3Var == null) {
                                    if (cutVar instanceof p3) {
                                    }
                                    if (p3Var2 != null) {
                                        z = true;
                                    }
                                } else {
                                    if (cutVar instanceof p3) {
                                    }
                                    if (p3Var2 != null) {
                                        z = true;
                                    }
                                }
                                fghVarK = p3VarL.K(z);
                            } else {
                                p3VarL.getClass();
                                fghVarK = p3VarL;
                            }
                        }
                    }
                } else {
                    cutVar = (cut) fghVar7;
                    z = false;
                    if (fghVar.f() || fghVar7.f()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    p3VarL = ((p3) cutVar).L(z2);
                    if (p3VarL != null) {
                        if (fghVar instanceof p3) {
                            p3Var = (p3) fghVar;
                        } else {
                            p3Var = null;
                        }
                        if (p3Var == null && p3Var.C()) {
                            z = true;
                        } else {
                            p3Var2 = cutVar instanceof p3 ? (p3) cutVar : null;
                            if (p3Var2 != null && p3Var2.C() && !fghVar.f()) {
                                z = true;
                            }
                        }
                        fghVarK = p3VarL.K(z);
                    } else {
                        p3VarL.getClass();
                        fghVarK = p3VarL;
                    }
                }
                return new KTypeProjection(fghVarK, rghVar);
            }
        }
        wg3.n("'", fghVar, "' must be non flexible");
        return null;
    }
}
