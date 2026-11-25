package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class unx implements kuk {
    public final kuk b;
    public final m410 c;
    public HashMap d;
    public final v2y e;

    public unx(kuk kukVar, m410 m410Var) {
        kukVar.getClass();
        m410Var.getClass();
        this.b = kukVar;
        myh.b(new a6h(m410Var, (byte) 26));
        this.c = new m410(ln1.L0(m410Var.a));
        this.e = myh.b(new a6h(this, (byte) 27));
    }

    @Override // defpackage.kuk
    public final Set a() {
        return this.b.a();
    }

    @Override // defpackage.kuk
    public final Collection b(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return i(this.b.b(cklVar, y3nVar));
    }

    @Override // defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        do4 do4VarC = this.b.c(cklVar, y3nVar);
        if (do4VarC != null) {
            return (do4) h(do4VarC);
        }
        return null;
    }

    @Override // defpackage.kuk
    public final Collection d(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        return i(this.b.d(cklVar, y3nVar));
    }

    @Override // defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        g69Var.getClass();
        return (Collection) this.e.getValue();
    }

    @Override // defpackage.kuk
    public final Set f() {
        return this.b.f();
    }

    @Override // defpackage.kuk
    public final Set g() {
        return this.b.g();
    }

    public final eh8 h(eh8 eh8Var) {
        m410 m410Var = this.c;
        if (m410Var.a.e()) {
            return eh8Var;
        }
        HashMap map = this.d;
        if (map == null) {
            map = new HashMap();
            this.d = map;
        }
        Object objE = map.get(eh8Var);
        if (objE == null) {
            if (!(eh8Var instanceof tnx)) {
                lr6.i(eh8Var, "Unknown descriptor in scope: ");
                return null;
            }
            objE = ((tnx) eh8Var).e(m410Var);
            if (objE == null) {
                ktg.q("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ", eh8Var, " substitution fails");
                return null;
            }
            map.put(eh8Var, objE);
        }
        return (eh8) objE;
    }

    public final Collection i(Collection collection) {
        if (this.c.a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((eh8) it.next()));
        }
        return linkedHashSet;
    }
}
