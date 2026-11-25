package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jq3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jq3(float f, vyc vycVar, Function1 function1) {
        this.b = (byte) 3;
        this.c = f;
        this.d = vycVar;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        o7l o7lVarE;
        byte b = this.b;
        Integer numValueOf = null;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        float f = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ArrayList<aq3> arrayList = (ArrayList) obj4;
                nq3 nq3Var = (nq3) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    for (aq3 aq3Var : arrayList) {
                        int i = mq3.a[nq3Var.ordinal()];
                        if (i == 1) {
                            o7lVarE = phw.e(l7lVar, 1.0f);
                        } else {
                            if (i != 2) {
                                k530.a();
                                return null;
                            }
                            o7lVarE = phw.r(l7lVar, f);
                        }
                        aq3Var.a.invoke(o7lVarE, wceVar, 0);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                wt4.a((c6x) obj4, (oy5) obj3, f, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                hj30.A(f, (x1a) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 3:
                vyc vycVar = (vyc) obj4;
                Function1 function1 = (Function1) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                List listJ = fhxVar.j(hhx.Measure, new gh5(true, -2116858119, new tyc(vycVar)));
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((znk) it.next()).S(b96Var.a));
                }
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                for (Object obj5 : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    jdq jdqVar = (jdq) obj5;
                    hzc hzcVar = (hzc) CollectionsKt.W(i2, vycVar.b);
                    zyc zycVar = hzcVar != null ? new zyc(hzcVar, jdqVar) : null;
                    if (zycVar != null) {
                        arrayList3.add(zycVar);
                    }
                    i2 = i3;
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    numValueOf = Integer.valueOf(((zyc) it2.next()).b.c);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((zyc) it2.next()).b.c);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                jdq jdqVarS = ((znk) fhxVar.j(hhx.Placement, new gh5(true, -1143321033, new x0a(arrayList3, b96Var, numValueOf != null ? numValueOf.intValue() : 0, function1))).get(0)).S(b96Var.a);
                return ook.w0(fhxVar, jdqVarS.b, gmk.b(jdqVarS.c * f), new uyc(f, jdqVarS, (byte) 0));
            case 4:
                ((Integer) obj2).getClass();
                keh.m((ist) obj4, f, (h0x) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                hqw hqwVar = (hqw) obj4;
                vpm vpmVar = (vpm) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new g32(hqwVar, (byte) 23);
                        wceVar2.R0(objO0);
                    }
                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO0);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarN0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    o7l o7lVarR = phw.r(ut3.H0(phw.g(l7lVar, 36.0f), 14.0f, 0.0f, 2), 1.0f);
                    mx8 mx8Var = zfx.a;
                    rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar2), bb20.k), wceVar2, 0);
                    cqm.a(vpmVar, wceVar2, 0);
                    e78.d(wceVar2, phw.r(l7lVar, f));
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                mbj.A((rjt) obj4, (o7l) obj3, f, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                mbj.D((apy) obj4, f, (String) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                r9j.B(f, (Function0) obj4, (i1r) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                szi.y((xm10) obj4, f, (gh5) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                szi.b((qp10) obj4, f, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                tfg tfgVar = (tfg) obj4;
                g13 g13Var = (g13) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    for (h13 h13Var : tfgVar.b) {
                        tnh tnhVar = g13Var.b;
                        boolean zE = wceVar3.e(f);
                        Object objO1 = wceVar3.o0();
                        if (zE || objO1 == pk5Var) {
                            objO1 = new x48(f, (byte) 14);
                            wceVar3.R0(objO1);
                        }
                        psg.o(h13Var, tnhVar, ln1.Z(l7lVar, (Function1) objO1), wceVar3, 0);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ jq3(float f, Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = f;
    }

    public /* synthetic */ jq3(float f, Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = f;
        this.d = obj;
        this.e = obj2;
    }

    public /* synthetic */ jq3(Object obj, float f, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
        this.e = obj2;
    }

    public /* synthetic */ jq3(Object obj, Object obj2, float f, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = f;
    }
}
