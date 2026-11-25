package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dd4 implements kuk {
    public final String b;
    public final kuk[] c;

    public dd4(String str, kuk[] kukVarArr) {
        this.b = str;
        this.c = kukVarArr;
    }

    @Override // defpackage.kuk
    public final Set a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kuk kukVar : this.c) {
            oz4.w(linkedHashSet, kukVar.a());
        }
        return linkedHashSet;
    }

    @Override // defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        kuk[] kukVarArr = this.c;
        int length = kukVarArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return kukVarArr[0].b(cklVar, y3nVar);
        }
        Collection collectionP = null;
        for (kuk kukVar : kukVarArr) {
            collectionP = vbh.p(collectionP, kukVar.b(cklVar, y3nVar));
        }
        return collectionP == null ? jaa.b : collectionP;
    }

    @Override // defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        do4 do4Var = null;
        for (kuk kukVar : this.c) {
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
        kuk[] kukVarArr = this.c;
        int length = kukVarArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return kukVarArr[0].d(cklVar, y3nVar);
        }
        Collection collectionP = null;
        for (kuk kukVar : kukVarArr) {
            collectionP = vbh.p(collectionP, kukVar.d(cklVar, y3nVar));
        }
        return collectionP == null ? jaa.b : collectionP;
    }

    @Override // defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        kuk[] kukVarArr = this.c;
        int length = kukVarArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return kukVarArr[0].e(g69Var, function1);
        }
        Collection collectionP = null;
        for (kuk kukVar : kukVarArr) {
            collectionP = vbh.p(collectionP, kukVar.e(g69Var, function1));
        }
        return collectionP == null ? jaa.b : collectionP;
    }

    @Override // defpackage.kuk
    public final Set f() {
        return mbj.a0(w52.r(this.c));
    }

    @Override // defpackage.kuk
    public final Set g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kuk kukVar : this.c) {
            oz4.w(linkedHashSet, kukVar.g());
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.b;
    }
}
