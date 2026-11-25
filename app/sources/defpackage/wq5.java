package defpackage;

import com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wq5 extends e2 implements nc10, f3t {
    public final List d;

    public wq5(ns5 ns5Var, List list) {
        super(ns5Var);
        this.d = list;
        if (list.isEmpty()) {
            yll.n("creating empty delayed merge object", null);
            throw null;
        }
        if (!(list.get(0) instanceof e2)) {
            yll.n("created a delayed merge object not guaranteed to be an object", null);
            throw null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            if ((i2Var instanceof vq5) || (i2Var instanceof wq5)) {
                yll.n("placed nested DelayedMerge in a ConfigDelayedMergeObject, should have consolidated stack", null);
                throw null;
            }
        }
    }

    public static ConfigException.NotResolved Z() {
        return new ConfigException.NotResolved("need to Config#resolve() before using this object, see the API docs for Config#resolve()", null);
    }

    @Override // defpackage.i2
    public final i2 A(e2 e2Var) {
        I();
        return (wq5) z(this.d, e2Var);
    }

    @Override // defpackage.i2
    public final i2 B(nc10 nc10Var) {
        I();
        return (wq5) C(this.d, nc10Var);
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        G(sb, i, z, null, us5Var);
    }

    @Override // defpackage.i2
    public final void G(StringBuilder sb, int i, boolean z, String str, us5 us5Var) {
        vq5.R(this.d, sb, i, z, str, us5Var);
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.UNRESOLVED;
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) {
        l9t l9tVarS = vq5.S(this, this.d, o8tVar, r9tVar);
        i2 i2Var = l9tVarS.b;
        if (i2Var instanceof e2) {
            return l9tVarS;
        }
        gww.k(i2Var, "Expecting a resolve result to be an object, but it was ");
        return null;
    }

    @Override // defpackage.e2, defpackage.i2
    /* JADX INFO: renamed from: N */
    public final i2 f(wr5 wr5Var) {
        return (wq5) super.N(wr5Var);
    }

    @Override // defpackage.e2
    public final i2 Q(String str) {
        for (i2 i2Var : this.d) {
            if (!(i2Var instanceof e2)) {
                if (i2Var instanceof nc10) {
                    StringBuilder sbU = u.u("Key '", str, "' is not available at '");
                    sbU.append(this.b.b());
                    sbU.append("' because value at '");
                    sbU.append(i2Var.b.b());
                    sbU.append("' has not been resolved and may turn out to contain or hide '");
                    sbU.append(str);
                    sbU.append("'. Be sure to Config#resolve() before using a config object.");
                    throw new ConfigException.NotResolved(sbU.toString(), null);
                }
                if (i2Var.J() == s9t.UNRESOLVED) {
                    if (!(i2Var instanceof ur5)) {
                        gww.k(i2Var, "Expecting a list here, not ");
                        return null;
                    }
                } else if (!i2Var.x()) {
                    yll.n("resolved non-object should ignore fallbacks", null);
                    return null;
                }
                return null;
            }
            i2 i2VarQ = ((e2) i2Var).Q(str);
            if (i2VarQ != null) {
                if (i2VarQ.x()) {
                    return i2VarQ;
                }
            } else if (i2Var instanceof nc10) {
                yll.n("should not be reached: unmergeable object returned null value", null);
                return null;
            }
        }
        yll.n("Delayed merge stack does not contain any unmergeable values", null);
        return null;
    }

    @Override // defpackage.e2
    public final e2 T(s9t s9tVar, ecw ecwVar) {
        if (s9tVar == s9t.UNRESOLVED) {
            return new wq5(ecwVar, this.d);
        }
        yll.n("attempt to create resolved ConfigDelayedMergeObject", null);
        return null;
    }

    @Override // defpackage.e2
    /* JADX INFO: renamed from: X */
    public final e2 N(wr5 wr5Var) {
        return (wq5) super.N(wr5Var);
    }

    @Override // defpackage.e2
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final wq5 V(nqp nqpVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            arrayList.add(((i2) it.next()).V(nqpVar));
        }
        return new wq5(this.b, arrayList);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        throw Z();
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        throw Z();
    }

    @Override // defpackage.gt5
    public final Object d() {
        throw Z();
    }

    @Override // java.util.Map
    public final Set entrySet() {
        throw Z();
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (!(obj instanceof wq5)) {
            return false;
        }
        Object obj2 = ((wq5) obj).d;
        List list = this.d;
        return list == obj2 || list.equals(obj2);
    }

    @Override // defpackage.e2, defpackage.ms5
    public final ms5 f(ms5 ms5Var) {
        return (wq5) super.N(ms5Var);
    }

    @Override // defpackage.e2, java.util.Map
    public final Object get(Object obj) {
        throw Z();
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        throw Z();
    }

    @Override // defpackage.f3t
    public final i2 k(o8t o8tVar, int i) {
        return vq5.Q(o8tVar, this.d, i);
    }

    @Override // java.util.Map
    public final Set keySet() {
        throw Z();
    }

    @Override // defpackage.ia6
    public final boolean n(i2 i2Var) {
        return i2.v(this.d, i2Var);
    }

    @Override // defpackage.ia6
    public final i2 p(i2 i2Var, i2 i2Var2) {
        ArrayList arrayListH = i2.H(this.d, i2Var, i2Var2);
        if (arrayListH == null) {
            return null;
        }
        return new wq5(this.b, arrayListH);
    }

    @Override // defpackage.nc10
    public final Collection r() {
        return this.d;
    }

    @Override // java.util.Map
    public final int size() {
        throw Z();
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof wq5;
    }

    @Override // java.util.Map
    public final Collection values() {
        throw Z();
    }

    @Override // defpackage.i2
    public final boolean x() {
        return vq5.T(this.d);
    }

    @Override // defpackage.i2
    public final i2 y(i2 i2Var) {
        I();
        return (wq5) z(this.d, i2Var);
    }

    @Override // defpackage.gt5
    public final Map d() {
        throw Z();
    }
}
