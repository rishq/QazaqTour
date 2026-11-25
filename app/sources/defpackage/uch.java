package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uch implements kuk {
    public static final /* synthetic */ dgh[] f = {new lkr(uch.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)};
    public final opv b;
    public final qxh c;
    public final wxh d;
    public final bcj e;

    public uch(opv opvVar, vns vnsVar, qxh qxhVar) {
        this.b = opvVar;
        this.c = qxhVar;
        this.d = new wxh(opvVar, vnsVar, qxhVar);
        this.e = new bcj((fcj) ((b00) opvVar.b).a, new a6h(this, (byte) 6));
    }

    @Override // defpackage.kuk
    public final Set a() {
        kuk[] kukVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kuk kukVar : kukVarArrH) {
            oz4.w(linkedHashSet, kukVar.a());
        }
        linkedHashSet.addAll(this.d.a());
        return linkedHashSet;
    }

    @Override // defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        i(cklVar, y3nVar);
        kuk[] kukVarArrH = h();
        Collection collectionB = this.d.b(cklVar, y3nVar);
        for (kuk kukVar : kukVarArrH) {
            collectionB = vbh.p(collectionB, kukVar.b(cklVar, y3nVar));
        }
        return collectionB == null ? jaa.b : collectionB;
    }

    @Override // defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        i(cklVar, y3nVar);
        wxh wxhVar = this.d;
        wxhVar.getClass();
        do4 do4Var = null;
        x9l x9lVarV = wxhVar.v(cklVar, null);
        if (x9lVarV != null) {
            return x9lVarV;
        }
        for (kuk kukVar : h()) {
            do4 do4VarC = kukVar.c(cklVar, y3nVar);
            if (do4VarC != null) {
                if (!(do4VarC instanceof eo4) || !((xtk) do4VarC).O()) {
                    return do4VarC;
                }
                if (do4Var == null) {
                    do4Var = do4VarC;
                }
            }
        }
        return do4Var;
    }

    @Override // defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        i(cklVar, y3nVar);
        kuk[] kukVarArrH = h();
        this.d.getClass();
        Collection collectionP = y9a.b;
        for (kuk kukVar : kukVarArrH) {
            collectionP = vbh.p(collectionP, kukVar.d(cklVar, y3nVar));
        }
        return collectionP == null ? jaa.b : collectionP;
    }

    @Override // defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        kuk[] kukVarArrH = h();
        Collection collectionE = this.d.e(g69Var, function1);
        for (kuk kukVar : kukVarArrH) {
            collectionE = vbh.p(collectionE, kukVar.e(g69Var, function1));
        }
        return collectionE == null ? jaa.b : collectionE;
    }

    @Override // defpackage.kuk
    public final Set f() {
        HashSet hashSetA0 = mbj.a0(w52.r(h()));
        if (hashSetA0 == null) {
            return null;
        }
        hashSetA0.addAll(this.d.f());
        return hashSetA0;
    }

    @Override // defpackage.kuk
    public final Set g() {
        kuk[] kukVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kuk kukVar : kukVarArrH) {
            oz4.w(linkedHashSet, kukVar.g());
        }
        linkedHashSet.addAll(this.d.g());
        return linkedHashSet;
    }

    public final kuk[] h() {
        return (kuk[]) bb20.V(this.e, f[0]);
    }

    public final void i(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        doy.b(jy9.A, y3nVar, this.c, cklVar);
    }

    public final String toString() {
        return "scope for " + this.c;
    }
}
