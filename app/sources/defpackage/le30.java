package defpackage;

import android.graphics.Color;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class le30 {
    public static vf1 a(piw piwVar) {
        nvw nvwVar = new nvw(0L, roy.l(8589934592L, 0.4f), (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65533);
        tf1 tf1Var = new tf1();
        for (oiw oiwVar : piwVar.b) {
            tf1Var.e(oiwVar.a);
            String str = oiwVar.b;
            if (str != null) {
                tf1Var.h(nvwVar);
                tf1Var.e(str.concat(ServerSentEventKt.SPACE));
                tf1Var.f();
            }
        }
        return tf1Var.i();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    public static je30 b(ee30 ee30Var) {
        je30 je30Var;
        Iterator it;
        int i;
        int i2;
        xd30 xd30Var;
        xd30 wd30Var;
        de30 yd30Var;
        de30 td30Var;
        Iterator it2;
        int i3;
        apy apyVar;
        Object next;
        ArrayList arrayList = ee30Var.d;
        int i4 = 10;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it3 = arrayList.iterator();
        int i5 = 0;
        int i6 = 0;
        while (it3.hasNext()) {
            Object next2 = it3.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                iz4.p();
                throw null;
            }
            od30 od30Var = (od30) next2;
            if (od30Var != null) {
                if (od30Var instanceof id30) {
                    id30 id30Var = (id30) od30Var;
                    String strA = qd30.a(i6, id30Var.a);
                    ce30 ce30VarE = e(id30Var.b);
                    String str = id30Var.c;
                    apy apyVar2 = str != null ? new apy(str) : null;
                    String str2 = id30Var.d;
                    td30Var = new pd30(strA, ce30VarE, apyVar2, str2 != null ? new apy(str2) : null, zfj.V(id30Var.e));
                    it = it3;
                    i = i5;
                    i2 = i4;
                } else {
                    int i8 = 1;
                    if (od30Var instanceof md30) {
                        md30 md30Var = (md30) od30Var;
                        String strA2 = qd30.a(i6, md30Var.a);
                        ce30 ce30VarE2 = e(md30Var.b);
                        String str3 = md30Var.c;
                        apy apyVar3 = str3 != null ? new apy(str3) : null;
                        ArrayList<piw> arrayList3 = md30Var.d;
                        ArrayList arrayList4 = new ArrayList(jz4.q(i4, arrayList3));
                        for (piw piwVar : arrayList3) {
                            toy toyVar = new toy(a(piwVar));
                            String strB = piwVar.a;
                            if (strB != null) {
                                int length = strB.length() / 2;
                                IntRange intRange = new IntRange(i5, strB.length() - 1, i8);
                                ArrayList arrayList5 = new ArrayList();
                                Iterator it4 = intRange.iterator();
                                while (((oug) it4).d) {
                                    Object next3 = ((hug) it4).next();
                                    Iterator it5 = it3;
                                    if (strB.charAt(((Number) next3).intValue()) == ' ') {
                                        arrayList5.add(next3);
                                    }
                                    it3 = it5;
                                }
                                it2 = it3;
                                Iterator it6 = arrayList5.iterator();
                                if (it6.hasNext()) {
                                    next = it6.next();
                                    if (it6.hasNext()) {
                                        int iAbs = Math.abs(((Number) next).intValue() - length);
                                        do {
                                            Object next4 = it6.next();
                                            int iAbs2 = Math.abs(((Number) next4).intValue() - length);
                                            if (iAbs > iAbs2) {
                                                next = next4;
                                                iAbs = iAbs2;
                                            }
                                        } while (it6.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                Integer num = (Integer) next;
                                if (num == null) {
                                    i3 = 0;
                                } else {
                                    if (num.intValue() >= strB.length() - 1) {
                                        num = null;
                                    }
                                    if (num != null) {
                                        int iIntValue = num.intValue();
                                        i3 = 0;
                                        strB = d6e.B(strB.substring(0, iIntValue), "\n", strB.substring(iIntValue + 1));
                                    } else {
                                        i3 = 0;
                                    }
                                }
                                apyVar = new apy(strB);
                            } else {
                                it2 = it3;
                                i3 = i5;
                                apyVar = null;
                            }
                            arrayList4.add(new zd30(toyVar, apyVar));
                            i5 = i3;
                            i8 = i8;
                            it3 = it2;
                        }
                        it = it3;
                        i = i5;
                        td30Var = new ae30(strA2, ce30VarE2, apyVar3, isg.c0(arrayList4));
                        i2 = 10;
                    } else {
                        it = it3;
                        i = i5;
                        je30Var = null;
                        if (od30Var instanceof kd30) {
                            kd30 kd30Var = (kd30) od30Var;
                            String strA3 = qd30.a(i6, kd30Var.a);
                            ce30 ce30VarE3 = e(kd30Var.b);
                            String str4 = kd30Var.c;
                            apy apyVar4 = str4 != null ? new apy(str4) : null;
                            String str5 = kd30Var.d;
                            apy apyVar5 = str5 != null ? new apy(str5) : null;
                            tc30 tc30VarV = zfj.V(kd30Var.e);
                            String str6 = kd30Var.f;
                            apy apyVar6 = str6 != null ? new apy(str6) : null;
                            String str7 = kd30Var.g;
                            apy apyVar7 = str7 != null ? new apy(str7) : null;
                            ArrayList<piw> arrayList6 = kd30Var.h;
                            i2 = 10;
                            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
                            for (piw piwVar2 : arrayList6) {
                                toy toyVar2 = new toy(a(piwVar2));
                                String str8 = piwVar2.a;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                arrayList7.add(new sd30(toyVar2, new apy(str8)));
                            }
                            td30Var = new td30(strA3, ce30VarE3, apyVar4, apyVar5, tc30VarV, apyVar6, apyVar7, isg.c0(arrayList7));
                        } else {
                            i2 = 10;
                            if (od30Var instanceof jd30) {
                                jd30 jd30Var = (jd30) od30Var;
                                String strA4 = qd30.a(i6, jd30Var.a);
                                ce30 ce30VarE4 = e(jd30Var.b);
                                tc30 tc30VarV2 = zfj.V(jd30Var.c);
                                String str9 = jd30Var.d;
                                apy apyVar8 = str9 != null ? new apy(str9) : null;
                                String str10 = jd30Var.e;
                                apy apyVar9 = str10 != null ? new apy(str10) : null;
                                String str11 = jd30Var.f;
                                yd30Var = new rd30(strA4, ce30VarE4, tc30VarV2, apyVar8, apyVar9, str11 != null ? new apy(str11) : null);
                            } else if (od30Var instanceof nd30) {
                                nd30 nd30Var = (nd30) od30Var;
                                String strA5 = qd30.a(i6, nd30Var.a);
                                ce30 ce30VarE5 = e(nd30Var.b);
                                String str12 = nd30Var.c;
                                apy apyVar10 = str12 != null ? new apy(str12) : null;
                                String str13 = nd30Var.d;
                                apy apyVar11 = str13 != null ? new apy(str13) : null;
                                String str14 = nd30Var.e;
                                yd30Var = new be30(strA5, ce30VarE5, apyVar10, apyVar11, str14 != null ? new apy(str14) : null);
                            } else if (od30Var instanceof ld30) {
                                ld30 ld30Var = (ld30) od30Var;
                                String strA6 = qd30.a(i6, ld30Var.a);
                                ce30 ce30VarE6 = e(ld30Var.b);
                                String str15 = ld30Var.c;
                                apy apyVar12 = str15 != null ? new apy(str15) : null;
                                String str16 = ld30Var.d;
                                apy apyVar13 = str16 != null ? new apy(str16) : null;
                                ArrayList arrayList8 = ld30Var.e;
                                if (arrayList8.size() >= 9) {
                                    wd30Var = new vd30(d(9, arrayList8));
                                } else if (arrayList8.size() >= 3) {
                                    wd30Var = new ud30(d(3, arrayList8));
                                } else {
                                    if (arrayList8.size() >= 1) {
                                        wd30Var = new wd30(d(1, arrayList8));
                                    } else {
                                        xd30Var = null;
                                    }
                                    yd30Var = new yd30(strA6, ce30VarE6, apyVar12, apyVar13, xd30Var);
                                }
                                xd30Var = wd30Var;
                                yd30Var = new yd30(strA6, ce30VarE6, apyVar12, apyVar13, xd30Var);
                            }
                            td30Var = yd30Var;
                        }
                    }
                }
                arrayList2.add(td30Var);
                i4 = i2;
                i5 = i;
                i6 = i7;
                it3 = it;
            } else {
                je30Var = null;
            }
            k530.a();
            return je30Var;
        }
        tfg tfgVarC0 = isg.c0(arrayList2);
        String str17 = ee30Var.c;
        return new je30(str17 != null ? new apy(str17) : null, tfgVarC0);
    }

    public static yfx c(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = Long.valueOf(Color.parseColor(str));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = 0L;
        }
        return new yfx(((Number) fctVar).longValue());
    }

    public static final tfg d(int i, ArrayList arrayList) {
        List listF0 = CollectionsKt.F0(i, arrayList);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, listF0));
        Iterator it = listF0.iterator();
        while (it.hasNext()) {
            arrayList2.add(zfj.V((sc30) it.next()));
        }
        return isg.c0(arrayList2);
    }

    public static ce30 e(qiw qiwVar) {
        String str = qiwVar.a;
        yfx yfxVarC = str != null ? c(str) : null;
        sc30 sc30Var = qiwVar.b;
        tc30 tc30VarV = sc30Var != null ? zfj.V(sc30Var) : null;
        String str2 = qiwVar.c;
        yfx yfxVarC2 = str2 != null ? c(str2) : null;
        sc30 sc30Var2 = qiwVar.d;
        tc30 tc30VarV2 = sc30Var2 != null ? zfj.V(sc30Var2) : null;
        yfx yfxVarC3 = c(qiwVar.e);
        String str3 = qiwVar.f;
        yfx yfxVarC4 = str3 != null ? c(str3) : null;
        String str4 = qiwVar.g;
        return new ce30(yfxVarC, tc30VarV, yfxVarC2, tc30VarV2, yfxVarC3, yfxVarC4, str4 != null ? c(str4) : null);
    }
}
