package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u1b {
    public static ArrayList b(r0u r0uVar) {
        List listY = mbj.Y(r0uVar.d);
        ArrayList arrayList = new ArrayList(jz4.q(10, listY));
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(((b1u) it.next()).c());
        }
        return arrayList;
    }

    public static List c(r0u r0uVar) {
        vie vieVarI0;
        vie vieVarI1;
        List list = r0uVar.d;
        cci cciVar = (cci) CollectionsKt.firstOrNull(list);
        if (cciVar == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        double[] dArr = (double[]) w52.x(cciVar.a.a);
        if (dArr != null && (vieVarI1 = x2j.i0(dArr)) != null) {
            arrayList.add(vieVarI1);
        }
        if (list.size() > 1) {
            cciVar = (cci) CollectionsKt.d0(list);
        }
        double[] dArr2 = (double[]) w52.K(cciVar.a.a);
        if (dArr2 != null && (vieVarI0 = x2j.i0(dArr2)) != null) {
            arrayList.add(vieVarI0);
        }
        return arrayList;
    }

    public static br7 d(r0u r0uVar) {
        r0uVar.getClass();
        if (r0uVar.d.isEmpty()) {
            return new br7(-1, isg.c0(y9a.b));
        }
        tfg tfgVarC0 = isg.c0(e(b(r0uVar)));
        List list = tfgVarC0.b;
        return new br7(list.isEmpty() ? -1 : list.size() - 1, tfgVarC0);
    }

    public static ArrayList e(List list) {
        a1u a1uVar;
        y0u y0uVar;
        z0u z0uVar;
        a1u a1uVar2;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new w0u((vie) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        if (arrayList2.size() == 1) {
            b1u b1uVar = (b1u) arrayList2.get(0);
            uos uosVar = tos.a;
            ceh cehVarB = uosVar.b(a1u.class);
            if (cehVarB.equals(uosVar.b(w0u.class))) {
                a1uVar2 = (a1u) new w0u(b1uVar.c());
            } else if (cehVarB.equals(uosVar.b(x0u.class))) {
                a1uVar2 = (a1u) new x0u(b1uVar.c());
            } else if (cehVarB.equals(uosVar.b(a1u.class))) {
                a1uVar2 = new a1u(b1uVar.c());
            } else if (cehVarB.equals(uosVar.b(y0u.class))) {
                a1uVar2 = (a1u) new y0u(b1uVar.c());
            } else {
                if (!cehVarB.equals(uosVar.b(z0u.class))) {
                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar.b(a1u.class).A()));
                    return null;
                }
                a1uVar2 = (a1u) new z0u(b1uVar.c());
            }
            arrayList2.set(0, a1uVar2);
            return arrayList2;
        }
        b1u b1uVar2 = (b1u) CollectionsKt.firstOrNull(arrayList2);
        vie vieVarC = b1uVar2 != null ? b1uVar2.c() : null;
        b1u b1uVar3 = (b1u) CollectionsKt.f0(arrayList2);
        if (Intrinsics.f(vieVarC, b1uVar3 != null ? b1uVar3.c() : null)) {
            int size = arrayList2.size() - 1;
            b1u b1uVar4 = (b1u) u.f(1, arrayList2);
            uos uosVar2 = tos.a;
            ceh cehVarB2 = uosVar2.b(z0u.class);
            if (cehVarB2.equals(uosVar2.b(w0u.class))) {
                z0uVar = (z0u) new w0u(b1uVar4.c());
            } else if (cehVarB2.equals(uosVar2.b(x0u.class))) {
                z0uVar = (z0u) new x0u(b1uVar4.c());
            } else if (cehVarB2.equals(uosVar2.b(a1u.class))) {
                z0uVar = (z0u) new a1u(b1uVar4.c());
            } else if (cehVarB2.equals(uosVar2.b(y0u.class))) {
                z0uVar = (z0u) new y0u(b1uVar4.c());
            } else {
                if (!cehVarB2.equals(uosVar2.b(z0u.class))) {
                    k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar2.b(z0u.class).A()));
                    return null;
                }
                z0uVar = new z0u(b1uVar4.c());
            }
            arrayList2.set(size, z0uVar);
            return arrayList2;
        }
        b1u b1uVar5 = (b1u) arrayList2.get(0);
        uos uosVar3 = tos.a;
        ceh cehVarB3 = uosVar3.b(a1u.class);
        if (cehVarB3.equals(uosVar3.b(w0u.class))) {
            a1uVar = (a1u) new w0u(b1uVar5.c());
        } else if (cehVarB3.equals(uosVar3.b(x0u.class))) {
            a1uVar = (a1u) new x0u(b1uVar5.c());
        } else if (cehVarB3.equals(uosVar3.b(a1u.class))) {
            a1uVar = new a1u(b1uVar5.c());
        } else if (cehVarB3.equals(uosVar3.b(y0u.class))) {
            a1uVar = (a1u) new y0u(b1uVar5.c());
        } else {
            if (!cehVarB3.equals(uosVar3.b(z0u.class))) {
                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(a1u.class).A()));
                return null;
            }
            a1uVar = (a1u) new z0u(b1uVar5.c());
        }
        arrayList2.set(0, a1uVar);
        int size2 = arrayList2.size() - 1;
        b1u b1uVar6 = (b1u) u.f(1, arrayList2);
        ceh cehVarB4 = uosVar3.b(y0u.class);
        if (cehVarB4.equals(uosVar3.b(w0u.class))) {
            y0uVar = (y0u) new w0u(b1uVar6.c());
        } else if (cehVarB4.equals(uosVar3.b(x0u.class))) {
            y0uVar = (y0u) new x0u(b1uVar6.c());
        } else if (cehVarB4.equals(uosVar3.b(a1u.class))) {
            y0uVar = (y0u) new a1u(b1uVar6.c());
        } else if (cehVarB4.equals(uosVar3.b(y0u.class))) {
            y0uVar = new y0u(b1uVar6.c());
        } else {
            if (!cehVarB4.equals(uosVar3.b(z0u.class))) {
                k530.l(rr4.l("Unsupported RouteHandle type: ", uosVar3.b(y0u.class).A()));
                return null;
            }
            y0uVar = (y0u) new z0u(b1uVar6.c());
        }
        arrayList2.set(size2, y0uVar);
        return arrayList2;
    }

    public final List a(List list) {
        int i;
        int i2;
        List listT0;
        double d;
        list.getClass();
        char c = 1;
        if (list.size() != 1) {
            return list;
        }
        cci cciVar = (cci) CollectionsKt.U(list);
        cuq cuqVar = cciVar.a;
        boolean z = cciVar.b;
        cuqVar.getClass();
        double dG = xih.g(x2j.Z(x2j.k0(cuqVar.a)));
        if (dG >= 0.0d && dG <= 1.0d) {
            i = 2;
        } else if (dG >= 1.0d && dG <= 25.0d) {
            i = 4;
        } else {
            if (dG < 25.0d || dG > Double.MAX_VALUE) {
                k530.f("Invalid distance");
                return null;
            }
            i = 6;
        }
        int i3 = i + 1;
        cuq cuqVar2 = cciVar.a;
        double[][] dArr = cuqVar2.a;
        guq guqVar = cuqVar2.b;
        List listX = w52.X(dArr);
        if (listX.size() < 2) {
            k530.f("Polyline must have at least two points");
            return null;
        }
        boolean zEquals = Arrays.equals((double[]) CollectionsKt.U(listX), (double[]) CollectionsKt.d0(listX));
        List listR = zEquals ? CollectionsKt.R(1, listX) : listX;
        List listW = listR;
        for (double d2 = 0.001d; d2 < 0.5d && listW.size() > i3; d2 += 0.001d) {
            listW = zi3.w(d2, listR);
        }
        if (listW.size() > 2) {
            if (zEquals && Arrays.equals((double[]) CollectionsKt.d0(listW), (double[]) CollectionsKt.d0(listR))) {
                i2 = 1;
                listT0 = CollectionsKt.t0(CollectionsKt.R(1, listW), CollectionsKt.d0(listX));
            } else {
                i2 = 1;
                listT0 = listW;
            }
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            for (double[] dArr2 : CollectionsKt.Q(i2, listT0)) {
                int i5 = i4 + 1;
                Iterator it = listX.subList(i5, listX.size()).iterator();
                int i6 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    if (Arrays.equals((double[]) it.next(), dArr2)) {
                        break;
                    }
                    i6++;
                }
                if (i6 != -1) {
                    int i7 = i5 + i6;
                    arrayList.add(listX.subList(i4, i7 + 1));
                    i4 = i7;
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new cci(new cuq((double[][]) ((List) it2.next()).toArray(new double[0][]), guqVar), z, null));
            }
            return arrayList2;
        }
        double[][] dArr3 = cuqVar2.a;
        if (dArr3.length < 2) {
            k530.f("Polyline must have at least two points");
            return null;
        }
        int length = dArr3.length;
        double dSqrt = 0.0d;
        for (int i8 = 1; i8 < length; i8++) {
            double[] dArr4 = dArr3[i8 - 1];
            double[] dArr5 = dArr3[i8];
            double d3 = dArr5[0] - dArr4[0];
            double d4 = dArr5[1] - dArr4[1];
            dSqrt += Math.sqrt((d4 * d4) + (d3 * d3));
        }
        double d5 = dSqrt / ((double) i);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListL = iz4.l(dArr3[0]);
        int length2 = dArr3.length;
        int i9 = 1;
        double d6 = 0.0d;
        while (i9 < length2) {
            double[] dArr6 = dArr3[i9 - 1];
            char c2 = c;
            double[] dArr7 = dArr3[i9];
            double d7 = dArr7[0] - dArr6[0];
            double d8 = dArr7[c2] - dArr6[c2];
            double dSqrt2 = Math.sqrt((d8 * d8) + (d7 * d7));
            while (true) {
                d = d6 + dSqrt2;
                if (d >= d5) {
                    double d9 = d5 - d6;
                    double d10 = d9 / dSqrt2;
                    double d11 = dArr6[0];
                    double dA = phd.a(dArr7[0], d11, d10, d11);
                    double d12 = dArr6[c2];
                    double dA2 = phd.a(dArr7[c2], d12, d10, d12);
                    double[] dArr8 = new double[2];
                    dArr8[0] = dA;
                    dArr8[c2] = dA2;
                    arrayListL.add(dArr8);
                    arrayList3.add(arrayListL);
                    arrayListL = iz4.l(dArr8);
                    dSqrt2 -= d9;
                    d6 = 0.0d;
                }
            }
            arrayListL.add(dArr7);
            i9++;
            c = c2;
            d6 = d;
        }
        if (!arrayListL.isEmpty() && arrayList3.size() < i) {
            arrayList3.add(arrayListL);
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new cci(new cuq((double[][]) ((List) it3.next()).toArray(new double[0][]), guqVar), z, null));
        }
        return arrayList4;
    }
}
