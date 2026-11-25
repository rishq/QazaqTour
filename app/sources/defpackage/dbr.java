package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dbr extends iyi {
    public yel c;
    public tb20 d;
    public h1d e;
    public final xgj g;
    public tgh a = new tgh(3, 2);
    public id20 b = new id20(3, new double[]{0.0d, 0.0d, 0.0d});
    public final ArrayList f = new ArrayList();

    public dbr() {
        vcj vcjVar = vcj.Smoother;
        vcjVar.getClass();
        xgj xgjVar = scj.b;
        this.g = (xgjVar == null ? xgj.c : xgjVar).c(vcjVar.getTag());
    }

    public static kd20 V(int i, tgh tghVar, xar xarVar) {
        kd20 kd20Var = tghVar.d;
        IntRange intRangeL = ixr.l(0, 3);
        ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
        Iterator it = intRangeL.iterator();
        while (((oug) it).d) {
            arrayList.add(Double.valueOf(kd20Var.l(((xarVar.a + 1) * ((hug) it).nextInt()) + i)));
        }
        double[] dArrI0 = CollectionsKt.I0(arrayList);
        return new kd20(dArrI0.length, dArrI0);
    }

    public final ArrayList T(id20 id20Var, id20 id20Var2, int i) {
        id20 id20VarG = id20Var.g(Double.valueOf(0.057d));
        List listJ = iz4.j(id20Var2.l(0) < 0.5d ? yar.Decreasing : yar.Bell, id20Var2.l(1) < 0.5d ? yar.Decreasing : yar.Bell, id20Var2.l(2) < 0.5d ? yar.Decreasing : yar.Bell);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(id20Var2.u(new nw2(id20Var, listJ, i2, i, id20VarG)));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to calculate best type for var: r9v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v25 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v27 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: double
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final defpackage.cbr U(defpackage.l6e r33) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dbr.U(l6e):cbr");
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0255  */
    public final void W(l6e l6eVar, ArrayList arrayList) {
        id20 id20Var;
        id20 id20Var2;
        id20 id20Var3;
        qbv qbvVar;
        vyq vyqVar;
        dbr dbrVar = this;
        l6e l6eVar2 = l6eVar;
        tgh tghVar = l6eVar2.a;
        qut qutVar = l6eVar2.g;
        xar xarVar = l6eVar2.b;
        int i = xarVar.a;
        tgh tghVar2 = dbrVar.a;
        tghVar.c.a(tghVar2.c);
        tghVar.d.a(tghVar2.d);
        tghVar.e.a(tghVar2.e);
        tghVar.f.a(tghVar2.f);
        tghVar.g.a(tghVar2.g);
        tghVar.h.a(tghVar2.h);
        tghVar.i.a(tghVar2.i);
        tghVar.j.a(tghVar2.j);
        tghVar.k.a(tghVar2.k);
        tghVar.l.a(tghVar2.l);
        tghVar.m.a(tghVar2.m);
        tghVar.n.a(tghVar2.n);
        tghVar.o.a(tghVar2.o);
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        double d = 0.0d;
        for (Object obj : l6eVar2.e) {
            int i3 = i2 + 1;
            Double dValueOf = null;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            pzc pzcVar = (pzc) obj;
            pzc pzcVar2 = (pzc) CollectionsKt.f0(arrayList2);
            if (pzcVar2 == null || (vyqVar = pzcVar2.f) == null) {
                vyq vyqVar2 = l6eVar2.f.f;
                id20Var = vyqVar2 != null ? vyqVar2.a : new id20(3, new double[]{0.0d, 0.0d, 0.0d});
            } else {
                id20Var = vyqVar.a;
            }
            if (arrayList == 0 || (id20Var2 = (id20) arrayList.get(i2)) == null) {
                id20Var2 = new id20(0.0d, 0.0d, 0.0d);
            }
            double d2 = pzcVar.c;
            id20 id20Var4 = pzcVar.b;
            nh60.m(i, d2, id20Var2).a(dbrVar.a.h);
            if (d2 != d) {
                dbrVar.a.g.f(si3.J(bjh.Velocity, d2).c);
                d = d2;
            }
            dbrVar.a.a();
            dbrVar.a.b(id20Var4);
            id20 id20VarC0 = szi.c0(V(0, dbrVar.a, xarVar));
            id20 id20VarC1 = szi.c0(V(1, dbrVar.a, xarVar));
            imk imkVar = dbrVar.a.f;
            IntRange intRangeL = ixr.l(0, 3);
            ArrayList arrayList3 = arrayList2;
            xar xarVar2 = xarVar;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
            Iterator it = intRangeL.iterator();
            while (((oug) it).d) {
                arrayList4.add(Integer.valueOf((i + 1) * ((hug) it).nextInt()));
            }
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                arrayList5.add(Double.valueOf(imkVar.b(iIntValue, iIntValue)));
            }
            double[] dArrI0 = CollectionsKt.I0(arrayList5);
            id20 id20VarC2 = szi.c0(new kd20(dArrI0.length, dArrI0));
            id20 id20VarV = id20Var4.v(id20VarC0);
            id20 id20VarV2 = id20VarC0.v(id20Var);
            Double dValueOf2 = pzcVar.e;
            if (dValueOf2 == null) {
                jh00 jh00Var = new jh00(nh60.q(id20Var4));
                tb20 tb20Var = dbrVar.d;
                ArrayList arrayListD = tb20Var != null ? uf30.D(tb20Var, jh00Var) : null;
                if (arrayListD == null || arrayListD.isEmpty()) {
                    dValueOf2 = null;
                } else {
                    Iterator it3 = arrayListD.iterator();
                    double dMin = Double.POSITIVE_INFINITY;
                    while (it3.hasNext()) {
                        dMin = Math.min(dMin, ((va00) it3.next()).a.b(jh00Var.a));
                    }
                    dValueOf2 = Double.valueOf(dMin);
                }
                pzcVar.e = dValueOf2;
            }
            double dDoubleValue = dValueOf2 != null ? dValueOf2.doubleValue() : Double.POSITIVE_INFINITY;
            double d3 = qutVar.a;
            double d4 = qutVar.b;
            boolean z = Math.abs(dDoubleValue) <= Double.MAX_VALUE && dDoubleValue < (((d4 > 0.0d ? 1 : (d4 == 0.0d ? 0 : -1)) == 0 ? 0.0d : Math.sqrt(d4)) + d3) * 4.0d;
            if (z) {
                vyq vyqVar3 = pzcVar.f;
                if (vyqVar3 == null || (qbvVar = vyqVar3.f) == null) {
                    jh00 jh00Var2 = new jh00(nh60.q(id20VarC0));
                    tb20 tb20Var2 = dbrVar.d;
                    ArrayList<va00> arrayListD2 = tb20Var2 != null ? uf30.D(tb20Var2, jh00Var2) : null;
                    if (arrayListD2 == null || arrayListD2.isEmpty()) {
                        id20Var3 = id20VarC0;
                        qbvVar = null;
                    } else {
                        qbv qbvVar2 = null;
                        double d5 = Double.POSITIVE_INFINITY;
                        for (va00 va00Var : arrayListD2) {
                            id20 id20Var5 = id20VarC0;
                            double dB = va00Var.a.b(jh00Var2.a);
                            if (dB < d5) {
                                qbvVar2 = va00Var.a;
                                d5 = dB;
                            }
                            id20VarC0 = id20Var5;
                        }
                        id20Var3 = id20VarC0;
                        qbvVar = qbvVar2;
                    }
                } else {
                    id20Var3 = id20VarC0;
                }
            } else {
                id20Var3 = id20VarC0;
                qbvVar = null;
            }
            if (z) {
                Double dValueOf3 = qbvVar != null ? Double.valueOf(qbvVar.b(nh60.q(id20Var3))) : null;
                if (dValueOf3 != null) {
                    double dDoubleValue2 = dValueOf3.doubleValue();
                    boolean z2 = nh60.q(id20VarV).m() > qutVar.a * 1.3d;
                    dValueOf = Double.valueOf(ixr.b(dDoubleValue2 / Math.max(0.1d, dDoubleValue), z2 ? 0.8d : 0.5d, z2 ? 1.5d : 2.0d));
                }
            }
            pzcVar.f = new vyq(id20Var3, id20VarC1, id20VarC2, id20VarV2, id20VarV, qbvVar, dValueOf);
            dbrVar = this;
            l6eVar2 = l6eVar;
            i2 = i3;
            arrayList2 = arrayList3;
            xarVar = xarVar2;
        }
    }
}
