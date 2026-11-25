package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class luk implements kuk {
    @Override // defpackage.kuk
    public Set a() {
        Collection collectionE = e(g69.p, a29.D);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof gcw) {
                ckl name = ((gcw) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // defpackage.kuk
    public Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.kuk
    public do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return null;
    }

    @Override // defpackage.kuk
    public Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.kuk
    public Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return y9a.b;
    }

    @Override // defpackage.kuk
    public Set f() {
        return null;
    }

    @Override // defpackage.kuk
    public Set g() {
        Collection collectionE = e(g69.q, a29.D);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionE) {
            if (obj instanceof qc20) {
                ckl name = ((qc20) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }
}
