package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xfd implements ycl, fdu {
    public final i42 a;
    public final l42 b;
    public final float c;
    public final dz6 d;
    public final float e;
    public final int f;
    public final int g;
    public final ufd h;

    public xfd(i42 i42Var, l42 l42Var, float f, dz6 dz6Var, float f2, int i, int i2, ufd ufdVar) {
        this.a = i42Var;
        this.b = l42Var;
        this.c = f;
        this.d = dz6Var;
        this.e = f2;
        this.f = i;
        this.g = i2;
        this.h = ufdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int k(List list, int i, int i2, int i3, int i4, int i5, ufd ufdVar) {
        long jA;
        int i6 = 0;
        if (list.isEmpty()) {
            jA = gug.a(0, 0);
        } else {
            int i7 = Integer.MAX_VALUE;
            c41 c41Var = new c41(i4, ufdVar, e96.a(0, i, 0, Integer.MAX_VALUE), i5, i2, i3);
            znk znkVar = (znk) CollectionsKt.W(0, list);
            int iB = znkVar != null ? znkVar.B(i) : 0;
            int iG = znkVar != null ? znkVar.G(iB) : 0;
            int i8 = 0;
            if (c41Var.h(list.size() > 1, 0, gug.a(i, Integer.MAX_VALUE), znkVar == null ? null : new gug(gug.a(iG, iB)), 0, 0, 0, false, false).c) {
                gug gugVarA = ufdVar.a(0, 0, znkVar != null);
                jA = gug.a(gugVarA != null ? (int) (gugVarA.a & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i9 = i;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i10 < size) {
                    int i15 = i9 - iG;
                    int i16 = i10 + 1;
                    int iMax = Math.max(i14, iB);
                    znk znkVar2 = (znk) CollectionsKt.W(i16, list);
                    int iB2 = znkVar2 != null ? znkVar2.B(i) : i6;
                    int iG2 = znkVar2 != null ? znkVar2.G(iB2) + i2 : i6;
                    int i17 = i16 - i12;
                    boolean z = i10 + 2 < list.size() ? 1 : i6;
                    int i18 = i13;
                    int i19 = iB2;
                    int i20 = iG2;
                    qop qopVarH = c41Var.h(z, i17, gug.a(i15, i7), znkVar2 == null ? null : new gug(gug.a(iG2, iB2)), i18, i8, iMax, false, false);
                    if (qopVarH.b) {
                        int i21 = iMax + i3 + i8;
                        ofd ofdVarG = c41Var.g(qopVarH, znkVar2 != null, i18, i21, i15, i17);
                        int i22 = i20 - i2;
                        i13 = i18 + 1;
                        if (qopVarH.c) {
                            if (ofdVarG != null) {
                                long j = ofdVarG.c;
                                if (!ofdVarG.d) {
                                    i21 += ((int) (j & 4294967295L)) + i3;
                                }
                            }
                            i8 = i21;
                            i11 = i16;
                            break;
                        }
                        i12 = i16;
                        i8 = i21;
                        iG = i22;
                        i14 = 0;
                        i9 = i;
                    } else {
                        iG = i20;
                        i9 = i15;
                        i13 = i18;
                        i14 = iMax;
                    }
                    i10 = i16;
                    i11 = i10;
                    iB = i19;
                    i7 = Integer.MAX_VALUE;
                    i6 = 0;
                }
                jA = gug.a(i8 - i3, i11);
            }
        }
        return (int) (jA >> 32);
    }

    @Override // defpackage.ycl
    public final int a(azg azgVar, List list, int i) {
        List list2 = (List) CollectionsKt.W(1, list);
        znk znkVar = list2 != null ? (znk) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, list);
        this.h.b(znkVar, list3 != null ? (znk) CollectionsKt.firstOrNull(list3) : null, e96.b(0, 0, 0, i, 7));
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = y9a.b;
        }
        int iN = azgVar.N(this.c);
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iM = ((znk) list4.get(i2)).M(i) + iN;
            int i5 = i2 + 1;
            if (i5 - i3 == this.f || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iM) - iN);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iM;
            }
            i2 = i5;
        }
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ycl
    public final nok b(ook ookVar, List list, long j) {
        znk znkVar;
        znk znkVar2;
        gug gugVar;
        qop qopVar;
        ofd ofdVarG;
        int i;
        int i2;
        char c;
        znk znkVar3;
        znk znkVar4;
        gug gugVar2;
        gug gugVar3;
        qop qopVar2;
        long jA;
        long jA2;
        if (this.g != 0 && this.f != 0 && !((ArrayList) list).isEmpty()) {
            int iG = b96.g(j);
            ufd ufdVar = this.h;
            if (iG != 0 || ufdVar.a == rfd.Visible) {
                List list2 = (List) CollectionsKt.U(list);
                if (list2.isEmpty()) {
                    return ook.w0(ookVar, 0, 0, new awc((byte) 19));
                }
                boolean z = true;
                List list3 = (List) CollectionsKt.W(1, list);
                znk znkVar5 = list3 != null ? (znk) CollectionsKt.firstOrNull(list3) : null;
                List list4 = (List) CollectionsKt.W(2, list);
                znk znkVar6 = list4 != null ? (znk) CollectionsKt.firstOrNull(list4) : null;
                list2.size();
                ufdVar.getClass();
                rvh rvhVar = rvh.Horizontal;
                long jH0 = uq50.h0(uq50.x(10, uq50.w(j, rvhVar)), rvhVar);
                float f = 0.0f;
                if (znkVar5 != null) {
                    if (uq50.L(uq50.J(znkVar5)) == 0.0f) {
                        uq50.J(znkVar5);
                        jdq jdqVarS = znkVar5.S(jH0);
                        ufdVar.f = new gug(gug.a(jdqVarS.b0(), jdqVarS.a0()));
                        ufdVar.c = jdqVarS;
                        Unit unit = Unit.a;
                        jdqVarS.b0();
                        jdqVarS.a0();
                    } else {
                        znkVar5.B(znkVar5.G(Integer.MAX_VALUE));
                    }
                    ufdVar.b = znkVar5;
                } else {
                    f = 0.0f;
                    z = true;
                }
                if (znkVar6 != null) {
                    if (uq50.L(uq50.J(znkVar6)) == f) {
                        uq50.J(znkVar6);
                        jdq jdqVarS2 = znkVar6.S(jH0);
                        ufdVar.g = new gug(gug.a(jdqVarS2.b0(), jdqVarS2.a0()));
                        ufdVar.e = jdqVarS2;
                        Unit unit2 = Unit.a;
                        jdqVarS2.b0();
                        jdqVarS2.a0();
                    } else {
                        znkVar6.B(znkVar6.G(Integer.MAX_VALUE));
                    }
                    ufdVar.d = znkVar6;
                }
                Iterator it = list2.iterator();
                long jW = uq50.w(j, rvhVar);
                cil cilVar = new cil(new nok[16]);
                int iH = b96.h(jW);
                int iJ = b96.j(jW);
                int iG2 = b96.g(jW);
                jgl jglVar = lug.a;
                jgl jglVar2 = new jgl();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(ookVar.x0(this.c));
                int iCeil2 = (int) Math.ceil(ookVar.x0(this.e));
                long jA3 = e96.a(0, iH, 0, iG2);
                long jH1 = uq50.h0(uq50.x(14, jA3), rvhVar);
                els elsVar = new els();
                if (it.hasNext()) {
                    try {
                        znkVar = (znk) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                        znkVar = null;
                    }
                    znkVar2 = znkVar;
                } else {
                    znkVar2 = null;
                }
                if (znkVar2 != null) {
                    if (uq50.L(uq50.J(znkVar2)) == f) {
                        uq50.J(znkVar2);
                        jdq jdqVarS3 = znkVar2.S(jH1);
                        elsVar.b = jdqVarS3;
                        Unit unit3 = Unit.a;
                        jA2 = gug.a(jdqVarS3.b0(), jdqVarS3.a0());
                    } else {
                        int iG3 = znkVar2.G(Integer.MAX_VALUE);
                        jA2 = gug.a(iG3, znkVar2.B(iG3));
                    }
                    gugVar = new gug(jA2);
                } else {
                    it = it;
                    iJ = iJ;
                    gugVar = null;
                }
                Integer numValueOf = gugVar != null ? Integer.valueOf((int) (gugVar.a >> 32)) : null;
                Integer numValueOf2 = gugVar != null ? Integer.valueOf((int) (gugVar.a & 4294967295L)) : null;
                igl iglVar = new igl();
                igl iglVar2 = new igl();
                Integer num = numValueOf;
                kgl kglVar = new kgl();
                gug gugVar4 = gugVar;
                int i3 = this.f;
                ufd ufdVar2 = this.h;
                c41 c41Var = new c41(i3, ufdVar2, jW, this.g, iCeil, iCeil2);
                qop qopVarH = c41Var.h(it.hasNext(), 0, gug.a(iH, iG2), gugVar4, 0, 0, 0, false, false);
                int i4 = iCeil;
                if (qopVarH.c) {
                    qopVar = qopVarH;
                    ofdVarG = c41Var.g(qopVar, gugVar4 != null ? z : false, -1, 0, iH, 0);
                } else {
                    qopVar = qopVarH;
                    ofdVarG = null;
                }
                ofd ofdVar = ofdVarG;
                int i5 = iH;
                qop qopVar3 = qopVar;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                Integer num2 = numValueOf2;
                znk znkVar7 = znkVar2;
                int iMax = iJ;
                int i11 = iG2;
                int i12 = 0;
                while (!qopVar3.c && znkVar7 != null) {
                    num.getClass();
                    int iIntValue = num.intValue();
                    num2.getClass();
                    kgl kglVar2 = kglVar;
                    int i13 = i7 + iIntValue;
                    int iMax2 = Math.max(i6, num2.intValue());
                    int i14 = i5 - iIntValue;
                    int i15 = i12 + 1;
                    ufdVar2.getClass();
                    arrayList.add(znkVar7);
                    jglVar2.i(i12, elsVar.b);
                    znkVar7.r();
                    int i16 = i15 - i8;
                    if (it.hasNext()) {
                        try {
                            znkVar3 = (znk) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            znkVar3 = null;
                        }
                        znkVar4 = znkVar3;
                    } else {
                        znkVar4 = null;
                    }
                    elsVar.b = null;
                    if (znkVar4 != null) {
                        if (uq50.L(uq50.J(znkVar4)) == f) {
                            uq50.J(znkVar4);
                            jdq jdqVarS4 = znkVar4.S(jH1);
                            elsVar.b = jdqVarS4;
                            Unit unit4 = Unit.a;
                            jA = gug.a(jdqVarS4.b0(), jdqVarS4.a0());
                        } else {
                            int iG4 = znkVar4.G(Integer.MAX_VALUE);
                            jA = gug.a(iG4, znkVar4.B(iG4));
                        }
                        gugVar2 = new gug(jA);
                    } else {
                        elsVar = elsVar;
                        gugVar2 = null;
                    }
                    Integer numValueOf3 = gugVar2 != null ? Integer.valueOf(((int) (gugVar2.a >> 32)) + i4) : null;
                    Integer numValueOf4 = gugVar2 != null ? Integer.valueOf((int) (gugVar2.a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    long jA4 = gug.a(i14, i11);
                    if (gugVar2 == null) {
                        gugVar3 = null;
                    } else {
                        numValueOf3.getClass();
                        int iIntValue2 = numValueOf3.intValue();
                        numValueOf4.getClass();
                        gugVar3 = new gug(gug.a(iIntValue2, numValueOf4.intValue()));
                    }
                    qop qopVarH2 = c41Var.h(zHasNext, i16, jA4, gugVar3, i9, i10, iMax2, false, false);
                    int i17 = iMax2;
                    if (qopVarH2.b) {
                        int iMin = Math.min(Math.max(iMax, i13), iH);
                        int i18 = i10 + i17;
                        qopVar2 = qopVarH2;
                        c41 c41Var2 = c41Var;
                        ofd ofdVarG2 = c41Var2.g(qopVar2, gugVar2 != null ? z : false, i9, i18, i14, i16);
                        c41Var = c41Var2;
                        iglVar2.b(i17);
                        i11 = (iG2 - i18) - iCeil2;
                        iglVar.b(i15);
                        i9++;
                        i14 = iH;
                        numValueOf3 = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - i4) : null;
                        i8 = i15;
                        i10 = i18 + iCeil2;
                        i17 = 0;
                        i13 = 0;
                        iMax = iMin;
                        ofdVar = ofdVarG2;
                    } else {
                        qopVar2 = qopVarH2;
                    }
                    int i19 = i17;
                    i12 = i15;
                    i6 = i19;
                    znkVar7 = znkVar4;
                    elsVar = elsVar;
                    qopVar3 = qopVar2;
                    i5 = i14;
                    num2 = numValueOf4;
                    i7 = i13;
                    kglVar = kglVar2;
                    num = numValueOf3;
                }
                kgl kglVar3 = kglVar;
                if (ofdVar != null) {
                    long j2 = ofdVar.c;
                    arrayList.add(ofdVar.a);
                    jglVar2.i(arrayList.size() - 1, ofdVar.b);
                    int i20 = iglVar.b - 1;
                    if (ofdVar.d) {
                        iglVar2.i(i20, Math.max(iglVar2.e(i20), (int) (j2 & 4294967295L)));
                        iglVar.i(i20, iglVar.f() + 1);
                        Unit unit5 = Unit.a;
                    } else {
                        iglVar2.b((int) (j2 & 4294967295L));
                        iglVar.b(iglVar.f() + 1);
                    }
                }
                int size = arrayList.size();
                jdq[] jdqVarArr = new jdq[size];
                for (int i21 = 0; i21 < size; i21++) {
                    jdqVarArr[i21] = jglVar2.b(i21);
                }
                int i22 = iglVar.b;
                int[] iArr = new int[i22];
                int[] iArr2 = new int[i22];
                int[] iArr3 = iglVar.a;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (true) {
                    i = iMax;
                    if (i24 >= i22) {
                        break;
                    }
                    int i26 = iArr3[i24];
                    int iE = iglVar2.e(i24);
                    kgl kglVar4 = kglVar3;
                    if (kglVar4.c(i24)) {
                        c = 65535;
                    } else {
                        c = 65535;
                        iE = b96.g(jA3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : b96.g(jA3) - i25;
                    }
                    kglVar3 = kglVar4;
                    int i27 = i4;
                    nok nokVarB = uhj.B(this, i, b96.i(jA3), b96.h(jA3), iE, i27, ookVar, arrayList, jdqVarArr, i23, i26, iArr, i24);
                    int width = nokVarB.getWidth();
                    int iD = nokVarB.d();
                    iArr2[i24] = iD;
                    i25 += iD;
                    iMax = Math.max(i, width);
                    cilVar.c(nokVarB);
                    i24++;
                    i4 = i27;
                    i23 = i26;
                    iArr3 = iArr3;
                }
                if (cilVar.d == 0) {
                    i2 = 0;
                    i25 = 0;
                } else {
                    i2 = i;
                }
                l42 l42Var = this.b;
                int iN = ((cilVar.d - 1) * ookVar.N(l42Var.c())) + i25;
                int i28 = b96.i(jW);
                int iG5 = b96.g(jW);
                if (iN < i28) {
                    iN = i28;
                }
                if (iN <= iG5) {
                    iG5 = iN;
                }
                l42Var.m(ookVar, iG5, iArr2, iArr);
                int iJ2 = b96.j(jW);
                int iH2 = b96.h(jW);
                if (i2 < iJ2) {
                    i2 = iJ2;
                }
                if (i2 <= iH2) {
                    iH2 = i2;
                }
                return ook.w0(ookVar, iH2, iG5, new oq9((Object) cilVar, (byte) 29));
            }
        }
        return ook.w0(ookVar, 0, 0, new awc((byte) 18));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ycl
    public final int c(azg azgVar, List list, int i) {
        int i2;
        ufd ufdVar;
        int i3;
        int[] iArr;
        List list2;
        long jA;
        int i4;
        rfd rfdVar;
        int i5 = i;
        int i6 = 1;
        List list3 = (List) CollectionsKt.W(1, list);
        znk znkVar = list3 != null ? (znk) CollectionsKt.firstOrNull(list3) : null;
        List list4 = (List) CollectionsKt.W(2, list);
        int i7 = 0;
        this.h.b(znkVar, list4 != null ? (znk) CollectionsKt.firstOrNull(list4) : null, e96.b(0, 0, 0, i5, 7));
        List list5 = (List) CollectionsKt.firstOrNull(list);
        if (list5 == null) {
            list5 = y9a.b;
        }
        int iN = azgVar.N(this.c);
        int iN2 = azgVar.N(this.e);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr2 = new int[size];
        int size2 = list5.size();
        int[] iArr3 = new int[size2];
        List list6 = list5;
        int size3 = list6.size();
        for (int i8 = 0; i8 < size3; i8++) {
            znk znkVar2 = (znk) list5.get(i8);
            int iG = znkVar2.G(i5);
            iArr2[i8] = iG;
            iArr3[i8] = znkVar2.B(iG);
        }
        int i9 = this.g;
        int i10 = this.f;
        int i11 = (i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) ? Integer.MAX_VALUE : i10 * i9;
        int size4 = list5.size();
        ufd ufdVar2 = this.h;
        if (i11 >= size4 || !((rfdVar = ufdVar2.a) == rfd.ExpandIndicator || rfdVar == rfd.ExpandOrCollapseIndicator)) {
            if (i11 >= list5.size()) {
                ufdVar2.getClass();
                if (i9 >= 0 && ufdVar2.a == rfd.ExpandOrCollapseIndicator) {
                    i2 = 1;
                }
            }
            i2 = 0;
        } else {
            i2 = 1;
        }
        int iMin = Math.min(i11 - i2, list5.size());
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            i12 += iArr2[i13];
        }
        int size5 = ((list5.size() - 1) * iN) + i12;
        if (size2 == 0) {
            ea20.f();
            return 0;
        }
        int i14 = iArr3[0];
        int i15 = size2 - 1;
        if (1 <= i15) {
            int i16 = 1;
            while (true) {
                int i17 = iArr3[i16];
                if (i14 < i17) {
                    i14 = i17;
                }
                if (i16 == i15) {
                    break;
                }
                i16++;
            }
        }
        if (size == 0) {
            ea20.f();
            return 0;
        }
        int i18 = iArr2[0];
        int i19 = size - 1;
        if (1 <= i19) {
            int i20 = 1;
            while (true) {
                int i21 = iArr2[i20];
                if (i18 < i21) {
                    i18 = i21;
                }
                if (i20 == i19) {
                    break;
                }
                i20++;
            }
        }
        int i22 = size5;
        while (i18 <= i22 && i14 != i5) {
            int i23 = (i18 + i22) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                iArr = iArr2;
                i3 = i9;
                jA = gug.a(i7, i7);
                ufdVar = ufdVar2;
            } else {
                ufdVar = ufdVar2;
                i3 = i9;
                c41 c41Var = new c41(i10, ufdVar, e96.a(i7, i23, i7, Integer.MAX_VALUE), i3, iN, iN2);
                znk znkVar3 = (znk) CollectionsKt.W(i7, list5);
                int i24 = znkVar3 != null ? iArr3[i7] : i7;
                int i25 = znkVar3 != null ? iArr2[i7] : i7;
                iArr = iArr2;
                int i26 = 0;
                int i27 = 0;
                if (c41Var.h(list5.size() > i6 ? i6 : 0, 0, gug.a(i23, Integer.MAX_VALUE), znkVar3 == null ? null : new gug(gug.a(i25, i24)), 0, 0, 0, false, false).c) {
                    gug gugVarA = ufdVar.a(0, 0, znkVar3 != null);
                    list2 = list5;
                    jA = gug.a(gugVarA != null ? (int) (gugVarA.a & 4294967295L) : 0, 0);
                } else {
                    int size6 = list6.size();
                    int i28 = i23;
                    int i29 = 0;
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = 0;
                    while (true) {
                        if (i30 >= size6) {
                            list2 = list5;
                            break;
                        }
                        int i33 = i28 - i25;
                        int i34 = i30 + 1;
                        int iMax = Math.max(i29, i24);
                        znk znkVar4 = (znk) CollectionsKt.W(i34, list5);
                        i24 = znkVar4 != null ? iArr3[i34] : 0;
                        int i35 = znkVar4 != null ? iArr[i34] + iN : 0;
                        list2 = list5;
                        int i36 = i34 - i31;
                        qop qopVarH = c41Var.h(i30 + 2 < list2.size(), i36, gug.a(i33, Integer.MAX_VALUE), znkVar4 == 0 ? null : new gug(gug.a(i35, i24)), i26, i27, iMax, false, false);
                        if (qopVarH.b) {
                            int i37 = iMax + iN2 + i27;
                            int i38 = i26;
                            ofd ofdVarG = c41Var.g(qopVarH, znkVar4 != null, i38, i37, i33, i36);
                            int i39 = i35 - iN;
                            i26 = i38 + 1;
                            if (qopVarH.c) {
                                if (ofdVarG != null) {
                                    long j = ofdVarG.c;
                                    if (!ofdVarG.d) {
                                        i37 = ((int) (j & 4294967295L)) + iN2 + i37;
                                    }
                                }
                                i27 = i37;
                                i32 = i34;
                                break;
                            }
                            i4 = i39;
                            i28 = i23;
                            i31 = i34;
                            i27 = i37;
                            i29 = 0;
                        } else {
                            i4 = i35;
                            i28 = i33;
                            i29 = iMax;
                        }
                        i30 = i34;
                        i32 = i30;
                        i25 = i4;
                        list5 = list2;
                    }
                    jA = gug.a(i27 - iN2, i32);
                }
            }
            i14 = (int) (jA >> 32);
            int i40 = (int) (jA & 4294967295L);
            i5 = i;
            if (i14 > i5 || i40 < iMin) {
                i18 = i23 + 1;
                if (i18 > i22) {
                    return i18;
                }
            } else {
                if (i14 >= i5) {
                    return i23;
                }
                i22 = i23 - 1;
            }
            iArr2 = iArr;
            size5 = i23;
            ufdVar2 = ufdVar;
            i9 = i3;
            list5 = list2;
            i6 = 1;
            i7 = 0;
        }
        return size5;
    }

    @Override // defpackage.ycl
    public final int d(azg azgVar, List list, int i) {
        List list2 = (List) CollectionsKt.W(1, list);
        znk znkVar = list2 != null ? (znk) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, list);
        this.h.b(znkVar, list3 != null ? (znk) CollectionsKt.firstOrNull(list3) : null, e96.b(0, i, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = y9a.b;
        }
        return k(list4, i, azgVar.N(this.c), azgVar.N(this.e), this.f, this.g, this.h);
    }

    @Override // defpackage.ycl
    public final int e(azg azgVar, List list, int i) {
        List list2 = (List) CollectionsKt.W(1, list);
        znk znkVar = list2 != null ? (znk) CollectionsKt.firstOrNull(list2) : null;
        List list3 = (List) CollectionsKt.W(2, list);
        this.h.b(znkVar, list3 != null ? (znk) CollectionsKt.firstOrNull(list3) : null, e96.b(0, i, 0, 0, 13));
        List list4 = (List) CollectionsKt.firstOrNull(list);
        if (list4 == null) {
            list4 = y9a.b;
        }
        return k(list4, i, azgVar.N(this.c), azgVar.N(this.e), this.f, this.g, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xfd)) {
            return false;
        }
        xfd xfdVar = (xfd) obj;
        return this.a.equals(xfdVar.a) && this.b.equals(xfdVar.b) && fp9.b(this.c, xfdVar.c) && this.d.equals(xfdVar.d) && fp9.b(this.e, xfdVar.e) && this.f == xfdVar.f && this.g == xfdVar.g && Intrinsics.f(this.h, xfdVar.h);
    }

    @Override // defpackage.fdu
    public final void f(int i, int[] iArr, int[] iArr2, ook ookVar) {
        this.a.f(ookVar, i, iArr, ookVar.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.fdu
    public final nok g(final jdq[] jdqVarArr, ook ookVar, final int i, final int[] iArr, int i2, final int i3, final int[] iArr2, final int i4, final int i5, final int i6) {
        final huh huhVar = huh.Ltr;
        return ook.w0(ookVar, i2, i3, new Function1() { // from class: vfd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                e78 e78Var;
                idq idqVar = (idq) obj;
                int[] iArr3 = iArr2;
                int i7 = iArr3 != null ? iArr3[i4] : 0;
                int i8 = i5;
                for (int i9 = i8; i9 < i6; i9++) {
                    jdq jdqVar = jdqVarArr[i9];
                    jdqVar.getClass();
                    Object objR = jdqVar.r();
                    gdu gduVar = objR instanceof gdu ? (gdu) objR : null;
                    if (gduVar == null || (e78Var = gduVar.c) == null) {
                        e78Var = this.d;
                    }
                    idqVar.h(jdqVar, iArr[i9 - i8], e78Var.f(i3, jdqVar.a0(), huhVar, jdqVar, i) + i7, 0.0f);
                }
                return Unit.a;
            }
        });
    }

    @Override // defpackage.fdu
    public final int h(jdq jdqVar) {
        return jdqVar.a0();
    }

    public final int hashCode() {
        return this.h.hashCode() + d6e.a(this.g, d6e.a(this.f, h18.b((this.d.d.hashCode() + h18.b((this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, this.c, 31)) * 31, this.e, 31), 31), 31);
    }

    @Override // defpackage.fdu
    public final int i(jdq jdqVar) {
        return jdqVar.b0();
    }

    @Override // defpackage.fdu
    public final long j(int i, int i2, int i3, boolean z) {
        idu iduVar = hdu.a;
        return !z ? e96.a(i, i2, 0, i3) : a930.D(i, i2, 0, i3);
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ((Object) fp9.c(this.c)) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + ((Object) fp9.c(this.e)) + ", maxItemsInMainAxis=" + this.f + ", maxLines=" + this.g + ", overflow=" + this.h + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
