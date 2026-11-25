package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d310 {
    public final iu a;
    public final d310 b;
    public final String c;
    public final String d;
    public final ccj e;
    public final ccj f;
    public final Map g;

    /* JADX WARN: Multi-variable type inference failed */
    public d310(iu iuVar, d310 d310Var, List list, String str, String str2) {
        Map linkedHashMap;
        list.getClass();
        this.a = iuVar;
        this.b = d310Var;
        this.c = str;
        this.d = str2;
        b79 b79Var = (b79) iuVar.a;
        int i = 0;
        this.e = b79Var.a.c(new b310(this, 0 == true ? 1 : 0));
        this.f = b79Var.a.c(new b310(this, (byte) 1));
        if (list.isEmpty()) {
            linkedHashMap = aaa.b;
            linkedHashMap.getClass();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                umr umrVar = (umr) it.next();
                linkedHashMap.put(Integer.valueOf(umrVar.e), new c89(this.a, umrVar, i));
                i++;
            }
        }
        this.g = linkedHashMap;
    }

    public static vcw a(vcw vcwVar, vmh vmhVar) {
        zkh zkhVarI = z7j.I(vcwVar);
        zg1 annotations = vcwVar.getAnnotations();
        vmh vmhVarZ = d0f.Z(vcwVar);
        List listW = d0f.W(vcwVar);
        List listR = CollectionsKt.R(1, d0f.f0(vcwVar));
        ArrayList arrayList = new ArrayList(jz4.q(10, listR));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(((c410) it.next()).b());
        }
        return d0f.P(zkhVarI, annotations, vmhVarZ, listW, arrayList, vmhVar, true).h0(vcwVar.d0());
    }

    public static final ArrayList e(pmr pmrVar, d310 d310Var) {
        List list = pmrVar.e;
        list.getClass();
        List list2 = list;
        pmr pmrVarX = c8j.X(pmrVar, (p410) d310Var.a.d);
        Iterable iterableE = pmrVarX != null ? e(pmrVarX, d310Var) : null;
        if (iterableE == null) {
            iterableE = y9a.b;
        }
        return CollectionsKt.s0(list2, iterableE);
    }

    public static t210 f(List list, zg1 zg1Var) {
        t210 t210VarI;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((is8) it.next()).getClass();
            if (zg1Var.isEmpty()) {
                t210.c.getClass();
                t210VarI = t210.d;
            } else {
                z930 z930Var = t210.c;
                List listC = a.c(new ch1(zg1Var));
                z930Var.getClass();
                t210VarI = z930.i(listC);
            }
            arrayList.add(t210VarI);
        }
        ArrayList arrayListR = jz4.r(arrayList);
        t210.c.getClass();
        return z930.i(arrayListR);
    }

    public static final x9l h(d310 d310Var, pmr pmrVar, int i) {
        iu iuVar = d310Var.a;
        jn4 jn4VarU = szr.u((dkl) iuVar.b, i);
        xo00 xo00VarO = zlv.o(vlv.e(pmrVar, new b310(d310Var, (byte) 2)), hbw.p);
        ArrayList arrayList = new ArrayList();
        Iterator it = xo00VarO.a.iterator();
        while (it.hasNext()) {
            arrayList.add(xo00VarO.b.invoke(it.next()));
        }
        int iF = zlv.f(vlv.e(jn4VarU, c310.b));
        while (arrayList.size() < iF) {
            arrayList.add(0);
        }
        return ((b79) iuVar.a).l.B(jn4VarU, arrayList);
    }

    public final List b() {
        return CollectionsKt.M0(this.g.values());
    }

    public final t310 c(int i) {
        t310 t310Var = (t310) this.g.get(Integer.valueOf(i));
        if (t310Var != null) {
            return t310Var;
        }
        d310 d310Var = this.b;
        if (d310Var != null) {
            return d310Var.c(i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0291  */
    /* JADX WARN: Code duplicated, block: B:106:0x029d  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:114:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:135:0x0319  */
    /* JADX WARN: Code duplicated, block: B:136:0x0325  */
    /* JADX WARN: Code duplicated, block: B:137:0x0328  */
    /* JADX WARN: Code duplicated, block: B:139:0x033a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0340  */
    /* JADX WARN: Code duplicated, block: B:142:0x0342  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Code duplicated, block: B:49:0x0165  */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:55:0x0192  */
    /* JADX WARN: Code duplicated, block: B:56:0x0199  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01af  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x0250  */
    /* JADX WARN: Code duplicated, block: B:95:0x0260  */
    /* JADX WARN: Code duplicated, block: B:97:0x026f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0273  */
    public final vcw d(pmr pmrVar, boolean z) {
        y210 y210VarD;
        do4 do4VarH;
        Object next;
        t210 t210VarF;
        ArrayList arrayList;
        int i;
        vcw vcwVar;
        List listM0;
        boolean zBooleanValue;
        boolean z2;
        vcw vcwVarZ;
        kt8 kt8VarG;
        int size;
        vcw vcwVarZ2;
        c410 c410Var;
        vmh vmhVarB;
        do4 do4VarC;
        evd evdVarG;
        vcw vcwVarA;
        int size2;
        vcw vcwVarH0;
        int i2;
        nmr nmrVar;
        t310 t310Var;
        mmr mmrVar;
        int i3;
        sc20 sc20Var;
        pmr pmrVarM0;
        Object d410Var;
        iu iuVar = this.a;
        p410 p410Var = (p410) iuVar.d;
        eh8 eh8Var = (eh8) iuVar.c;
        b79 b79Var = (b79) iuVar.a;
        pmrVar.getClass();
        if (pmrVar.p()) {
            if (szr.u((dkl) iuVar.b, pmrVar.j).c) {
                ((b79) iuVar.a).g.getClass();
            }
        } else if ((pmrVar.d & 128) == 128) {
            if (szr.u((dkl) iuVar.b, pmrVar.m).c) {
                ((b79) iuVar.a).g.getClass();
            }
        }
        if (!pmrVar.p()) {
            int i4 = pmrVar.d;
            if ((i4 & 32) == 32) {
                do4VarH = c(pmrVar.k);
                if (do4VarH == null) {
                    oua ouaVar = oua.a;
                    y210VarD = oua.d(mua.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(pmrVar.k), this.d);
                }
            } else if ((i4 & 64) == 64) {
                String string = ((dkl) iuVar.b).getString(pmrVar.l);
                Iterator it = b().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.f(((t310) next).getName().b(), string));
                t310 t310Var2 = (t310) next;
                if (t310Var2 == null) {
                    oua ouaVar2 = oua.a;
                    y210VarD = oua.d(mua.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, eh8Var.toString());
                } else {
                    do4VarH = t310Var2;
                }
            } else if ((i4 & 128) == 128) {
                do4VarH = (do4) this.f.invoke(Integer.valueOf(pmrVar.m));
                if (do4VarH == null) {
                    do4VarH = h(this, pmrVar, pmrVar.m);
                }
            } else {
                oua ouaVar3 = oua.a;
                y210VarD = oua.d(mua.UNKNOWN_TYPE, new String[0]);
            }
            boolean z3 = true;
            if (oua.f(y210VarD.C())) {
                oua ouaVar4 = oua.a;
                mua muaVar = mua.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {y210VarD.toString()};
                muaVar.getClass();
                return oua.e(muaVar, y9a.b, y210VarD, (String[]) Arrays.copyOf(strArr, 1));
            }
            c79 c79Var = new c79(b79Var.a, new x4w(this, pmrVar, (byte) 6));
            t210VarF = f(b79Var.r, c79Var);
            ArrayList arrayListE = e(pmrVar, this);
            arrayList = new ArrayList(jz4.q(10, arrayListE));
            i = 0;
            for (Object obj : arrayListE) {
                i2 = i + 1;
                if (i >= 0) {
                    iz4.p();
                    throw null;
                }
                nmrVar = (nmr) obj;
                List parameters = y210VarD.getParameters();
                parameters.getClass();
                t310Var = (t310) CollectionsKt.W(i, parameters);
                mmrVar = nmrVar.d;
                if (mmrVar == mmr.STAR) {
                    mmrVar.getClass();
                    i3 = jnr.d[mmrVar.ordinal()];
                    if (i3 != 1) {
                        sc20Var = sc20.IN_VARIANCE;
                    } else if (i3 != 2) {
                        sc20Var = sc20.OUT_VARIANCE;
                    } else {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                k530.a();
                                return null;
                            }
                            i1f.i(mmrVar, "Only IN, OUT and INV are supported. Actual argument: ");
                            return null;
                        }
                        sc20Var = sc20.INVARIANT;
                    }
                    pmrVarM0 = c8j.m0(nmrVar, p410Var);
                    if (pmrVarM0 == null) {
                        d410Var = new d410(oua.c(mua.NO_RECORDED_TYPE, nmrVar.toString()));
                    } else {
                        d410Var = new d410(g(pmrVarM0), sc20Var);
                    }
                } else if (t310Var == null) {
                    d410Var = new q2x(b79Var.b.d());
                } else {
                    d410Var = new r2x(t310Var);
                }
                arrayList.add(d410Var);
                i = i2;
            }
            vcwVar = null;
            listM0 = CollectionsKt.M0(arrayList);
            do4 do4VarC2 = y210VarD.C();
            if (z || !(do4VarC2 instanceof b89)) {
                zBooleanValue = m6d.a.d(pmrVar.r).booleanValue();
                z2 = pmrVar.f;
                if (zBooleanValue) {
                    size = y210VarD.getParameters().size() - listM0.size();
                    if (size == 0) {
                        vcwVarZ2 = isg.Z(t210VarF, y210VarD, listM0, z2);
                        if (d0f.s0(vcwVarZ2) && (c410Var = (c410) CollectionsKt.f0(d0f.f0(vcwVarZ2))) != null && (vmhVarB = c410Var.b()) != null) {
                            do4VarC = vmhVarB.c0().C();
                            if (do4VarC != null) {
                                evdVarG = y69.g(do4VarC);
                            } else {
                                evdVarG = null;
                            }
                            if (vmhVarB.R().size() == 1 || !(Intrinsics.f(evdVarG, k2x.g) || Intrinsics.f(evdVarG, e310.a))) {
                                vcwVar = vcwVarZ2;
                            } else {
                                vmh vmhVarB2 = ((c410) CollectionsKt.x0(vmhVarB.R())).b();
                                vmhVarB2.getClass();
                                cw3 cw3Var = eh8Var instanceof cw3 ? (cw3) eh8Var : null;
                                vcwVarA = Intrinsics.f(cw3Var != null ? y69.c(cw3Var) : null, jwx.a) ? a(vcwVarZ2, vmhVarB2) : a(vcwVarZ2, vmhVarB2);
                                vcwVar = vcwVarA;
                            }
                        }
                    } else if (size == 1 && (size2 = listM0.size() - 1) >= 0) {
                        y210 y210VarF = y210VarD.d().w(size2).f();
                        y210VarF.getClass();
                        vcwVarA = isg.Z(t210VarF, y210VarF, listM0, z2);
                        vcwVar = vcwVarA;
                    }
                    if (vcwVar == null) {
                        oua ouaVar5 = oua.a;
                        vcwVarZ = oua.e(mua.INCONSISTENT_SUSPEND_FUNCTION, listM0, y210VarD, new String[0]);
                    } else {
                        vcwVarZ = vcwVar;
                    }
                } else {
                    vcwVarZ = isg.Z(t210VarF, y210VarD, listM0, z2);
                    if (m6d.b.d(pmrVar.r).booleanValue()) {
                        kt8VarG = vs5.g(vcwVarZ, true);
                        if (kt8VarG == null) {
                            p7t.j(vcwVarZ, "null DefinitelyNotNullType for '");
                            return null;
                        }
                        vcwVarZ = kt8VarG;
                    }
                }
            } else {
                listM0.getClass();
                w5u w5uVar = new w5u((byte) 7);
                euw euwVarJ = p2j.J((b89) do4VarC2, listM0);
                t210.c.getClass();
                vcw vcwVarI = w5uVar.i(euwVarJ, t210.d);
                List list = b79Var.r;
                ArrayList arrayListQ0 = CollectionsKt.q0(c79Var, vcwVarI.getAnnotations());
                t210 t210VarF2 = f(list, arrayListQ0.isEmpty() ? ofj.d : new bh1(arrayListQ0, (byte) 0));
                if (!t410.e(vcwVarI) && !pmrVar.f) {
                    z3 = false;
                }
                vcwVarZ = vcwVarI.h0(z3).j0(t210VarF2);
            }
            pmr pmrVarZ = c8j.z(pmrVar, p410Var);
            return (pmrVarZ != null || (vcwVarH0 = isg.h0(vcwVarZ, d(pmrVarZ, false))) == null) ? vcwVarZ : vcwVarH0;
        }
        do4VarH = (do4) this.e.invoke(Integer.valueOf(pmrVar.j));
        if (do4VarH == null) {
            do4VarH = h(this, pmrVar, pmrVar.j);
        }
        y210VarD = do4VarH.f();
        y210VarD.getClass();
        boolean z4 = true;
        if (oua.f(y210VarD.C())) {
            oua ouaVar6 = oua.a;
            mua muaVar2 = mua.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {y210VarD.toString()};
            muaVar2.getClass();
            return oua.e(muaVar2, y9a.b, y210VarD, (String[]) Arrays.copyOf(strArr2, 1));
        }
        c79 c79Var2 = new c79(b79Var.a, new x4w(this, pmrVar, (byte) 6));
        t210VarF = f(b79Var.r, c79Var2);
        ArrayList arrayListE2 = e(pmrVar, this);
        arrayList = new ArrayList(jz4.q(10, arrayListE2));
        i = 0;
        while (r11.hasNext()) {
            i2 = i + 1;
            if (i >= 0) {
                iz4.p();
                throw null;
            }
            nmrVar = (nmr) obj;
            List parameters2 = y210VarD.getParameters();
            parameters2.getClass();
            t310Var = (t310) CollectionsKt.W(i, parameters2);
            mmrVar = nmrVar.d;
            if (mmrVar == mmr.STAR) {
                mmrVar.getClass();
                i3 = jnr.d[mmrVar.ordinal()];
                if (i3 != 1) {
                    sc20Var = sc20.IN_VARIANCE;
                } else if (i3 != 2) {
                    sc20Var = sc20.OUT_VARIANCE;
                } else {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            k530.a();
                            return null;
                        }
                        i1f.i(mmrVar, "Only IN, OUT and INV are supported. Actual argument: ");
                        return null;
                    }
                    sc20Var = sc20.INVARIANT;
                }
                pmrVarM0 = c8j.m0(nmrVar, p410Var);
                if (pmrVarM0 == null) {
                    d410Var = new d410(oua.c(mua.NO_RECORDED_TYPE, nmrVar.toString()));
                } else {
                    d410Var = new d410(g(pmrVarM0), sc20Var);
                }
            } else if (t310Var == null) {
                d410Var = new q2x(b79Var.b.d());
            } else {
                d410Var = new r2x(t310Var);
            }
            arrayList.add(d410Var);
            i = i2;
        }
        vcwVar = null;
        listM0 = CollectionsKt.M0(arrayList);
        do4 do4VarC3 = y210VarD.C();
        if (z) {
            zBooleanValue = m6d.a.d(pmrVar.r).booleanValue();
            z2 = pmrVar.f;
            if (zBooleanValue) {
                size = y210VarD.getParameters().size() - listM0.size();
                if (size == 0) {
                    vcwVarZ2 = isg.Z(t210VarF, y210VarD, listM0, z2);
                    if (d0f.s0(vcwVarZ2)) {
                        do4VarC = vmhVarB.c0().C();
                        if (do4VarC != null) {
                            evdVarG = y69.g(do4VarC);
                        } else {
                            evdVarG = null;
                        }
                        if (vmhVarB.R().size() == 1) {
                        }
                        vcwVar = vcwVarZ2;
                    }
                } else if (size == 1) {
                    y210 y210VarF2 = y210VarD.d().w(size2).f();
                    y210VarF2.getClass();
                    vcwVarA = isg.Z(t210VarF, y210VarF2, listM0, z2);
                    vcwVar = vcwVarA;
                }
                if (vcwVar == null) {
                    oua ouaVar7 = oua.a;
                    vcwVarZ = oua.e(mua.INCONSISTENT_SUSPEND_FUNCTION, listM0, y210VarD, new String[0]);
                } else {
                    vcwVarZ = vcwVar;
                }
            } else {
                vcwVarZ = isg.Z(t210VarF, y210VarD, listM0, z2);
                if (m6d.b.d(pmrVar.r).booleanValue()) {
                    kt8VarG = vs5.g(vcwVarZ, true);
                    if (kt8VarG == null) {
                        p7t.j(vcwVarZ, "null DefinitelyNotNullType for '");
                        return null;
                    }
                    vcwVarZ = kt8VarG;
                }
            }
        } else {
            zBooleanValue = m6d.a.d(pmrVar.r).booleanValue();
            z2 = pmrVar.f;
            if (zBooleanValue) {
                size = y210VarD.getParameters().size() - listM0.size();
                if (size == 0) {
                    vcwVarZ2 = isg.Z(t210VarF, y210VarD, listM0, z2);
                    if (d0f.s0(vcwVarZ2)) {
                        do4VarC = vmhVarB.c0().C();
                        if (do4VarC != null) {
                            evdVarG = y69.g(do4VarC);
                        } else {
                            evdVarG = null;
                        }
                        if (vmhVarB.R().size() == 1) {
                        }
                        vcwVar = vcwVarZ2;
                    }
                } else if (size == 1) {
                    y210 y210VarF3 = y210VarD.d().w(size2).f();
                    y210VarF3.getClass();
                    vcwVarA = isg.Z(t210VarF, y210VarF3, listM0, z2);
                    vcwVar = vcwVarA;
                }
                if (vcwVar == null) {
                    oua ouaVar8 = oua.a;
                    vcwVarZ = oua.e(mua.INCONSISTENT_SUSPEND_FUNCTION, listM0, y210VarD, new String[0]);
                } else {
                    vcwVarZ = vcwVar;
                }
            } else {
                vcwVarZ = isg.Z(t210VarF, y210VarD, listM0, z2);
                if (m6d.b.d(pmrVar.r).booleanValue()) {
                    kt8VarG = vs5.g(vcwVarZ, true);
                    if (kt8VarG == null) {
                        p7t.j(vcwVarZ, "null DefinitelyNotNullType for '");
                        return null;
                    }
                    vcwVarZ = kt8VarG;
                }
            }
        }
        pmr pmrVarZ2 = c8j.z(pmrVar, p410Var);
        if (pmrVarZ2 != null) {
        }
    }

    public final vmh g(pmr pmrVar) {
        pmrVar.getClass();
        if ((pmrVar.d & 2) != 2) {
            return d(pmrVar, true);
        }
        iu iuVar = this.a;
        String string = ((dkl) iuVar.b).getString(pmrVar.g);
        vcw vcwVarD = d(pmrVar, true);
        pmr pmrVarJ = c8j.J(pmrVar, (p410) iuVar.d);
        pmrVarJ.getClass();
        return ((b79) iuVar.a).j.i(pmrVar, string, vcwVarD, d(pmrVarJ, true));
    }

    public final String toString() {
        d310 d310Var = this.b;
        return this.c.concat(d310Var == null ? "" : ". Child of ".concat(d310Var.c));
    }
}
