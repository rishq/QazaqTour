package defpackage;

import com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sq5 extends i2 implements nc10, ia6 {
    public final List c;

    public sq5(ns5 ns5Var, List list) {
        super(ns5Var);
        this.c = list;
        if (list.size() < 2) {
            gww.k(this, "Created concatenation with less than 2 items: ");
            throw null;
        }
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            if (i2Var instanceof sq5) {
                gww.k(this, "ConfigConcatenation should never be nested: ");
                throw null;
            }
            if (i2Var instanceof nc10) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        gww.k(this, "Created concatenation without an unmergeable in it: ");
        throw null;
    }

    public static i2 Q(ArrayList arrayList) {
        List listR = R(arrayList);
        ArrayList arrayList2 = (ArrayList) listR;
        if (arrayList2.isEmpty()) {
            return null;
        }
        if (arrayList2.size() == 1) {
            return (i2) arrayList2.get(0);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((i2) it.next()).b);
        }
        return new sq5(ecw.c(arrayList3), listR);
    }

    public static List R(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return arrayList;
        }
        ArrayList<i2> arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            if (i2Var instanceof sq5) {
                arrayList2.addAll(((sq5) i2Var).c);
            } else {
                arrayList2.add(i2Var);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        for (i2 i2VarV : arrayList2) {
            if (arrayList3.isEmpty()) {
                arrayList3.add(i2VarV);
            } else {
                i2 acwVar = (i2) u.f(1, arrayList3);
                if ((acwVar instanceof ms5) && (i2VarV instanceof acw)) {
                    acwVar = zi3.V(acwVar, ht5.LIST);
                } else if ((acwVar instanceof acw) && (i2VarV instanceof ms5)) {
                    i2VarV = zi3.V(i2VarV, ht5.LIST);
                }
                boolean z = acwVar instanceof ms5;
                if (z && (i2VarV instanceof ms5)) {
                    acwVar = i2VarV.f(acwVar);
                } else {
                    boolean z2 = acwVar instanceof acw;
                    if (z2 && (i2VarV instanceof acw)) {
                        acw acwVar2 = (acw) acwVar;
                        acw acwVar3 = (acw) i2VarV;
                        ecw ecwVarD = ecw.d(acwVar2.b, acwVar3.b);
                        List list = acwVar2.c;
                        int size = list.size();
                        List list2 = acwVar3.c;
                        ArrayList arrayList4 = new ArrayList(list2.size() + size);
                        arrayList4.addAll(list);
                        arrayList4.addAll(list2);
                        acwVar = new acw(ecwVarD, arrayList4, s9t.b(arrayList4));
                    } else if ((!z2 && !z) || !(i2VarV instanceof dt5) || (((dt5) i2VarV) instanceof bt5)) {
                        bt5 bt5Var = null;
                        if ((acwVar instanceof sq5) || (i2VarV instanceof sq5)) {
                            yll.n("unflattened ConfigConcatenation", null);
                            return null;
                        }
                        if (!(acwVar instanceof nc10) && !(i2VarV instanceof nc10)) {
                            String strM = acwVar.M();
                            ecw ecwVar = acwVar.b;
                            String strM2 = i2VarV.M();
                            if (strM == null || strM2 == null) {
                                throw new ConfigException.WrongType(ecwVar, "Cannot concatenate object or list with a non-object-or-list, " + acwVar + " and " + i2VarV + " are not compatible", null);
                            }
                            bt5Var = new bt5(ecw.d(ecwVar, i2VarV.b), strM.concat(strM2));
                        }
                        acwVar = bt5Var;
                    }
                }
                if (acwVar == null) {
                    arrayList3.add(i2VarV);
                } else {
                    arrayList3.remove(arrayList3.size() - 1);
                    arrayList3.add(acwVar);
                }
            }
        }
        return arrayList3;
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new sq5(ecwVar, this.c);
    }

    @Override // defpackage.i2
    /* JADX INFO: renamed from: E */
    public final i2 V(nqp nqpVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((i2) it.next()).V(nqpVar));
        }
        return new sq5(this.b, arrayList);
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((i2) it.next()).F(sb, i, z, us5Var);
        }
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.UNRESOLVED;
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) {
        boolean zG = qr5.g();
        List<i2> list = this.c;
        if (zG) {
            int iA = o8tVar.a();
            int i = iA + 2;
            qr5.d(iA + 1, "concatenation has " + list.size() + " pieces:");
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                qr5.d(i, i2 + ": " + ((i2) it.next()));
                i2++;
            }
        }
        ArrayList arrayList = new ArrayList(list.size());
        o8t o8tVarD = o8tVar;
        for (i2 i2Var : list) {
            nqp nqpVar = o8tVarD.c;
            l9t l9tVarC = o8tVarD.d(null).c(i2Var, r9tVar);
            i2 i2Var2 = l9tVarC.b;
            o8tVarD = l9tVarC.a.d(nqpVar);
            if (qr5.g()) {
                qr5.d(o8tVar.a(), "resolved concat piece to " + i2Var2);
            }
            if (i2Var2 != null) {
                arrayList.add(i2Var2);
            }
        }
        List listR = R(arrayList);
        ArrayList arrayList2 = (ArrayList) listR;
        if (arrayList2.size() > 1) {
            o8tVar.b.getClass();
        }
        if (arrayList2.isEmpty()) {
            return new l9t(o8tVarD, null);
        }
        if (arrayList2.size() == 1) {
            return new l9t(o8tVarD, (i2) arrayList2.get(0));
        }
        gww.k(listR, "Bug in the library; resolved list was joined to too many values: ");
        return null;
    }

    @Override // defpackage.gt5
    public final Object d() {
        throw new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this, null);
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof sq5) {
            return this.c.equals(((sq5) obj).c);
        }
        return false;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        throw new ConfigException.NotResolved("need to Config#resolve(), see the API docs for Config#resolve(); substitution not resolved: " + this, null);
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
        return new sq5(this.b, arrayListH);
    }

    @Override // defpackage.nc10
    public final Collection r() {
        return Collections.singleton(this);
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof sq5;
    }

    @Override // defpackage.i2
    public final boolean x() {
        return false;
    }
}
