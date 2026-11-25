package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cuk {
    public final iu a;
    public final fzq b;

    public cuk(iu iuVar) {
        this.a = iuVar;
        b79 b79Var = (b79) iuVar.a;
        this.b = new fzq(b79Var.b, b79Var.l);
    }

    public final b1 a(eh8 eh8Var) {
        if (eh8Var instanceof nro) {
            evd evdVar = ((oro) ((nro) eh8Var)).g;
            iu iuVar = this.a;
            return new fnr(evdVar, (dkl) iuVar.b, (p410) iuVar.d, (p79) iuVar.g);
        }
        if (eh8Var instanceof n79) {
            return ((n79) eh8Var).v;
        }
        return null;
    }

    public final ArrayList b(List list, List list2, s4 s4Var, cf1 cf1Var) {
        cuk cukVar = this;
        iu iuVar = cukVar.a;
        eh8 eh8Var = (eh8) iuVar.c;
        eh8Var.getClass();
        cw3 cw3Var = (cw3) eh8Var;
        eh8 eh8VarH = cw3Var.h();
        eh8VarH.getClass();
        b1 b1VarA = cukVar.a(eh8VarH);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            pmr pmrVar = (pmr) obj;
            xmr xmrVar = (xmr) CollectionsKt.W(i, list2);
            awh awhVarS = c0f.s(cw3Var, ((d310) iuVar.h).g(pmrVar), null, (b1VarA == null || !m6d.c.d((xmrVar == null || (xmrVar.d & 1) != 1) ? 0 : xmrVar.e).booleanValue()) ? ofj.d : new g5n(((b79) iuVar.a).a, new buk(cukVar, b1VarA, s4Var, cf1Var, i, xmrVar, (byte) 1)), i);
            if (awhVarS != null) {
                arrayList.add(awhVarS);
            }
            cukVar = this;
            i = i2;
        }
        return arrayList;
    }

    public final zg1 c(s4 s4Var, int i, cf1 cf1Var) {
        return !m6d.c.d(i).booleanValue() ? ofj.d : new g5n(((b79) this.a.a).a, new ztk(this, s4Var, cf1Var, (byte) 0));
    }

    public final zg1 d(emr emrVar, boolean z) {
        return !m6d.c.d(emrVar.e).booleanValue() ? ofj.d : new g5n(((b79) this.a.a).a, new auk(this, z, emrVar));
    }

    public final e79 e(jlr jlrVar, boolean z) {
        z69 z69Var;
        iu iuVar = this.a;
        eh8 eh8Var = (eh8) iuVar.c;
        eh8Var.getClass();
        x9l x9lVar = (x9l) eh8Var;
        int i = jlrVar.e;
        cf1 cf1Var = cf1.FUNCTION;
        e79 e79Var = new e79(x9lVar, c(jlrVar, i, cf1Var), z, ew3.DECLARATION, jlrVar, (dkl) iuVar.b, (p410) iuVar.d, (of20) iuVar.e, (p79) iuVar.g);
        cuk cukVar = (cuk) iuVar.b(e79Var, y9a.b, (dkl) iuVar.b, (p410) iuVar.d, (of20) iuVar.e, (mb3) iuVar.f).i;
        List list = jlrVar.f;
        list.getClass();
        List listH = cukVar.h(list, jlrVar, cf1Var);
        dnr dnrVar = (dnr) m6d.d.d(jlrVar.e);
        switch (dnrVar == null ? -1 : knr.b[dnrVar.ordinal()]) {
            case 1:
                z69Var = a79.d;
                z69Var.getClass();
                break;
            case 2:
                z69Var = a79.a;
                z69Var.getClass();
                break;
            case 3:
                z69Var = a79.b;
                z69Var.getClass();
                break;
            case 4:
                z69Var = a79.c;
                z69Var.getClass();
                break;
            case 5:
                z69Var = a79.e;
                z69Var.getClass();
                break;
            case 6:
                z69Var = a79.f;
                z69Var.getClass();
                break;
            default:
                z69Var = a79.a;
                z69Var.getClass();
                break;
        }
        e79Var.E0(listH, z69Var);
        e79Var.z0(x9lVar.H());
        e79Var.t = x9lVar.O();
        e79Var.x = !m6d.o.d(jlrVar.e).booleanValue();
        return e79Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    public final a89 f(xlr xlrVar) {
        int i;
        awh awhVarY;
        vmh vmhVarG;
        iu iuVar = this.a;
        dkl dklVar = (dkl) iuVar.b;
        p410 p410Var = (p410) iuVar.d;
        byte b = 1;
        if ((xlrVar.d & 1) == 1) {
            i = xlrVar.e;
        } else {
            int i2 = xlrVar.f;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        int i3 = i;
        cf1 cf1Var = cf1.FUNCTION;
        zg1 zg1VarC = c(xlrVar, i3, cf1Var);
        zg1 c79Var = c8j.Q(xlrVar) ? new c79(((b79) iuVar.a).a, new ztk(this, xlrVar, cf1Var, b)) : ofj.d;
        a89 a89Var = new a89((eh8) iuVar.c, zg1VarC, szr.y(dklVar, xlrVar.g), szr.F((ylr) m6d.q.d(i3)), xlrVar, (dkl) iuVar.b, p410Var, y69.g((eh8) iuVar.c).a(szr.y(dklVar, xlrVar.g)).equals(jwx.a) ? of20.b : (of20) iuVar.e, (p79) iuVar.g);
        List list = xlrVar.j;
        list.getClass();
        iu iuVarB = iuVar.b(a89Var, list, (dkl) iuVar.b, (p410) iuVar.d, (of20) iuVar.e, (mb3) iuVar.f);
        cuk cukVar = (cuk) iuVarB.i;
        d310 d310Var = (d310) iuVarB.h;
        pmr pmrVarA0 = c8j.a0(xlrVar, p410Var);
        if (pmrVarA0 == null) {
            awhVarY = null;
        } else {
            if (m6d.A.d(i3).booleanValue()) {
                pmrVarA0 = null;
            }
            if (pmrVarA0 == null || (vmhVarG = d310Var.g(pmrVarA0)) == null) {
                awhVarY = null;
            } else {
                awhVarY = c0f.y(a89Var, vmhVarG, c79Var);
            }
        }
        eh8 eh8Var = (eh8) iuVar.c;
        x9l x9lVar = eh8Var instanceof x9l ? (x9l) eh8Var : null;
        e3s e3sVarF0 = x9lVar != null ? x9lVar.f0() : null;
        e3s e3sVar = (e3sVarF0 == null || m6d.A.d(i3).booleanValue()) ? null : e3sVarF0;
        List listE = c8j.E(xlrVar, p410Var);
        List list2 = xlrVar.p;
        list2.getClass();
        ArrayList arrayListB = cukVar.b(listE, list2, xlrVar, cf1Var);
        List listB = d310Var.b();
        List list3 = xlrVar.q;
        list3.getClass();
        List listH = cukVar.h(list3, xlrVar, cf1Var);
        vmh vmhVarG2 = d310Var.g(c8j.d0(xlrVar, p410Var));
        i6l i6lVarA = hct.A((zlr) m6d.e.d(i3));
        zt8 zt8VarS = szr.s((dnr) m6d.d.d(i3));
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        a89Var.E0(awhVarY, e3sVar, arrayListB, listB, listH, vmhVarG2, i6lVarA, zt8VarS, aaaVar);
        a89Var.o = m6d.r.d(i3).booleanValue();
        a89Var.p = m6d.s.d(i3).booleanValue();
        a89Var.q = m6d.v.d(i3).booleanValue();
        a89Var.r = m6d.t.d(i3).booleanValue();
        a89Var.s = m6d.u.d(i3).booleanValue();
        a89Var.w = m6d.w.d(i3).booleanValue();
        a89Var.t = m6d.x.d(i3).booleanValue();
        a89Var.x = !m6d.y.d(i3).booleanValue();
        ((b79) iuVar.a).m.getClass();
        return a89Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01aa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [x9l] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [cuk] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    public final z79 g(emr emrVar, boolean z) {
        int i;
        zg1 zg1VarC;
        byte b;
        ?? r14;
        zg1 c79Var;
        awh awhVarY;
        z79 z79Var;
        hkr hkrVarT;
        z79 z79Var2;
        rkr rkrVarU;
        boolean z2;
        acj acjVar;
        vmh vmhVarG;
        yg1 yg1Var = ofj.d;
        iu iuVar = this.a;
        dkl dklVar = (dkl) iuVar.b;
        p410 p410Var = (p410) iuVar.d;
        if ((emrVar.d & 1) == 1) {
            i = emrVar.e;
        } else {
            int i2 = emrVar.f;
            i = ((i2 >> 8) << 6) + (i2 & 63);
        }
        if (z) {
            List list = emrVar.v;
            list.getClass();
            List<clr> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (clr clrVar : list2) {
                clrVar.getClass();
                arrayList.add(this.b.g(clrVar, dklVar));
            }
            zg1VarC = arrayList.isEmpty() ? yg1Var : new bh1(arrayList, (byte) 0);
        } else {
            zg1VarC = null;
        }
        eh8 eh8Var = (eh8) iuVar.c;
        if (zg1VarC == null) {
            zg1VarC = c(emrVar, i, cf1.PROPERTY);
        }
        k6d k6dVar = m6d.e;
        i6l i6lVarA = hct.A((zlr) k6dVar.d(i));
        k6d k6dVar2 = m6d.d;
        int i3 = i;
        z79 z79Var3 = new z79(eh8Var, null, zg1VarC, i6lVarA, szr.s((dnr) k6dVar2.d(i)), m6d.B.d(i).booleanValue(), szr.y(dklVar, emrVar.g), szr.F((ylr) m6d.q.d(i)), m6d.F.d(i).booleanValue(), m6d.E.d(i).booleanValue(), m6d.H.d(i).booleanValue(), m6d.I.d(i).booleanValue(), m6d.J.d(i).booleanValue(), emrVar, (dkl) iuVar.b, p410Var, (of20) iuVar.e, (p79) iuVar.g);
        List list3 = emrVar.j;
        list3.getClass();
        iu iuVarB = iuVar.b(z79Var3, list3, (dkl) iuVar.b, (p410) iuVar.d, (of20) iuVar.e, (mb3) iuVar.f);
        d310 d310Var = (d310) iuVarB.h;
        boolean zBooleanValue = m6d.C.d(i3).booleanValue();
        if (zBooleanValue && c8j.R(emrVar)) {
            b = 1;
            cuk cukVar = this;
            c79Var = new c79(((b79) iuVar.a).a, new ztk(cukVar, emrVar, cf1.PROPERTY_GETTER, b));
            r14 = cukVar;
        } else {
            b = 1;
            r14 = this;
            c79Var = yg1Var;
        }
        vmh vmhVarG2 = d310Var.g(c8j.e0(emrVar, p410Var));
        List listB = d310Var.b();
        eh8 eh8Var2 = (eh8) iuVar.c;
        x9l x9lVar = eh8Var2 instanceof x9l ? (x9l) eh8Var2 : null;
        e3s e3sVarF0 = x9lVar != null ? x9lVar.f0() : null;
        e3s e3sVar = (e3sVarF0 == null || m6d.L.d(i3).booleanValue()) ? null : e3sVarF0;
        pmr pmrVarB0 = c8j.b0(emrVar, p410Var);
        if (pmrVarB0 == null) {
            awhVarY = null;
        } else {
            if (m6d.L.d(i3).booleanValue()) {
                pmrVarB0 = null;
            }
            if (pmrVarB0 == null || (vmhVarG = d310Var.g(pmrVarB0)) == null) {
                awhVarY = null;
            } else {
                awhVarY = c0f.y(z79Var3, vmhVarG, c79Var);
            }
        }
        cuk cukVar2 = (cuk) iuVarB.i;
        List listF = c8j.F(emrVar, p410Var);
        List list4 = emrVar.p;
        list4.getClass();
        cf1 cf1Var = cf1.PROPERTY_GETTER;
        ArrayList arrayListB = cukVar2.b(listF, list4, emrVar, cf1Var);
        ?? r3 = b;
        z79Var3.y0(vmhVarG2, listB, e3sVar, awhVarY, arrayListB);
        int iB = m6d.b(m6d.c.d(i3).booleanValue(), (dnr) k6dVar2.d(i3), (zlr) k6dVar.d(i3));
        pk5 pk5Var = ysw.P0;
        if (zBooleanValue) {
            int i4 = (emrVar.d & 256) == 256 ? emrVar.r : iB;
            boolean zBooleanValue2 = m6d.P.d(i4).booleanValue();
            boolean zBooleanValue3 = m6d.Q.d(i4).booleanValue();
            boolean zBooleanValue4 = m6d.R.d(i4).booleanValue();
            zg1 zg1VarC2 = r14.c(emrVar, i4, cf1Var);
            if (zBooleanValue2) {
                z79Var = z79Var3;
                hkrVarT = new hkr(z79Var3, zg1VarC2, hct.A((zlr) k6dVar.d(i4)), szr.s((dnr) k6dVar2.d(i4)), !zBooleanValue2, zBooleanValue3, zBooleanValue4, z79Var3.b(), null, pk5Var);
            } else {
                z79Var = z79Var3;
                hkrVarT = c0f.t(z79Var, zg1VarC2);
            }
            hkrVarT.x0(z79Var.getReturnType());
        } else {
            z79Var = z79Var3;
            hkrVarT = null;
        }
        if (m6d.D.d(i3).booleanValue()) {
            if ((emrVar.d & 512) == 512) {
                iB = emrVar.s;
            }
            boolean zBooleanValue5 = m6d.P.d(iB).booleanValue();
            boolean zBooleanValue6 = m6d.Q.d(iB).booleanValue();
            boolean zBooleanValue7 = m6d.R.d(iB).booleanValue();
            cf1 cf1Var2 = cf1.PROPERTY_SETTER;
            zg1 zg1VarC3 = r14.c(emrVar, iB, cf1Var2);
            if (zBooleanValue5) {
                z79 z79Var4 = z79Var;
                rkrVarU = new rkr(z79Var4, zg1VarC3, hct.A((zlr) k6dVar.d(iB)), szr.s((dnr) k6dVar2.d(iB)), !zBooleanValue5, zBooleanValue6, zBooleanValue7, z79Var.b(), null, pk5Var);
                z79Var2 = z79Var4;
                rkrVarU.y0((lc20) CollectionsKt.x0(((cuk) iuVarB.b(rkrVarU, y9a.b, (dkl) iuVarB.b, (p410) iuVarB.d, (of20) iuVarB.e, (mb3) iuVarB.f).i).h(a.c(emrVar.q), emrVar, cf1Var2)));
            } else {
                z79Var2 = z79Var;
                rkrVarU = c0f.u(z79Var2, zg1VarC3);
            }
        } else {
            z79Var2 = z79Var;
            rkrVarU = null;
        }
        if (m6d.G.d(i3).booleanValue()) {
            z2 = false;
            acjVar = null;
            z79Var2.w0(null, new ytk(r14, emrVar, z79Var2, false ? 1 : 0));
        } else {
            z2 = false;
            acjVar = null;
        }
        eh8 eh8Var3 = (eh8) iuVar.c;
        ?? r0 = eh8Var3 instanceof x9l ? (x9l) eh8Var3 : acjVar;
        if ((r0 != 0 ? r0.L() : acjVar) == ln4.ANNOTATION_CLASS) {
            z79Var2.w0(acjVar, new ytk(r14, emrVar, z79Var2, r3 == true ? (byte) 1 : (byte) 0));
        }
        z79Var2.v0(hkrVarT, rkrVarU, new fvc(r14.d(emrVar, z2), z79Var2), new fvc(r14.d(emrVar, r3), z79Var2));
        return z79Var2;
    }

    public final List h(List list, s4 s4Var, cf1 cf1Var) {
        int i;
        vmh vmhVar;
        zg1 g5nVar;
        cuk cukVar = this;
        iu iuVar = cukVar.a;
        p410 p410Var = (p410) iuVar.d;
        d310 d310Var = (d310) iuVar.h;
        eh8 eh8Var = (eh8) iuVar.c;
        eh8Var.getClass();
        cw3 cw3Var = (cw3) eh8Var;
        eh8 eh8VarH = cw3Var.h();
        eh8VarH.getClass();
        b1 b1VarA = cukVar.a(eh8VarH);
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            xmr xmrVar = (xmr) obj;
            int i4 = (xmrVar.d & 1) == 1 ? xmrVar.e : 0;
            if (b1VarA == null || !m6d.c.d(i4).booleanValue()) {
                i = i2;
                vmhVar = null;
                g5nVar = ofj.d;
            } else {
                i = i2;
                vmhVar = null;
                g5nVar = new g5n(((b79) iuVar.a).a, new buk(cukVar, b1VarA, s4Var, cf1Var, i, xmrVar, (byte) 0));
            }
            ckl cklVarY = szr.y((dkl) iuVar.b, xmrVar.f);
            vmh vmhVarG = d310Var.g(c8j.n0(xmrVar, p410Var));
            boolean zBooleanValue = m6d.M.d(i4).booleanValue();
            boolean zBooleanValue2 = m6d.N.d(i4).booleanValue();
            boolean zBooleanValue3 = m6d.O.d(i4).booleanValue();
            pmr pmrVarQ0 = c8j.q0(xmrVar, p410Var);
            vmh vmhVarG2 = pmrVarQ0 != null ? d310Var.g(pmrVarQ0) : vmhVar;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new lc20(cw3Var, null, i, g5nVar, cklVarY, vmhVarG, zBooleanValue, zBooleanValue2, zBooleanValue3, vmhVarG2, ysw.P0));
            arrayList = arrayList2;
            i2 = i3;
            cukVar = this;
        }
        return CollectionsKt.M0(arrayList);
    }
}
