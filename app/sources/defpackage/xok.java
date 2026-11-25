package defpackage;

import android.util.Log;
import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xok implements e83 {
    public final x86 a;
    public LinkedHashMap b;
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final r5x e;
    public final int[] f;
    public final int[] g;

    public xok(j39 j39Var) {
        x86 x86Var = new x86(0, 0);
        x86Var.u0 = new ArrayList();
        x86Var.v0 = new rt60(x86Var);
        c78 c78Var = new c78(x86Var);
        x86Var.w0 = c78Var;
        x86Var.y0 = null;
        x86Var.z0 = false;
        x86Var.A0 = new xci();
        x86Var.D0 = 0;
        x86Var.E0 = 0;
        x86Var.F0 = new ad4[4];
        x86Var.G0 = new ad4[4];
        x86Var.H0 = 257;
        x86Var.I0 = false;
        x86Var.J0 = false;
        x86Var.K0 = null;
        x86Var.L0 = null;
        x86Var.M0 = null;
        x86Var.N0 = null;
        x86Var.O0 = new HashSet();
        x86Var.P0 = new d83();
        x86Var.y0 = this;
        c78Var.g = this;
        this.a = x86Var;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new r5x(j39Var);
        this.f = new int[2];
        this.g = new int[2];
    }

    public static void d(v86 v86Var, int i, int i2, int i3, boolean z, boolean z2, int i4, int[] iArr) {
        int i5 = wok.a[v86Var.ordinal()];
        if (i5 == 1) {
            iArr[0] = i;
            iArr[1] = i;
            return;
        }
        if (i5 == 2) {
            iArr[0] = 0;
            iArr[1] = i4;
            return;
        }
        if (i5 != 3) {
            if (i5 != 4) {
                vgk.m(v86Var, " is not supported");
                return;
            } else {
                iArr[0] = i4;
                iArr[1] = i4;
                return;
            }
        }
        boolean z3 = z2 || ((i3 == 1 || i3 == 2) && (i3 == 2 || i2 != 1 || z));
        iArr[0] = z3 ? i : 0;
        if (!z3) {
            i = i4;
        }
        iArr[1] = i;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:47:0x0113  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.e83
    public final void b(w86 w86Var, d83 d83Var) {
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        Integer numValueOf2;
        Integer num;
        int iIntValue;
        int i4;
        int i5;
        Integer numValueOf3;
        int i6;
        Integer numValueOf4;
        Integer num2;
        int iIntValue2;
        boolean z;
        boolean z2;
        int iZ;
        char c;
        Object obj;
        String str = w86Var.k;
        LinkedHashMap linkedHashMap = this.c;
        Integer[] numArr = (Integer[]) linkedHashMap.get(str);
        v86 v86Var = d83Var.a;
        int i7 = d83Var.c;
        int i8 = w86Var.s;
        int i9 = d83Var.j;
        boolean z3 = true;
        if ((numArr != null ? numArr[1].intValue() : 0) != w86Var.m()) {
            z3 = false;
        }
        boolean zC = w86Var.C();
        r5x r5xVar = this.e;
        d(v86Var, i7, i8, i9, z3, zC, b96.h(r5xVar.l), this.f);
        d(d83Var.b, d83Var.d, w86Var.t, d83Var.j, (numArr != null ? numArr[0].intValue() : 0) == w86Var.s(), w86Var.D(), b96.g(r5xVar.l), this.g);
        int[] iArr = this.f;
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = this.g;
        long jA = e96.a(i10, i11, iArr2[0], iArr2[1]);
        int i12 = d83Var.j;
        if (i12 == 1 || i12 == 2) {
            long jC = c(w86Var, jA);
            w86Var.g = false;
            i = (int) (jC >> 32);
            Integer numValueOf5 = Integer.valueOf(i);
            i2 = w86Var.v;
            numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            i3 = w86Var.w;
            numValueOf2 = Integer.valueOf(i3);
            if (i3 > 0) {
                num = numValueOf2;
            } else {
                num = null;
            }
            iIntValue = ((Number) ixr.i(numValueOf5, numValueOf, num)).intValue();
            i4 = (int) (jC & 4294967295L);
            Integer numValueOf6 = Integer.valueOf(i4);
            i5 = w86Var.y;
            numValueOf3 = Integer.valueOf(i5);
            if (i5 <= 0) {
                numValueOf3 = null;
            }
            i6 = w86Var.z;
            numValueOf4 = Integer.valueOf(i6);
            if (i6 > 0) {
                num2 = numValueOf4;
            } else {
                num2 = null;
            }
            iIntValue2 = ((Number) ixr.i(numValueOf6, numValueOf3, num2)).intValue();
            if (iIntValue != i) {
                jA = e96.a(iIntValue, iIntValue, b96.i(jA), b96.g(jA));
                z = true;
            } else {
                z = false;
            }
            if (iIntValue2 != i4) {
                jA = e96.a(b96.j(jA), b96.h(jA), iIntValue2, iIntValue2);
                z2 = true;
            } else {
                z2 = z;
            }
            if (z2) {
                c(w86Var, jA);
                w86Var.g = false;
            }
        } else {
            v86 v86Var2 = d83Var.a;
            v86 v86Var3 = v86.MATCH_CONSTRAINT;
            if (v86Var2 != v86Var3 || w86Var.s != 0 || d83Var.b != v86Var3 || w86Var.t != 0) {
                long jC2 = c(w86Var, jA);
                w86Var.g = false;
                i = (int) (jC2 >> 32);
                Integer numValueOf7 = Integer.valueOf(i);
                i2 = w86Var.v;
                numValueOf = Integer.valueOf(i2);
                if (i2 <= 0) {
                    numValueOf = null;
                }
                i3 = w86Var.w;
                numValueOf2 = Integer.valueOf(i3);
                if (i3 > 0) {
                    num = numValueOf2;
                } else {
                    num = null;
                }
                iIntValue = ((Number) ixr.i(numValueOf7, numValueOf, num)).intValue();
                i4 = (int) (jC2 & 4294967295L);
                Integer numValueOf8 = Integer.valueOf(i4);
                i5 = w86Var.y;
                numValueOf3 = Integer.valueOf(i5);
                if (i5 <= 0) {
                    numValueOf3 = null;
                }
                i6 = w86Var.z;
                numValueOf4 = Integer.valueOf(i6);
                if (i6 > 0) {
                    num2 = numValueOf4;
                } else {
                    num2 = null;
                }
                iIntValue2 = ((Number) ixr.i(numValueOf8, numValueOf3, num2)).intValue();
                if (iIntValue != i) {
                    jA = e96.a(iIntValue, iIntValue, b96.i(jA), b96.g(jA));
                    z = true;
                } else {
                    z = false;
                }
                if (iIntValue2 != i4) {
                    jA = e96.a(b96.j(jA), b96.h(jA), iIntValue2, iIntValue2);
                    z2 = true;
                } else {
                    z2 = z;
                }
                if (z2) {
                    c(w86Var, jA);
                    w86Var.g = false;
                }
            }
        }
        jdq jdqVar = (jdq) this.b.get(w86Var.h0);
        d83Var.e = jdqVar != null ? jdqVar.b : w86Var.s();
        d83Var.f = jdqVar != null ? jdqVar.c : w86Var.m();
        if (jdqVar != null) {
            ArrayList arrayList = r5xVar.i;
            if (r5xVar.j) {
                arrayList.clear();
                Iterator it = r5xVar.h.iterator();
                while (it.hasNext()) {
                    w86 w86VarA = ((gls) r5xVar.c.get(it.next())).a();
                    if (w86VarA != null) {
                        arrayList.add(w86VarA);
                    }
                }
                r5xVar.j = false;
            }
            if (arrayList.contains(w86Var)) {
                iZ = jdqVar.Z(dz.a);
            } else {
                iZ = Integer.MIN_VALUE;
            }
        } else {
            iZ = Integer.MIN_VALUE;
        }
        d83Var.h = iZ != Integer.MIN_VALUE;
        d83Var.g = iZ;
        Object obj2 = linkedHashMap.get(str);
        if (obj2 == null) {
            c = 0;
            Integer[] numArr2 = {0, 0, Integer.valueOf(Level.ALL_INT)};
            linkedHashMap.put(str, numArr2);
            obj = numArr2;
        } else {
            c = 0;
            obj = obj2;
        }
        Integer[] numArr3 = (Integer[]) obj;
        numArr3[c] = Integer.valueOf(d83Var.e);
        numArr3[1] = Integer.valueOf(d83Var.f);
        numArr3[2] = Integer.valueOf(d83Var.g);
        d83Var.i = (d83Var.e == d83Var.c && d83Var.f == d83Var.d) ? c : 1;
    }

    public final long c(w86 w86Var, long j) {
        int i;
        Object obj = w86Var.h0;
        String str = w86Var.k;
        int i2 = 0;
        if (!(w86Var instanceof po20)) {
            if (obj instanceof znk) {
                jdq jdqVarS = ((znk) obj).S(j);
                this.b.put(obj, jdqVarS);
                return gug.a(jdqVarS.b, jdqVarS.c);
            }
            Log.w("CCL", "Nothing to measure for widget: " + str);
            return gug.a(0, 0);
        }
        if (b96.f(j)) {
            i = 1073741824;
        } else {
            i = b96.d(j) ? Integer.MIN_VALUE : 0;
        }
        if (b96.e(j)) {
            i2 = 1073741824;
        } else if (b96.c(j)) {
            i2 = Integer.MIN_VALUE;
        }
        po20 po20Var = (po20) w86Var;
        po20Var.Y(i, b96.h(j), i2, b96.g(j));
        return gug.a(po20Var.B0, po20Var.C0);
    }

    public final void e(idq idqVar, List list, LinkedHashMap linkedHashMap) {
        w86 w86Var;
        jdq jdqVar;
        idq idqVar2;
        this.b = linkedHashMap;
        LinkedHashMap linkedHashMap2 = this.d;
        boolean zIsEmpty = linkedHashMap2.isEmpty();
        x86 x86Var = this.a;
        if (zIsEmpty) {
            ArrayList arrayList = x86Var.u0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                w86 w86Var2 = (w86) arrayList.get(i);
                Object obj = w86Var2.h0;
                if (obj instanceof znk) {
                    p230 p230Var = w86Var2.j;
                    w86 w86Var3 = p230Var.a;
                    if (w86Var3 != null) {
                        p230Var.b = w86Var3.t();
                        p230Var.c = w86Var3.u();
                        p230Var.d = w86Var3.t() + w86Var3.W;
                        p230Var.e = w86Var3.u() + w86Var3.X;
                        p230Var.c(w86Var3.j);
                    }
                    linkedHashMap2.put(z7j.H((znk) obj), new p230(p230Var));
                }
            }
        }
        int size2 = list.size();
        int i2 = 0;
        while (i2 < size2) {
            znk znkVar = (znk) list.get(i2);
            p230 p230Var2 = (p230) linkedHashMap2.get(z7j.H(znkVar));
            if (p230Var2 == null || (jdqVar = (jdq) this.b.get(znkVar)) == null || p230Var2.q == 8) {
                idqVar2 = idqVar;
            } else if (Float.isNaN(p230Var2.h) && Float.isNaN(p230Var2.i) && Float.isNaN(p230Var2.j) && Float.isNaN(p230Var2.k) && Float.isNaN(p230Var2.l) && Float.isNaN(p230Var2.m) && Float.isNaN(p230Var2.n) && Float.isNaN(p230Var2.o) && Float.isNaN(p230Var2.p)) {
                idq.n(idqVar, jdqVar, (((long) p230Var2.c) & 4294967295L) | (((long) p230Var2.b) << 32));
                idqVar2 = idqVar;
            } else {
                idqVar2 = idqVar;
                idqVar2.x(jdqVar, p230Var2.b, p230Var2.c, Float.isNaN(p230Var2.m) ? 0.0f : p230Var2.m, new gp(p230Var2, HttpConstants.CR));
            }
            i2++;
            idqVar = idqVar2;
        }
        if (nuh.BOUNDS == null) {
            StringBuilder sbN = coi.n("{   root: {interpolated: { left:  0,  top:  0,");
            sbN.append("  right:   " + x86Var.s() + " ,");
            sbN.append("  bottom:  " + x86Var.m() + " ,");
            sbN.append(" } }");
            for (w86 w86Var4 : x86Var.u0) {
                Object obj2 = w86Var4.h0;
                if (obj2 instanceof znk) {
                    if (w86Var4.k == null) {
                        znk znkVar2 = (znk) obj2;
                        Object objX = hzg.x(znkVar2);
                        if (objX == null) {
                            znkVar2.r();
                            objX = null;
                        }
                        w86Var4.k = objX != null ? objX.toString() : null;
                    }
                    p230 p230Var3 = (p230) linkedHashMap2.get(z7j.H((znk) obj2));
                    p230 p230Var4 = (p230Var3 == null || (w86Var = p230Var3.a) == null) ? null : w86Var.j;
                    if (p230Var4 != null) {
                        sbN.append(ServerSentEventKt.SPACE + w86Var4.k + ": {");
                        sbN.append(" interpolated : ");
                        HashMap map = p230Var4.r;
                        sbN.append("{\n");
                        p230.b(sbN, "left", p230Var4.b);
                        p230.b(sbN, "top", p230Var4.c);
                        p230.b(sbN, "right", p230Var4.d);
                        p230.b(sbN, "bottom", p230Var4.e);
                        p230.a(p230Var4.f, "pivotX", sbN);
                        p230.a(p230Var4.g, "pivotY", sbN);
                        p230.a(p230Var4.h, "rotationX", sbN);
                        p230.a(p230Var4.i, "rotationY", sbN);
                        p230.a(p230Var4.j, "rotationZ", sbN);
                        p230.a(p230Var4.k, "translationX", sbN);
                        p230.a(p230Var4.l, "translationY", sbN);
                        p230.a(p230Var4.m, "translationZ", sbN);
                        p230.a(p230Var4.n, "scaleX", sbN);
                        p230.a(p230Var4.o, "scaleY", sbN);
                        p230.a(p230Var4.p, "alpha", sbN);
                        p230.b(sbN, "visibility", p230Var4.q);
                        p230.a(Float.NaN, "interpolatedPos", sbN);
                        w86 w86Var5 = p230Var4.a;
                        if (w86Var5 != null) {
                            for (i76 i76Var : i76.values()) {
                                j76 j76VarK = w86Var5.k(i76Var);
                                if (j76VarK != null && j76VarK.f != null) {
                                    sbN.append("Anchor");
                                    sbN.append(i76Var.name());
                                    sbN.append(": ['");
                                    String str = j76VarK.f.d.k;
                                    if (str == null) {
                                        str = "#PARENT";
                                    }
                                    sbN.append(str);
                                    sbN.append("', '");
                                    sbN.append(j76VarK.f.e.name());
                                    sbN.append("', '");
                                    sbN.append(j76VarK.g);
                                    sbN.append("'],\n");
                                }
                            }
                        }
                        p230.a(Float.NaN, "phone_orientation", sbN);
                        p230.a(Float.NaN, "phone_orientation", sbN);
                        if (map.size() != 0) {
                            sbN.append("custom : {\n");
                            for (String str2 : map.keySet()) {
                                kw7 kw7Var = (kw7) map.get(str2);
                                sbN.append(str2);
                                sbN.append(": ");
                                switch (kw7Var.b) {
                                    case 900:
                                        sbN.append(kw7Var.c);
                                        sbN.append(",\n");
                                        break;
                                    case 901:
                                        sbN.append(kw7Var.d);
                                        sbN.append(",\n");
                                        break;
                                    case 902:
                                        sbN.append("'");
                                        sbN.append(kw7.a(kw7Var.c));
                                        sbN.append("',\n");
                                        break;
                                    case 903:
                                        cy3.s(sbN, "'", null, "',\n");
                                        break;
                                }
                            }
                            sbN.append("}\n");
                        }
                        sbN.append("}\n");
                        sbN.append("}, ");
                    }
                } else if (w86Var4 instanceof ldf) {
                    sbN.append(ServerSentEventKt.SPACE + w86Var4.k + ": {");
                    ldf ldfVar = (ldf) w86Var4;
                    if (ldfVar.y0 == 0) {
                        sbN.append(" type: 'hGuideline', ");
                    } else {
                        sbN.append(" type: 'vGuideline', ");
                    }
                    sbN.append(" interpolated: ");
                    sbN.append(" { left: " + ldfVar.t() + ", top: " + ldfVar.u() + ", right: " + (ldfVar.s() + ldfVar.t()) + ", bottom: " + (ldfVar.m() + ldfVar.u()) + " }");
                    sbN.append("}, ");
                }
            }
            sbN.append(" }");
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd A[LOOP:1: B:39:0x00d7->B:41:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0204 A[LOOP:6: B:80:0x01fe->B:82:0x0204, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x0230  */
    public final long f(long j, huh huhVar, n86 n86Var, List list, LinkedHashMap linkedHashMap) {
        eg9 eg9Var;
        eg9 eg9Var2;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        w86 w86VarA;
        gls glsVar;
        inf infVar;
        knf knfVarS;
        inf infVar2;
        Iterator it5;
        gls glsVar2;
        gls glsVar3;
        knf knfVarS2;
        knf knfVarS3;
        gls glsVarB;
        this.b = linkedHashMap;
        if (list.isEmpty()) {
            return bb20.c(b96.j(j), b96.i(j));
        }
        boolean zF = b96.f(j);
        String str = eg9.j;
        if (zF) {
            eg9Var = eg9.d(b96.h(j));
        } else {
            eg9Var = new eg9(str);
            int iJ = b96.j(j);
            if (iJ >= 0) {
                eg9Var.c = iJ;
            }
        }
        r5x r5xVar = this.e;
        e86 e86Var = r5xVar.f;
        HashMap map = r5xVar.d;
        HashMap map2 = r5xVar.c;
        e86 e86Var2 = r5xVar.f;
        e86Var.e0 = eg9Var;
        if (b96.e(j)) {
            eg9Var2 = eg9.d(b96.g(j));
        } else {
            eg9Var2 = new eg9(str);
            int i = b96.i(j);
            if (i >= 0) {
                eg9Var2.c = i;
            }
        }
        e86Var2.f0 = eg9Var2;
        eg9 eg9Var3 = e86Var2.e0;
        x86 x86Var = this.a;
        eg9Var3.a(x86Var, 0);
        byte b = 1;
        e86Var2.f0.a(x86Var, 1);
        r5xVar.l = j;
        r5xVar.b = !(huhVar == huh.Rtl);
        this.b.clear();
        this.c.clear();
        this.d.clear();
        ArrayList arrayList = n86Var.g;
        if (n86Var.e || list.size() != arrayList.size()) {
            it = map2.keySet().iterator();
            while (it.hasNext()) {
                ((gls) map2.get(it.next())).a().E();
            }
            map2.clear();
            map2.put(0, e86Var2);
            map.clear();
            r5xVar.e.clear();
            r5xVar.h.clear();
            r5xVar.j = true;
            n86Var.g.clear();
            n86Var.d.d(Unit.a, n86Var.f, new w04(list, n86Var, r5xVar, b));
            n86Var.e = false;
            cvt.p(r5xVar, list);
            x86Var.u0.clear();
            e86Var2.e0.a(x86Var, 0);
            e86Var2.f0.a(x86Var, 1);
            for (Object obj : map.keySet()) {
                knfVarS3 = ((inf) map.get(obj)).s();
                if (knfVarS3 == null) {
                    glsVarB = (gls) map2.get(obj);
                    if (glsVarB == null) {
                        glsVarB = r5xVar.b(obj);
                    }
                    glsVarB.b(knfVarS3);
                }
            }
            for (Object obj2 : map2.keySet()) {
                glsVar3 = (gls) map2.get(obj2);
                if (glsVar3 == e86Var2 && (glsVar3.c() instanceof inf) && (knfVarS2 = ((inf) glsVar3.c()).s()) != null) {
                    gls glsVarB2 = (gls) map2.get(obj2);
                    if (glsVarB2 == null) {
                        glsVarB2 = r5xVar.b(obj2);
                    }
                    glsVarB2.b(knfVarS2);
                }
            }
            it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                glsVar2 = (gls) map2.get(it2.next());
                if (glsVar2 != e86Var2) {
                    w86 w86VarA2 = glsVar2.a();
                    w86VarA2.k0 = glsVar2.getKey().toString();
                    w86VarA2.V = null;
                    if (glsVar2.c() instanceof ndf) {
                        glsVar2.apply();
                    }
                    x86Var.W(w86VarA2);
                } else {
                    glsVar2.b(x86Var);
                }
            }
            it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                infVar2 = (inf) map.get(it3.next());
                if (infVar2.s() != null) {
                    it5 = infVar2.m0.iterator();
                    while (it5.hasNext()) {
                        infVar2.s().W(((gls) map2.get(it5.next())).a());
                    }
                    infVar2.apply();
                } else {
                    infVar2.apply();
                }
            }
            it4 = map2.keySet().iterator();
            while (it4.hasNext()) {
                glsVar = (gls) map2.get(it4.next());
                if (glsVar == e86Var2 && (glsVar.c() instanceof inf) && (knfVarS = (infVar = (inf) glsVar.c()).s()) != null) {
                    for (Object obj3 : infVar.m0) {
                        gls glsVar4 = (gls) map2.get(obj3);
                        if (glsVar4 != null) {
                            knfVarS.W(glsVar4.a());
                        } else if (obj3 instanceof gls) {
                            knfVarS.W(((gls) obj3).a());
                        } else {
                            System.out.println("couldn't find reference for " + obj3);
                        }
                    }
                    glsVar.apply();
                }
            }
            for (Object obj4 : map2.keySet()) {
                gls glsVar5 = (gls) map2.get(obj4);
                glsVar5.apply();
                w86VarA = glsVar5.a();
                if (w86VarA == null && obj4 != null) {
                    w86VarA.k = obj4.toString();
                }
            }
        } else {
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object objR = ((znk) list.get(i2)).r();
                    if (!Intrinsics.f(objR instanceof v76 ? (v76) objR : null, arrayList.get(i2))) {
                        break;
                    }
                    i2++;
                } else {
                    cvt.p(r5xVar, list);
                }
            }
            it = map2.keySet().iterator();
            while (it.hasNext()) {
                ((gls) map2.get(it.next())).a().E();
            }
            map2.clear();
            map2.put(0, e86Var2);
            map.clear();
            r5xVar.e.clear();
            r5xVar.h.clear();
            r5xVar.j = true;
            n86Var.g.clear();
            n86Var.d.d(Unit.a, n86Var.f, new w04(list, n86Var, r5xVar, b));
            n86Var.e = false;
            cvt.p(r5xVar, list);
            x86Var.u0.clear();
            e86Var2.e0.a(x86Var, 0);
            e86Var2.f0.a(x86Var, 1);
            while (r0.hasNext()) {
                knfVarS3 = ((inf) map.get(obj)).s();
                if (knfVarS3 == null) {
                    glsVarB = (gls) map2.get(obj);
                    if (glsVarB == null) {
                        glsVarB = r5xVar.b(obj);
                    }
                    glsVarB.b(knfVarS3);
                }
            }
            while (r0.hasNext()) {
                glsVar3 = (gls) map2.get(obj2);
                if (glsVar3 == e86Var2) {
                }
            }
            it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                glsVar2 = (gls) map2.get(it2.next());
                if (glsVar2 != e86Var2) {
                    w86 w86VarA3 = glsVar2.a();
                    w86VarA3.k0 = glsVar2.getKey().toString();
                    w86VarA3.V = null;
                    if (glsVar2.c() instanceof ndf) {
                        glsVar2.apply();
                    }
                    x86Var.W(w86VarA3);
                } else {
                    glsVar2.b(x86Var);
                }
            }
            it3 = map.keySet().iterator();
            while (it3.hasNext()) {
                infVar2 = (inf) map.get(it3.next());
                if (infVar2.s() != null) {
                    it5 = infVar2.m0.iterator();
                    while (it5.hasNext()) {
                        infVar2.s().W(((gls) map2.get(it5.next())).a());
                    }
                    infVar2.apply();
                } else {
                    infVar2.apply();
                }
            }
            it4 = map2.keySet().iterator();
            while (it4.hasNext()) {
                glsVar = (gls) map2.get(it4.next());
                if (glsVar == e86Var2) {
                }
            }
            while (r0.hasNext()) {
                gls glsVar6 = (gls) map2.get(obj4);
                glsVar6.apply();
                w86VarA = glsVar6.a();
                if (w86VarA == null) {
                }
            }
        }
        x86Var.T(b96.h(j));
        x86Var.O(b96.g(j));
        x86Var.v0.O(x86Var);
        x86Var.H0 = 257;
        xci.q = x86Var.d0(512);
        x86Var.b0(x86Var.H0, 0, 0, 0, 0, 0, 0);
        return bb20.c(x86Var.s(), x86Var.m());
    }

    @Override // defpackage.e83
    public final void a() {
    }
}
