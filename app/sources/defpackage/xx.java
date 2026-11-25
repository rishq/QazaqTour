package defpackage;

import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xx implements mok {
    public static final xx b = new xx(0);
    public static final xx c = new xx(1);
    public static final xx d = new xx(2);
    public static final xx e = new xx(3);
    public static final xx f = new xx(4);
    public static final xx g = new xx(5);
    public static final xx h = new xx(6);
    public static final xx i = new xx(7);
    public static final xx j = new xx(8);
    public static final xx k = new xx(9);
    public static final xx l = new xx(10);
    public static final xx m = new xx(11);
    public final /* synthetic */ byte a;

    public /* synthetic */ xx(byte b2) {
        this.a = b2;
    }

    public static final void f(ArrayList arrayList, cls clsVar, ook ookVar, ArrayList arrayList2, ArrayList arrayList3, cls clsVar2, ArrayList arrayList4, cls clsVar3, cls clsVar4) {
        if (!arrayList.isEmpty()) {
            clsVar.b = ookVar.N(12.0f) + clsVar.b;
        }
        arrayList.add(0, CollectionsKt.M0(arrayList2));
        arrayList3.add(Integer.valueOf(clsVar2.b));
        arrayList4.add(Integer.valueOf(clsVar.b));
        clsVar.b += clsVar2.b;
        clsVar3.b = Math.max(clsVar3.b, clsVar4.b);
        arrayList2.clear();
        clsVar4.b = 0;
        clsVar2.b = 0;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:214:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:223:0x05e2  */
    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j2) {
        Object obj;
        Object obj2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Integer numValueOf;
        ArrayList arrayList;
        int iN;
        int iMax;
        long j3 = j2;
        float f2 = 8.0f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                List list2 = list;
                int size = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size) {
                        obj = list.get(i5);
                        if (!Intrinsics.f(hzg.x((znk) obj), LinkHeader.Parameters.Title)) {
                            i5++;
                        }
                    } else {
                        obj = null;
                    }
                }
                znk znkVar = (znk) obj;
                jdq jdqVarS = znkVar != null ? znkVar.S(b96.a(j3, 0, 0, 0, 0, 11)) : null;
                int size2 = list2.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        obj2 = list.get(i6);
                        if (!Intrinsics.f(hzg.x((znk) obj2), ContentType.Text.TYPE)) {
                            i6++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                znk znkVar2 = (znk) obj2;
                jdq jdqVarS2 = znkVar2 != null ? znkVar2.S(b96.a(j2, 0, 0, 0, 0, 11)) : null;
                int iMax2 = Math.max(jdqVarS != null ? jdqVarS.b : 0, jdqVarS2 != null ? jdqVarS2.b : 0);
                if (jdqVarS == null) {
                    iIntValue = 0;
                } else {
                    int iZ = jdqVarS.Z(dz.a);
                    Integer numValueOf2 = iZ == Integer.MIN_VALUE ? null : Integer.valueOf(iZ);
                    if (numValueOf2 != null) {
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                if (jdqVarS == null) {
                    iIntValue2 = 0;
                } else {
                    int iZ2 = jdqVarS.Z(dz.b);
                    Integer numValueOf3 = iZ2 == Integer.MIN_VALUE ? null : Integer.valueOf(iZ2);
                    if (numValueOf3 != null) {
                        iIntValue2 = numValueOf3.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                }
                int iC0 = ookVar.C0(zx.c) - iIntValue;
                if (jdqVarS2 == null) {
                    iIntValue3 = 0;
                } else {
                    int iZ3 = jdqVarS2.Z(dz.a);
                    Integer numValueOf4 = iZ3 == Integer.MIN_VALUE ? null : Integer.valueOf(iZ3);
                    if (numValueOf4 != null) {
                        iIntValue3 = numValueOf4.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                }
                int iC1 = jdqVarS == null ? ookVar.C0(zx.e) : ookVar.C0(zx.d);
                int i7 = jdqVarS != null ? jdqVarS.c + iC0 : 0;
                int i8 = jdqVarS == null ? iC1 - iIntValue3 : (iIntValue2 == 0 ? i7 - iIntValue3 : (iC0 + iIntValue2) - iIntValue3) + iC1;
                if (jdqVarS2 != null) {
                    int i9 = jdqVarS2.c;
                    i2 = iIntValue2 == 0 ? (i9 + iC1) - iIntValue3 : ((i9 + iC1) - iIntValue3) - ((jdqVarS != null ? jdqVarS.c : 0) - iIntValue2);
                }
                return ook.w0(ookVar, iMax2, i7 + i2, new wx(jdqVarS, iC0, jdqVarS2, i8, (byte) 0));
            case 1:
                list.getClass();
                long jA = b96.a(j2, 0, 0, 0, 0, 10);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = new ykk(list).iterator();
                int i10 = 0;
                while (true) {
                    ListIterator listIterator = ((eet) it).b;
                    if (listIterator.hasPrevious()) {
                        jdq jdqVarS3 = ((znk) listIterator.previous()).S(jA);
                        if (jdqVarS3.c + i10 <= b96.g(j2)) {
                            arrayList2.add(jdqVarS3);
                            i10 += jdqVarS3.c;
                        }
                    }
                }
                return ook.w0(ookVar, b96.h(j2), b96.g(j2), new bz0(j2, arrayList2, i2 == true ? (byte) 1 : (byte) 0));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size3 = list.size();
                int iJ = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size3; i12++) {
                    jdq jdqVarS4 = ((znk) list.get(i12)).S(j3);
                    iJ = Math.max(iJ, jdqVarS4.b);
                    i11 = Math.max(i11, jdqVarS4.c);
                    arrayList3.add(jdqVarS4);
                }
                if (list.isEmpty()) {
                    iJ = b96.j(j3);
                    i11 = b96.i(j3);
                }
                return ook.w0(ookVar, iJ, i11, new m51(arrayList3, (byte) 0));
            case 3:
                int size4 = list.size();
                if (size4 == 0) {
                    return ook.w0(ookVar, 0, 0, qa0.s);
                }
                if (size4 == 1) {
                    jdq jdqVarS5 = ((znk) list.get(0)).S(j3);
                    return ook.w0(ookVar, jdqVarS5.b, jdqVarS5.c, new l31(jdqVarS5, (byte) 1));
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                int iMax3 = 0;
                int iMax4 = 0;
                for (int i13 = 0; i13 < size5; i13++) {
                    jdq jdqVarS6 = ((znk) list.get(i13)).S(j3);
                    iMax3 = Math.max(iMax3, jdqVarS6.b);
                    iMax4 = Math.max(iMax4, jdqVarS6.c);
                    arrayList4.add(jdqVarS6);
                }
                return ook.w0(ookVar, iMax3, iMax4, new m51(arrayList4, (byte) 1));
            case 4:
                ArrayList arrayList5 = new ArrayList(list.size());
                int size6 = list.size();
                for (int i14 = 0; i14 < size6; i14++) {
                    arrayList5.add(((znk) list.get(i14)).S(j3));
                }
                return ook.w0(ookVar, b96.h(j3), b96.g(j3), new xf1(arrayList5, (byte) 0));
            case 5:
                return ook.w0(ookVar, b96.j(j3), b96.i(j3), new wd1((byte) 29));
            case 6:
                list.getClass();
                return ook.w0(ookVar, b96.j(j3), b96.i(j3), new y92((byte) 9));
            case 7:
                list.getClass();
                jdq jdqVarS7 = ((znk) CollectionsKt.U(list)).S(j3);
                return ook.w0(ookVar, jdqVarS7.b, jdqVarS7.c, new c53(jdqVarS7, (byte) 6));
            case 8:
                list.getClass();
                List list3 = list;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(((znk) it2.next()).S(j3));
                }
                Iterator it3 = CollectionsKt.Q(1, arrayList6).iterator();
                double d2 = 0.0d;
                while (it3.hasNext()) {
                    d2 += ((double) ((jdq) it3.next()).b) * 0.5625d;
                }
                jdq jdqVar = (jdq) CollectionsKt.firstOrNull(arrayList6);
                double d3 = d2 + ((double) (jdqVar != null ? jdqVar.b : 0));
                Iterator it4 = arrayList6.iterator();
                if (!it4.hasNext()) {
                    ea20.f();
                    return null;
                }
                int i15 = ((jdq) it4.next()).c;
                while (it4.hasNext()) {
                    int i16 = ((jdq) it4.next()).c;
                    if (i15 < i16) {
                        i15 = i16;
                    }
                }
                return ook.w0(ookVar, (int) d3, i15, new xf1(arrayList6, (byte) 5));
            case 9:
                ArrayList arrayList7 = new ArrayList(list.size());
                int size7 = list.size();
                int iZ4 = Integer.MIN_VALUE;
                int iZ5 = Integer.MIN_VALUE;
                int iMax5 = 0;
                for (int i17 = 0; i17 < size7; i17++) {
                    jdq jdqVarS8 = ((znk) list.get(i17)).S(j3);
                    arrayList7.add(jdqVarS8);
                    g0g g0gVar = dz.a;
                    if (jdqVarS8.Z(g0gVar) != Integer.MIN_VALUE && (iZ4 == Integer.MIN_VALUE || jdqVarS8.Z(g0gVar) < iZ4)) {
                        iZ4 = jdqVarS8.Z(g0gVar);
                    }
                    g0g g0gVar2 = dz.b;
                    if (jdqVarS8.Z(g0gVar2) != Integer.MIN_VALUE && (iZ5 == Integer.MIN_VALUE || jdqVarS8.Z(g0gVar2) > iZ5)) {
                        iZ5 = jdqVarS8.Z(g0gVar2);
                    }
                    iMax5 = Math.max(iMax5, jdqVarS8.c);
                }
                int iMax6 = Math.max(ookVar.N((iZ4 == iZ5 || !(iZ4 != Integer.MIN_VALUE && iZ5 != Integer.MIN_VALUE)) ? 48.0f : 68.0f), iMax5);
                return ook.w0(ookVar, b96.h(j3), iMax6, new vj7(arrayList7, iMax6, (byte) 3));
            case 10:
                return ook.w0(ookVar, b96.j(j3), b96.i(j3), new o0x((byte) 24));
            case 11:
                list.getClass();
                int iN2 = ookVar.N(y29.D);
                List list4 = list;
                ArrayList arrayList8 = new ArrayList(jz4.q(10, list4));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(((znk) it5.next()).S(b96.a(j2, 0, 0, 0, 0, 14)));
                }
                Iterator it6 = arrayList8.iterator();
                if (it6.hasNext()) {
                    numValueOf = Integer.valueOf(((jdq) it6.next()).c);
                    while (it6.hasNext()) {
                        Integer numValueOf5 = Integer.valueOf(((jdq) it6.next()).c);
                        if (numValueOf.compareTo(numValueOf5) < 0) {
                            numValueOf = numValueOf5;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                return ook.w0(ookVar, b96.h(j2), numValueOf != null ? numValueOf.intValue() : 0, new ta5(iN2, j2, arrayList8));
            case 12:
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                cls clsVar = new cls();
                cls clsVar2 = new cls();
                ArrayList arrayList12 = new ArrayList();
                cls clsVar3 = new cls();
                cls clsVar4 = new cls();
                long jB = e96.b(0, b96.h(j2), 0, 0, 13);
                int size8 = list.size();
                while (i4 < size8) {
                    jdq jdqVarS9 = ((znk) list.get(i4)).S(jB);
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList13 = arrayList9;
                        if (ookVar.N(f2) + clsVar3.b + jdqVarS9.b <= b96.h(j2)) {
                            arrayList9 = arrayList13;
                        } else {
                            arrayList9 = arrayList13;
                            f(arrayList9, clsVar2, ookVar, arrayList12, arrayList10, clsVar4, arrayList11, clsVar, clsVar3);
                        }
                    }
                    if (!arrayList12.isEmpty()) {
                        clsVar3.b = ookVar.N(8.0f) + clsVar3.b;
                    }
                    arrayList12.add(jdqVarS9);
                    clsVar3.b += jdqVarS9.b;
                    clsVar4.b = Math.max(clsVar4.b, jdqVarS9.c);
                    i4++;
                    f2 = 8.0f;
                    arrayList9 = arrayList9;
                }
                ArrayList arrayList14 = arrayList9;
                if (arrayList12.isEmpty()) {
                    arrayList = arrayList14;
                } else {
                    arrayList = arrayList14;
                    f(arrayList, clsVar2, ookVar, arrayList12, arrayList10, clsVar4, arrayList11, clsVar, clsVar3);
                }
                int iH = b96.h(j2) != Integer.MAX_VALUE ? b96.h(j2) : Math.max(clsVar.b, b96.j(j2));
                return ook.w0(ookVar, iH, Math.max(clsVar2.b, b96.i(j2)), new ur((Object) arrayList, (Object) ookVar, iH, (Object) arrayList11, (byte) 1));
            default:
                int size9 = list.size();
                int i18 = 0;
                while (i18 < size9) {
                    znk znkVar3 = (znk) list.get(i18);
                    if (Intrinsics.f(hzg.x(znkVar3), "action")) {
                        final jdq jdqVarS10 = znkVar3.S(j3);
                        int iH2 = (b96.h(j3) - jdqVarS10.b) - ookVar.N(8.0f);
                        int iJ2 = b96.j(j3);
                        if (iH2 >= iJ2) {
                            iJ2 = iH2;
                        }
                        int size10 = list.size();
                        int i19 = 0;
                        while (i19 < size10) {
                            znk znkVar4 = (znk) list.get(i19);
                            if (Intrinsics.f(hzg.x(znkVar4), ContentType.Text.TYPE)) {
                                final jdq jdqVarS11 = znkVar4.S(b96.a(j3, 0, iJ2, 0, 0, 9));
                                g0g g0gVar3 = dz.a;
                                int iZ6 = jdqVarS11.Z(g0gVar3);
                                int iZ7 = jdqVarS11.Z(dz.b);
                                boolean z = iZ6 == iZ7 || !(iZ6 != Integer.MIN_VALUE && iZ7 != Integer.MIN_VALUE);
                                final int iH3 = b96.h(j2) - jdqVarS10.b;
                                if (z) {
                                    iMax = Math.max(ookVar.N(48.0f), jdqVarS10.c);
                                    iN = (iMax - jdqVarS11.c) / 2;
                                    int iZ8 = jdqVarS10.Z(g0gVar3);
                                    if (iZ8 != Integer.MIN_VALUE) {
                                        i3 = (iZ6 + iN) - iZ8;
                                    }
                                } else {
                                    iN = ookVar.N(30.0f) - iZ6;
                                    iMax = Math.max(ookVar.N(68.0f), jdqVarS11.c + iN);
                                    i3 = (iMax - jdqVarS10.c) / 2;
                                }
                                final int i20 = iN;
                                final int i21 = i3;
                                return ook.w0(ookVar, b96.h(j2), iMax, new Function1() { // from class: tow
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        idq idqVar = (idq) obj3;
                                        idqVar.r(jdqVarS11, 0, i20, 0.0f);
                                        idqVar.r(jdqVarS10, iH3, i21, 0.0f);
                                        return Unit.a;
                                    }
                                });
                            }
                            i19++;
                            j3 = j2;
                        }
                        ioi.c("Collection contains no element matching the predicate.");
                        lr6.f();
                        return null;
                    }
                    i18++;
                    j3 = j2;
                }
                ioi.c("Collection contains no element matching the predicate.");
                lr6.f();
                return null;
        }
    }
}
