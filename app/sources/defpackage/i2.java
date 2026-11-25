package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i2 implements gt5, w0l {
    public final ecw b;

    public i2(ns5 ns5Var) {
        this.b = (ecw) ns5Var;
    }

    public static ArrayList H(List list, i2 i2Var, i2 i2Var2) {
        int i = 0;
        while (i < list.size() && list.get(i) != i2Var) {
            i++;
        }
        if (i == list.size()) {
            p7t.k("tried to replace ", i2Var, " which is not in ", list);
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        if (i2Var2 != null) {
            arrayList.set(i, i2Var2);
        } else {
            arrayList.remove(i);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static boolean v(List list, i2 i2Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((i2) it.next()) == i2Var) {
                return true;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            w0l w0lVar = (i2) it2.next();
            if ((w0lVar instanceof ia6) && ((ia6) w0lVar).n(i2Var)) {
                return true;
            }
        }
        return false;
    }

    public i2 A(e2 e2Var) {
        I();
        List listSingletonList = Collections.singletonList(this);
        I();
        if (!(this instanceof e2)) {
            return z(listSingletonList, e2Var);
        }
        yll.n("Objects must reimplement mergedWithObject", null);
        return null;
    }

    public i2 B(nc10 nc10Var) {
        I();
        return C(Collections.singletonList(this), nc10Var);
    }

    public final i2 C(Collection collection, nc10 nc10Var) {
        I();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collection);
        arrayList.addAll(nc10Var.r());
        return u(e2.S(arrayList), arrayList);
    }

    public i2 D(ecw ecwVar) {
        return new ks5(ecwVar);
    }

    public void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        sb.append(d().toString());
    }

    public void G(StringBuilder sb, int i, boolean z, String str, us5 us5Var) {
        if (str != null) {
            sb.append(rr5.d(str));
            sb.append(ServerSentEventKt.COLON);
        }
        F(sb, i, z, us5Var);
    }

    public final void I() {
        if (x()) {
            yll.n("method should not have been called with ignoresFallbacks=true ".concat(getClass().getSimpleName()), null);
        }
    }

    public s9t J() {
        return s9t.RESOLVED;
    }

    public l9t K(o8t o8tVar, r9t r9tVar) {
        return new l9t(o8tVar, this);
    }

    public String M() {
        return null;
    }

    /* JADX INFO: renamed from: N */
    public i2 f(wr5 wr5Var) {
        if (x()) {
            return this;
        }
        gt5 gt5VarQ = ((w0l) wr5Var).q();
        if (gt5VarQ instanceof nc10) {
            return B((nc10) gt5VarQ);
        }
        return gt5VarQ instanceof e2 ? A((e2) gt5VarQ) : y((i2) gt5VarQ);
    }

    public i2 O() {
        if (x()) {
            return this;
        }
        gww.k(this, "value class doesn't implement forced fallback-ignoring ");
        return null;
    }

    public i2 P(ecw ecwVar) {
        return this.b == ecwVar ? this : D(ecwVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gt5)) {
            return false;
        }
        gt5 gt5Var = (gt5) obj;
        return t(gt5Var) && l() == gt5Var.l() && rr5.a(d(), gt5Var.d());
    }

    public int hashCode() {
        Object objD = d();
        if (objD == null) {
            return 0;
        }
        return objD.hashCode();
    }

    public boolean t(gt5 gt5Var) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        G(sb, 0, true, null, new us5((byte) 0, 0 == true ? 1 : 0));
        return getClass().getSimpleName() + "(" + sb.toString() + ")";
    }

    public i2 u(ns5 ns5Var, ArrayList arrayList) {
        return new vq5(ns5Var, arrayList);
    }

    public boolean x() {
        return J() == s9t.RESOLVED;
    }

    public i2 y(i2 i2Var) {
        I();
        return z(Collections.singletonList(this), i2Var);
    }

    public final i2 z(Collection collection, i2 i2Var) {
        I();
        if (J() == s9t.RESOLVED) {
            return O();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(collection);
        arrayList.add(i2Var);
        return u(e2.S(arrayList), arrayList);
    }

    @Override // defpackage.w0l
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public i2 q() {
        return this;
    }

    public i2 E(nqp nqpVar) {
        return this;
    }
}
