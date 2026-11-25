package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b69 extends p3 {
    public static final /* synthetic */ dgh[] h = {new lkr(b69.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0), new lkr(b69.class, "arguments", "getArguments()Ljava/util/List;", 0)};
    public final vmh c;
    public final boolean d;
    public final mos e;
    public final mos f;
    public final xvh g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b69(vmh vmhVar, Function0 function0, boolean z) {
        super(function0);
        vmhVar.getClass();
        this.c = vmhVar;
        this.d = z;
        this.e = oo3.N(null, new z59(this, (byte) 0));
        this.f = oo3.N(null, new x5(this, function0, (byte) 19));
        this.g = myh.a(f2i.PUBLICATION, new z59(this, (byte) 1));
    }

    @Override // defpackage.p3
    public final boolean C() {
        vmh vmhVar = this.c;
        vmhVar.getClass();
        return vmhVar.g0() instanceof kt8;
    }

    @Override // defpackage.p3
    public final boolean E() {
        vmh vmhVar = this.c;
        if (vmhVar != null) {
            ckl cklVar = zkh.e;
            return zkh.B(vmhVar, j2x.b);
        }
        zkh.a(138);
        throw null;
    }

    @Override // defpackage.p3
    public final boolean H() {
        return this.c instanceof rzr;
    }

    @Override // defpackage.p3
    public final boolean I() {
        return d0f.I0(this.c);
    }

    @Override // defpackage.p3
    public final p3 J() {
        od10 od10VarG0 = this.c.g0();
        if (od10VarG0 instanceof zad) {
            return new b69(((zad) od10VarG0).c, null);
        }
        return null;
    }

    @Override // defpackage.p3
    public final p3 K(boolean z) {
        vmh vmhVarG;
        vmh vmhVar = this.c;
        if (z) {
            vmhVarG = vs5.g(vmhVar.g0(), true);
            if (vmhVarG == null) {
                return this;
            }
        } else {
            kt8 kt8Var = vmhVar instanceof kt8 ? (kt8) vmhVar : null;
            if (kt8Var == null || (vmhVarG = kt8Var.c) == null) {
                return this;
            }
        }
        return new b69(vmhVarG, null);
    }

    @Override // defpackage.p3
    public final p3 L(boolean z) {
        vmh vmhVar = this.c;
        vmhVar.getClass();
        if (!(vmhVar.g0() instanceof zad) && vmhVar.d0() == z) {
            return this;
        }
        od10 od10VarH = t410.h(vmhVar, z);
        od10VarH.getClass();
        return new b69(od10VarH, null);
    }

    @Override // defpackage.p3
    public final p3 M() {
        od10 od10VarG0 = this.c.g0();
        if (od10VarG0 instanceof zad) {
            return new b69(((zad) od10VarG0).d, null);
        }
        return null;
    }

    public final peh N(vmh vmhVar) {
        cfh cfhVarX;
        Class cls;
        lgh lghVarX;
        vmh vmhVarB;
        if (this.d) {
            do4 do4VarC = vmhVar.c0().C();
            u6n u6nVar = do4VarC instanceof u6n ? (u6n) do4VarC : null;
            if (u6nVar != null) {
                return new ggh(y69.g(u6nVar));
            }
        }
        do4 do4VarC2 = vmhVar.c0().C();
        if (do4VarC2 instanceof x9l) {
            Class clsQ = xa20.q((x9l) do4VarC2);
            if (clsQ != null) {
                if (!zkh.z(vmhVar)) {
                    if (t410.e(vmhVar)) {
                        return new ieh(clsQ);
                    }
                    Class cls2 = (Class) zms.b.get(clsQ);
                    if (cls2 != null) {
                        clsQ = cls2;
                    }
                    return new ieh(clsQ);
                }
                c410 c410Var = (c410) CollectionsKt.z0(vmhVar.R());
                if (c410Var == null || (vmhVarB = c410Var.b()) == null) {
                    return new ieh(clsQ);
                }
                peh pehVarN = N(t410.h(vmhVarB, true));
                if (pehVarN != null) {
                    return new ieh(xa20.e(vbh.F(kf60.D(pehVarN))));
                }
                ktg.o(this, "Cannot determine classifier for array element type: ");
                return null;
            }
        } else if (do4VarC2 instanceof t310) {
            t310 t310Var = (t310) do4VarC2;
            eh8 eh8VarH = t310Var.h();
            eh8VarH.getClass();
            if (eh8VarH instanceof x9l) {
                lghVarX = hj30.X((x9l) eh8VarH);
            } else if (eh8VarH instanceof fw3) {
                eh8 eh8VarH2 = ((fw3) eh8VarH).h();
                eh8VarH2.getClass();
                if (eh8VarH2 instanceof x9l) {
                    cfhVarX = hj30.X((x9l) eh8VarH2);
                } else {
                    s79 s79Var = eh8VarH instanceof s79 ? (s79) eh8VarH : null;
                    if (s79Var == null) {
                        ktg.o(eh8VarH, "Non-class callable descriptor must be deserialized: ");
                        return null;
                    }
                    p79 p79VarZ = s79Var.z();
                    if (p79VarZ instanceof tch) {
                        jos josVar = ((tch) p79VarZ).d;
                        jos josVar2 = josVar instanceof jos ? josVar : null;
                        if (josVar2 == null || (cls = josVar2.a) == null) {
                            xk8.g("Container of top-level deserialized member is not resolved: ", s79Var, " (", josVar);
                            return null;
                        }
                        afh afhVarC = tos.a.c(cls);
                        afhVarC.getClass();
                        cfhVarX = (tfh) afhVarC;
                    } else if (p79VarZ instanceof f4j) {
                        cfhVarX = ((f4j) p79VarZ).b;
                    } else {
                        if (!(p79VarZ instanceof ros)) {
                            ktg.o(s79Var, "Container of deserialized member is not resolved: ");
                            return null;
                        }
                        cfhVarX = t9a.c;
                    }
                }
                Object objQ = eh8VarH.Q(new tb60(cfhVarX), Unit.a);
                objQ.getClass();
                lghVarX = (lgh) objQ;
            } else {
                ktg.o(eh8VarH, "Unknown type parameter container: ");
            }
            return new jgh(lghVarX, t310Var);
        }
        return null;
    }

    @Override // defpackage.p3
    public final fgh d() {
        vmh vmhVar = this.c;
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        p0 p0Var = od10VarG0 instanceof p0 ? (p0) od10VarG0 : null;
        vcw vcwVarP0 = p0Var != null ? p0Var.p0() : null;
        if (vcwVarP0 != null) {
            return new b69(vcwVarP0, this.b, true);
        }
        return null;
    }

    @Override // defpackage.p3
    public final boolean equals(Object obj) {
        if (!e4y.a) {
            return super.equals(obj);
        }
        if (!(obj instanceof b69)) {
            return false;
        }
        b69 b69Var = (b69) obj;
        return Intrinsics.f(this.c, b69Var.c) && Intrinsics.f(o(), b69Var.o()) && Intrinsics.f(getArguments(), b69Var.getArguments());
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return this.c.d0();
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        dgh dghVar = h[1];
        Object objInvoke = this.f.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.p3
    public final int hashCode() {
        if (!e4y.a) {
            return super.hashCode();
        }
        int iHashCode = this.c.hashCode() * 31;
        peh pehVarO = o();
        return getArguments().hashCode() + ((iHashCode + (pehVarO != null ? pehVarO.hashCode() : 0)) * 31);
    }

    @Override // defpackage.p3
    public final xvh n() {
        return this.g;
    }

    @Override // defpackage.fgh
    public final peh o() {
        dgh dghVar = h[0];
        return (peh) this.e.invoke();
    }

    @Override // defpackage.p3
    public final ceh s() {
        do4 do4VarC = this.c.c0().C();
        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar != null) {
            String str = v6h.a;
            if (v6h.j.containsKey(w69.f(x9lVar))) {
                if (e4y.a) {
                    peh pehVarO = o();
                    pehVarO.getClass();
                    return new i69((ceh) pehVarO, x9lVar);
                }
                peh pehVarO2 = o();
                pehVarO2.getClass();
                return fp3.a((ceh) pehVarO2);
            }
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b69(vmh vmhVar, Function0 function0) {
        this(vmhVar, function0, false);
        vmhVar.getClass();
    }
}
