package defpackage;

import com.typesafe.config.ConfigException;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vq5 extends i2 implements nc10, f3t {
    public final ArrayList c;

    public vq5(ns5 ns5Var, ArrayList arrayList) {
        super(ns5Var);
        this.c = arrayList;
        if (arrayList.isEmpty()) {
            yll.n("creating empty delayed merge value", null);
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            if ((i2Var instanceof vq5) || (i2Var instanceof wq5)) {
                yll.n("placed nested DelayedMerge in a ConfigDelayedMerge, should have consolidated stack", null);
                throw null;
            }
        }
    }

    public static i2 Q(o8t o8tVar, List list, int i) {
        List<i2> listSubList = list.subList(i, list.size());
        i2 i2Var = null;
        if (listSubList.isEmpty()) {
            if (qr5.g()) {
                qr5.d(o8tVar.a(), "Nothing else in the merge stack, replacing with null");
            }
            return null;
        }
        for (i2 i2VarF : listSubList) {
            if (i2Var != null) {
                i2VarF = i2Var.f(i2VarF);
            }
            i2Var = i2VarF;
        }
        return i2Var;
    }

    public static void R(List list, StringBuilder sb, int i, boolean z, String str, us5 us5Var) {
        ArrayList<i2> arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.reverse(arrayList);
        for (i2 i2Var : arrayList) {
            if (str != null) {
                sb.append(rr5.d(str));
                sb.append(ServerSentEventKt.COLON);
            }
            i2Var.F(sb, i, z, us5Var);
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x013f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static l9t S(f3t f3tVar, List list, o8t o8tVar, r9t r9tVar) {
        boolean z;
        r9t r9tVarD;
        boolean z2 = true;
        if (qr5.g()) {
            qr5.d(o8tVar.a(), "delayed merge stack has " + list.size() + " items:");
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                i2 i2Var = (i2) it.next();
                qr5.d(o8tVar.a() + 1, i + ": " + i2Var);
                i++;
            }
        }
        Iterator it2 = list.iterator();
        o8t o8tVar2 = o8tVar;
        i2 i2VarF = null;
        int i2 = 0;
        while (it2.hasNext()) {
            i2 i2Var2 = (i2) it2.next();
            if (i2Var2 instanceof f3t) {
                gww.k(f3tVar, "A delayed merge should not contain another one: ");
                return null;
            }
            if (i2Var2 instanceof nc10) {
                i2 i2VarK = f3tVar.k(o8tVar, i2 + 1);
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "remainder portion: " + i2VarK);
                }
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "building sourceForEnd");
                }
                i2 i2Var3 = (i2) f3tVar;
                i2 i2Var4 = r9tVar.a;
                dgn dgnVar = r9tVar.b;
                z = z2;
                if (qr5.g()) {
                    qr5.e("replaceWithinCurrentParent old " + i2Var3 + "@" + System.identityHashCode(i2Var3) + " replacement " + i2VarK + "@" + System.identityHashCode(i2Var3) + " in " + r9tVar);
                }
                if (i2Var3 == i2VarK) {
                    r9tVarD = r9tVar;
                } else if (dgnVar != null) {
                    ia6 ia6Var = (ia6) dgnVar.c;
                    Object objP = ia6Var.p(i2Var3, i2VarK);
                    Object obj = objP != null ? (ia6) objP : null;
                    if (qr5.g()) {
                        qr5.e("replaceCurrentParent old " + ia6Var + "@" + System.identityHashCode(ia6Var) + " replacement " + obj + "@" + System.identityHashCode(ia6Var) + " in " + r9tVar);
                    }
                    if (ia6Var == obj) {
                        r9tVarD = r9tVar;
                    } else {
                        dgn dgnVarE = r9t.e(dgnVar, ia6Var, (i2) obj);
                        if (qr5.g()) {
                            qr5.e("replaced " + ia6Var + " with " + obj + " in " + r9tVar);
                            StringBuilder sb = new StringBuilder("path was: ");
                            sb.append(dgnVar);
                            sb.append(" is now ");
                            sb.append(dgnVarE);
                            qr5.e(sb.toString());
                        }
                        if (dgnVarE != null) {
                            dgn dgnVar2 = dgnVarE;
                            while (true) {
                                dgn dgnVar3 = (dgn) dgnVar2.d;
                                if (dgnVar3 == null) {
                                    break;
                                }
                                dgnVar2 = dgnVar3;
                            }
                            r9tVarD = new r9t((e2) dgnVar2.c, dgnVarE);
                        } else {
                            r9tVarD = new r9t(ccw.g);
                        }
                    }
                } else {
                    if (i2Var3 != i2Var4 || !(i2VarK instanceof ia6)) {
                        throw new ConfigException.BugOrBroken("replace in parent not possible " + i2Var3 + " with " + i2VarK + " in " + r9tVar, null);
                    }
                    ia6 ia6Var2 = (ia6) i2VarK;
                    r9tVarD = new r9t(ia6Var2 instanceof e2 ? (e2) ia6Var2 : ccw.g);
                }
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "  sourceForEnd before reset parents but after replace: " + r9tVarD);
                }
                if (r9tVarD.b != null) {
                    r9tVarD = new r9t(r9tVarD.a);
                }
            } else {
                it2 = it2;
                z = z2;
                if (qr5.g()) {
                    qr5.d(o8tVar2.a(), "will resolve end against the original source with parent pushed");
                }
                r9tVarD = r9tVar.d(f3tVar);
            }
            if (qr5.g()) {
                qr5.d(o8tVar2.a(), "sourceForEnd      =" + r9tVarD);
            }
            if (qr5.g()) {
                int iA = o8tVar2.a();
                StringBuilder sb2 = new StringBuilder("Resolving highest-priority item in delayed merge ");
                sb2.append(i2Var2);
                sb2.append(" against ");
                sb2.append(r9tVarD);
                sb2.append(" endWasRemoved=");
                sb2.append(r9tVar != r9tVarD ? z : false);
                qr5.d(iA, sb2.toString());
            }
            l9t l9tVarC = o8tVar2.c(i2Var2, r9tVarD);
            i2 i2Var5 = l9tVarC.b;
            o8tVar2 = l9tVarC.a;
            if (i2Var5 != null) {
                if (i2VarF == null) {
                    i2VarF = i2Var5;
                } else {
                    if (qr5.g()) {
                        qr5.d(o8tVar2.a() + 1, "merging " + i2VarF + " with fallback " + i2Var5);
                    }
                    i2VarF = i2VarF.f(i2Var5);
                }
            }
            i2++;
            if (qr5.g()) {
                qr5.d(o8tVar2.a(), "stack merged, yielding: " + i2VarF);
            }
            z2 = z;
            it2 = it2;
        }
        return new l9t(o8tVar2, i2VarF);
    }

    public static boolean T(List list) {
        return ((i2) list.get(list.size() - 1)).x();
    }

    @Override // defpackage.i2
    public final i2 A(e2 e2Var) {
        I();
        return (vq5) z(this.c, e2Var);
    }

    @Override // defpackage.i2
    public final i2 B(nc10 nc10Var) {
        return (vq5) C(this.c, nc10Var);
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new vq5(ecwVar, this.c);
    }

    @Override // defpackage.i2
    /* JADX INFO: renamed from: E */
    public final i2 V(nqp nqpVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((i2) it.next()).V(nqpVar));
        }
        return new vq5(this.b, arrayList);
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        R(this.c, sb, i, z, null, us5Var);
    }

    @Override // defpackage.i2
    public final void G(StringBuilder sb, int i, boolean z, String str, us5 us5Var) {
        R(this.c, sb, i, z, str, us5Var);
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.UNRESOLVED;
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) {
        return S(this, this.c, o8tVar, r9tVar);
    }

    @Override // defpackage.gt5
    public final Object d() {
        throw new ConfigException.NotResolved("called unwrapped() on value with unresolved substitutions, need to Config#resolve() first, see API docs", null);
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (!(obj instanceof vq5)) {
            return false;
        }
        Object obj2 = ((vq5) obj).c;
        ArrayList arrayList = this.c;
        return arrayList == obj2 || arrayList.equals(obj2);
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.f3t
    public final i2 k(o8t o8tVar, int i) {
        return Q(o8tVar, this.c, i);
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        throw new ConfigException.NotResolved("called valueType() on value with unresolved substitutions, need to Config#resolve() first, see API docs", null);
    }

    @Override // defpackage.ia6
    public final boolean n(i2 i2Var) {
        return i2.v(this.c, i2Var);
    }

    @Override // defpackage.ia6
    public final i2 p(i2 i2Var, i2 i2Var2) {
        ArrayList arrayListH = i2.H(this.c, i2Var, i2Var2);
        if (arrayListH == null) {
            return null;
        }
        return new vq5(this.b, arrayListH);
    }

    @Override // defpackage.nc10
    public final Collection r() {
        return this.c;
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof vq5;
    }

    @Override // defpackage.i2
    public final boolean x() {
        return T(this.c);
    }

    @Override // defpackage.i2
    public final i2 y(i2 i2Var) {
        return (vq5) z(this.c, i2Var);
    }
}
