package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r0i implements lzh {
    public final /* synthetic */ e1i a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ aso c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ l42 e;
    public final /* synthetic */ i42 f;
    public final /* synthetic */ to6 g;
    public final /* synthetic */ l4f h;
    public final /* synthetic */ u4u i;
    public final /* synthetic */ yy j;
    public final /* synthetic */ ja3 k;

    public r0i(e1i e1iVar, boolean z, aso asoVar, zfh zfhVar, l42 l42Var, i42 i42Var, to6 to6Var, l4f l4fVar, u4u u4uVar, yy yyVar, ja3 ja3Var) {
        this.a = e1iVar;
        this.b = z;
        this.c = asoVar;
        this.d = zfhVar;
        this.e = l42Var;
        this.f = i42Var;
        this.g = to6Var;
        this.h = l4fVar;
        this.i = u4uVar;
        this.j = yyVar;
        this.k = ja3Var;
    }

    /* JADX WARN: Code duplicated, block: B:307:0x0707  */
    /* JADX WARN: Code duplicated, block: B:308:0x070c  */
    /* JADX WARN: Code duplicated, block: B:311:0x0716  */
    /* JADX WARN: Code duplicated, block: B:312:0x071b  */
    /* JADX WARN: Code duplicated, block: B:316:0x0726  */
    /* JADX WARN: Code duplicated, block: B:319:0x0742  */
    /* JADX WARN: Code duplicated, block: B:321:0x074a  */
    /* JADX WARN: Code duplicated, block: B:322:0x0751  */
    /* JADX WARN: Code duplicated, block: B:323:0x0754  */
    /* JADX WARN: Code duplicated, block: B:325:0x075c  */
    /* JADX WARN: Code duplicated, block: B:327:0x0764  */
    /* JADX WARN: Code duplicated, block: B:329:0x076c  */
    /* JADX WARN: Code duplicated, block: B:330:0x0773  */
    /* JADX WARN: Code duplicated, block: B:332:0x077b  */
    /* JADX WARN: Code duplicated, block: B:338:0x078c  */
    /* JADX WARN: Code duplicated, block: B:341:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:342:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:344:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:345:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:348:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:350:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lzh
    public final nok a(mzh mzhVar, long j) {
        float fC;
        e1i e1iVar;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        byte b;
        int i7;
        t0i t0iVar;
        int i8;
        List arrayList;
        float f2;
        int i9;
        List arrayList2;
        t0i t0iVar2;
        byte b2;
        n0i n0iVar;
        int i10;
        boolean z;
        int i11;
        ArrayList arrayList3;
        int i12;
        int i13;
        fzh fzhVar;
        int i14;
        int i15;
        int i16;
        t0i t0iVar3;
        int i17;
        t0i t0iVar4;
        int i18;
        igl iglVarA;
        byte b3;
        t0i t0iVar5;
        Integer numValueOf;
        t0i t0iVar6;
        byte b4;
        int iIntValue;
        int iIntValue2;
        lbo lboVar;
        s0i s0iVar;
        t0i t0iVar7;
        t0i t0iVar8;
        int i19;
        int i20;
        int i21;
        fhx fhxVar = mzhVar.c;
        e1i e1iVar2 = this.a;
        e1iVar2.t.getValue();
        boolean z2 = e1iVar2.b || fhxVar.H();
        boolean z3 = this.b;
        e78.m(j, z3 ? lbo.Vertical : lbo.Horizontal);
        aso asoVar = this.c;
        int iN = z3 ? fhxVar.N(asoVar.b(fhxVar.getLayoutDirection())) : fhxVar.N(ut3.Z(asoVar, fhxVar.getLayoutDirection()));
        int iN2 = z3 ? fhxVar.N(asoVar.c(fhxVar.getLayoutDirection())) : fhxVar.N(ut3.Y(asoVar, fhxVar.getLayoutDirection()));
        int iN3 = fhxVar.N(asoVar.d());
        int iN4 = fhxVar.N(asoVar.a()) + iN3;
        int i22 = iN + iN2;
        int i23 = z3 ? iN4 : i22;
        int i24 = z3 ? iN3 : !z3 ? iN : iN2;
        int i25 = i23 - i24;
        long jI = e96.i(-i22, -iN4, j);
        n0i n0iVar2 = (n0i) this.d.invoke();
        exh exhVar = n0iVar2.c;
        int iH = b96.h(jI);
        int iG = b96.g(jI);
        exhVar.a.h(iH);
        exhVar.b.h(iG);
        i42 i42Var = this.f;
        l42 l42Var = this.e;
        if (z3) {
            if (l42Var == null) {
                throw d6e.x("null verticalArrangement when isVertical == true");
            }
            fC = l42Var.c();
        } else {
            if (i42Var == null) {
                throw d6e.x("null horizontalAlignment when isVertical == false");
            }
            fC = i42Var.c();
        }
        int iN5 = fhxVar.N(fC);
        int iA = n0iVar2.a();
        int iG2 = z3 ? b96.g(j) - iN4 : b96.h(j) - i22;
        int i26 = i24;
        q0i q0iVar = new q0i(jI, this.b, n0iVar2, mzhVar, iA, iN5, this.j, this.k, i26, i25, (((long) iN) << 32) | (((long) iN3) & 4294967295L), this.a);
        wpw wpwVarV = eo1.v();
        Integer numValueOf2 = null;
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            xs3 xs3Var = e1iVar2.e;
            int iD = xs3Var.d();
            int iL = cn3.L(iD, n0iVar2, xs3Var.e);
            if (iD != iL) {
                ((hqw) xs3Var.c).h(iL);
                ((ozh) xs3Var.f).c(iD);
            }
            int iE = xs3Var.e();
            Unit unit = Unit.a;
            eo1.H(wpwVarV, wpwVarC, function1E);
            List listP = ln1.p(n0iVar2, e1iVar2.s, e1iVar2.p);
            float fD = (fhxVar.H() || !z2) ? e1iVar2.h : e1iVar2.x.d();
            fzh fzhVar2 = e1iVar2.o;
            boolean zH = fhxVar.H();
            uhl uhlVar = e1iVar2.w;
            boolean z4 = e1iVar2.i;
            p0i p0iVar = new p0i(mzhVar, j, i22, iN4, (byte) 0);
            if (i26 < 0) {
                jmg.a("invalid beforeContentPadding");
            }
            if (i25 < 0) {
                jmg.a("invalid afterContentPadding");
            }
            n0i n0iVar3 = q0iVar.d;
            boolean z5 = this.b;
            to6 to6Var = this.g;
            l4f l4fVar = this.h;
            if (iA <= 0) {
                int iJ = b96.j(jI);
                int i27 = b96.i(jI);
                fzhVar2.e(0, iJ, i27, new ArrayList(), n0iVar3.d, q0iVar, z5, zH, 1, z2, 0, 0, to6Var, l4fVar);
                if (zH) {
                    i21 = iJ;
                } else {
                    long jB = fzhVar2.b();
                    if (uug.a(jB, 0L)) {
                        i21 = iJ;
                    } else {
                        int iG3 = e96.g((int) (jB >> 32), jI);
                        i27 = e96.f((int) (jB & 4294967295L), jI);
                        i21 = iG3;
                    }
                }
                e1iVar = e1iVar2;
                s0iVar = new s0i(null, 0, false, 0.0f, (nok) p0iVar.invoke(Integer.valueOf(i21), Integer.valueOf(i27), new cpg((byte) 23)), 0.0f, false, to6Var, mzhVar, q0iVar.f, y9a.b, -i26, iG2 + i25, 0, z5 ? lbo.Vertical : lbo.Horizontal, i25, iN5);
            } else {
                e1iVar = e1iVar2;
                int i28 = iA;
                if (iL >= i28) {
                    iL = i28 - 1;
                    iE = 0;
                }
                int iRound = Math.round(fD);
                int i29 = iE - iRound;
                if (iL == 0 && i29 < 0) {
                    iRound += i29;
                    i29 = 0;
                }
                x42 x42Var = new x42();
                int i30 = -i26;
                int i31 = i30 + (iN5 < 0 ? iN5 : 0);
                int i32 = i29 + i31;
                int iMax = 0;
                while (true) {
                    j2 = q0iVar.f;
                    if (i32 >= 0 || iL <= 0) {
                        break;
                    }
                    iL--;
                    t0i t0iVarV1 = q0iVar.V1(iL, j2);
                    x42Var.add(0, t0iVarV1);
                    iMax = Math.max(iMax, t0iVarV1.r);
                    i32 += t0iVarV1.q;
                }
                int i33 = iL;
                if (i32 < i31) {
                    iRound -= i31 - i32;
                    i32 = i31;
                }
                int i34 = iRound;
                int i35 = i32 - i31;
                int i36 = iG2 + i25;
                int i37 = i36 >= 0 ? i36 : 0;
                n0i n0iVar4 = n0iVar3;
                int i38 = -i35;
                int i39 = iMax;
                int i40 = i35;
                int i41 = i33;
                int i42 = 0;
                boolean z6 = false;
                while (i42 < x42Var.d) {
                    if (i38 >= i37) {
                        x42Var.f(i42);
                        Unit unit2 = Unit.a;
                        z6 = true;
                    } else {
                        i41++;
                        i38 += ((t0i) x42Var.get(i42)).q;
                        i42++;
                    }
                }
                int iMax2 = i39;
                int i43 = i41;
                while (i43 < i28 && (i38 < i37 || i38 <= 0 || x42Var.isEmpty())) {
                    int i44 = i28;
                    t0i t0iVarV2 = q0iVar.V1(i43, j2);
                    int i45 = i37;
                    int i46 = t0iVarV2.q;
                    int i47 = i38 + i46;
                    if (i47 <= i31) {
                        i20 = i47;
                        if (i43 != i44 - 1) {
                            i40 -= i46;
                            Unit unit3 = Unit.a;
                            i33 = i43 + 1;
                            z6 = true;
                        }
                        i43++;
                        i28 = i44;
                        i37 = i45;
                        i38 = i20;
                    } else {
                        i20 = i47;
                    }
                    int iMax3 = Math.max(iMax2, t0iVarV2.r);
                    x42Var.addLast(t0iVarV2);
                    iMax2 = iMax3;
                    i43++;
                    i28 = i44;
                    i37 = i45;
                    i38 = i20;
                }
                int i48 = i28;
                if (i38 < iG2) {
                    int i49 = iG2 - i38;
                    int i50 = i38 + i49;
                    i4 = i40 - i49;
                    while (i4 < i26 && i33 > 0) {
                        int i51 = i33 - 1;
                        int i52 = i49;
                        t0i t0iVarV3 = q0iVar.V1(i51, j2);
                        x42Var.add(0, t0iVarV3);
                        iMax2 = Math.max(iMax2, t0iVarV3.r);
                        i4 += t0iVarV3.q;
                        i33 = i51;
                        i49 = i52;
                        i50 = i50;
                    }
                    int i53 = i49;
                    int i54 = i50;
                    i = i34;
                    int i55 = i + i53;
                    if (i4 < 0) {
                        i2 = i54 + i4;
                        i3 = i33;
                        i5 = i55 + i4;
                        i4 = 0;
                    } else {
                        i3 = i33;
                        i5 = i55;
                        i2 = i54;
                    }
                } else {
                    i = i34;
                    i2 = i38;
                    i3 = i33;
                    i4 = i40;
                    i5 = i;
                }
                int i56 = iMax2;
                if (Integer.signum(Math.round(fD)) != Integer.signum(i5) || Math.abs(Math.round(fD)) < Math.abs(i5)) {
                    i6 = i5;
                    f = fD;
                } else {
                    i6 = i5;
                    f = i6;
                }
                float f3 = fD - f;
                float f4 = 0.0f;
                if (zH && i6 > i && f3 <= 0.0f) {
                    f4 = (i6 - i) + f3;
                }
                if (i4 < 0) {
                    jmg.a("negative currentFirstItemScrollOffset");
                }
                int i57 = -i4;
                t0i t0iVar9 = (t0i) x42Var.first();
                if (i26 > 0 || iN5 < 0) {
                    int iD2 = x42Var.d();
                    t0i t0iVar10 = t0iVar9;
                    int i58 = 0;
                    while (true) {
                        if (i58 < iD2) {
                            int i59 = iD2;
                            int i60 = ((t0i) x42Var.get(i58)).q;
                            if (i4 != 0 && i60 <= i4) {
                                b = 1;
                                if (i58 == x42Var.d() - 1) {
                                    break;
                                }
                                i4 -= i60;
                                i58++;
                                t0iVar10 = (t0i) x42Var.get(i58);
                                iD2 = i59;
                            }
                        }
                        b = 1;
                        break;
                    }
                    i7 = i4;
                    t0iVar = t0iVar10;
                } else {
                    i7 = i4;
                    t0iVar = t0iVar9;
                    b = 1;
                }
                int iMax4 = Math.max(0, i3);
                int i61 = i3 - 1;
                if (iMax4 <= i61) {
                    List arrayList4 = null;
                    while (true) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList = arrayList4;
                        i8 = i43;
                        arrayList.add(q0iVar.V1(i61, j2));
                        if (i61 == iMax4) {
                            break;
                        }
                        i61--;
                        i43 = i8;
                        arrayList4 = arrayList;
                    }
                } else {
                    i8 = i43;
                    arrayList = null;
                }
                List list = listP;
                int size = list.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i62 = size - 1;
                        int iIntValue3 = ((Number) listP.get(size)).intValue();
                        if (iIntValue3 < iMax4) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(q0iVar.V1(iIntValue3, j2));
                        }
                        if (i62 < 0) {
                            break;
                        }
                        size = i62;
                    }
                }
                if (arrayList == null) {
                    arrayList = y9a.b;
                }
                int iMax5 = i56;
                int i63 = 0;
                for (int size2 = arrayList.size(); i63 < size2; size2 = size2) {
                    iMax5 = Math.max(iMax5, ((t0i) arrayList.get(i63)).r);
                    i63++;
                }
                int iMin = Math.min(((t0i) CollectionsKt.d0(x42Var)).a, i48 - 1);
                int i64 = ((t0i) CollectionsKt.d0(x42Var)).a + 1;
                if (i64 <= iMin) {
                    List arrayList5 = null;
                    while (true) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        i9 = iMax5;
                        arrayList2 = arrayList5;
                        f2 = f;
                        arrayList2.add(q0iVar.V1(i64, j2));
                        if (i64 == iMin) {
                            break;
                        }
                        i64++;
                        f = f2;
                        arrayList5 = arrayList2;
                        iMax5 = i9;
                    }
                } else {
                    f2 = f;
                    i9 = iMax5;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((t0i) CollectionsKt.d0(arrayList2)).a > iMin) {
                    iMin = ((t0i) CollectionsKt.d0(arrayList2)).a;
                }
                int size3 = list.size();
                int i65 = 0;
                while (i65 < size3) {
                    int i66 = size3;
                    int iIntValue4 = ((Number) listP.get(i65)).intValue();
                    if (iIntValue4 > iMin) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(q0iVar.V1(iIntValue4, j2));
                    }
                    i65++;
                    size3 = i66;
                }
                if (arrayList2 == null) {
                    arrayList2 = y9a.b;
                }
                int size4 = arrayList2.size();
                int iMax6 = i9;
                for (int i67 = 0; i67 < size4; i67++) {
                    iMax6 = Math.max(iMax6, ((t0i) arrayList2.get(i67)).r);
                }
                byte b5 = (Intrinsics.f(t0iVar, x42Var.first()) && arrayList.isEmpty() && arrayList2.isEmpty()) ? b : (byte) 0;
                int iG4 = e96.g(z5 ? iMax6 : i2, jI);
                if (z5) {
                    iMax6 = i2;
                }
                int iF = e96.f(iMax6, jI);
                int i68 = z5 ? iF : iG4;
                byte b6 = i2 < Math.min(i68, iG2) ? b : (byte) 0;
                if (b6 != 0 && i57 != 0) {
                    jmg.c("non-zero itemsScrollOffset");
                }
                ArrayList arrayList6 = new ArrayList(arrayList2.size() + arrayList.size() + x42Var.d());
                if (b6 != 0) {
                    if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                        jmg.a("no extra items");
                    }
                    int iD3 = x42Var.d();
                    int[] iArr = new int[iD3];
                    for (int i69 = 0; i69 < iD3; i69++) {
                        iArr[i69] = ((t0i) x42Var.get(i69)).p;
                    }
                    int[] iArr2 = new int[iD3];
                    if (z5) {
                        if (l42Var == null) {
                            throw d6e.x("null verticalArrangement when isVertical == true");
                        }
                        l42Var.m(mzhVar, i68, iArr, iArr2);
                        t0iVar2 = t0iVar;
                        i19 = 0;
                    } else {
                        if (i42Var == null) {
                            throw d6e.x("null horizontalArrangement when isVertical == false");
                        }
                        t0iVar2 = t0iVar;
                        i19 = 0;
                        i42Var.f(mzhVar, i68, iArr, huh.Ltr, iArr2);
                    }
                    IntRange intRangeY = w52.y(iArr2);
                    int i70 = intRangeY.c;
                    int i71 = intRangeY.d;
                    if ((i71 > 0 && i70 >= 0) || (i71 < 0 && i70 <= 0)) {
                        int i72 = i19;
                        while (true) {
                            int i73 = iArr2[i72];
                            t0i t0iVar11 = (t0i) x42Var.get(i72);
                            t0iVar11.m(i73, iG4, iF);
                            arrayList6.add(t0iVar11);
                            if (i72 == i70) {
                                break;
                            }
                            i72 += i71;
                        }
                    }
                    b2 = b5;
                } else {
                    t0iVar2 = t0iVar;
                    n0iVar4 = n0iVar4;
                    int size5 = arrayList.size();
                    int i74 = i57;
                    int i75 = 0;
                    while (i75 < size5) {
                        byte b7 = b5;
                        t0i t0iVar12 = (t0i) arrayList.get(i75);
                        i74 -= t0iVar12.q;
                        t0iVar12.m(i74, iG4, iF);
                        arrayList6.add(t0iVar12);
                        i75++;
                        size5 = size5;
                        b5 = b7;
                    }
                    b2 = b5;
                    int iD4 = x42Var.d();
                    int i76 = i57;
                    for (int i77 = 0; i77 < iD4; i77++) {
                        t0i t0iVar13 = (t0i) x42Var.get(i77);
                        t0iVar13.m(i76, iG4, iF);
                        arrayList6.add(t0iVar13);
                        i76 += t0iVar13.q;
                    }
                    int size6 = arrayList2.size();
                    for (int i78 = 0; i78 < size6; i78++) {
                        t0i t0iVar14 = (t0i) arrayList2.get(i78);
                        t0iVar14.m(i76, iG4, iF);
                        arrayList6.add(t0iVar14);
                        i76 += t0iVar14.q;
                    }
                }
                if (z4) {
                    n0iVar = n0iVar4;
                    i10 = i7;
                    z = z5;
                    i11 = iG4;
                    arrayList3 = arrayList6;
                    i12 = i2;
                    i13 = iF;
                    fzhVar = fzhVar2;
                } else {
                    n0i n0iVar5 = n0iVar4;
                    n0iVar = n0iVar5;
                    int i79 = i2;
                    int i80 = i7;
                    z = z5;
                    i11 = iG4;
                    i13 = iF;
                    fzhVar = fzhVar2;
                    fzhVar.e((int) f2, i11, i13, arrayList6, n0iVar5.d, q0iVar, z, zH, 1, z2, i80, i79, to6Var, l4fVar);
                    arrayList3 = arrayList6;
                    i10 = i80;
                    i12 = i79;
                }
                if (zH) {
                    i14 = i12;
                } else {
                    long jB2 = fzhVar.b();
                    i14 = i12;
                    if (!uug.a(jB2, 0L)) {
                        int i81 = z ? i13 : i11;
                        int iG5 = e96.g(Math.max(i11, (int) (jB2 >> 32)), r49);
                        int iF2 = e96.f(Math.max(i13, (int) (jB2 & 4294967295L)), jI);
                        int i82 = z ? iF2 : iG5;
                        if (i82 != i81) {
                            int size7 = arrayList3.size();
                            for (int i83 = 0; i83 < size7; i83++) {
                                t0i t0iVar15 = (t0i) arrayList3.get(i83);
                                t0iVar15.t = i82;
                                t0iVar15.v = t0iVar15.h + i82;
                            }
                        }
                        i16 = iF2;
                        i15 = iG5;
                    }
                    t0iVar3 = (t0i) x42Var.n();
                    if (t0iVar3 != null) {
                        i17 = t0iVar3.a;
                    } else {
                        i17 = 0;
                    }
                    t0iVar4 = (t0i) x42Var.q();
                    if (t0iVar4 != null) {
                        i18 = t0iVar4.a;
                    } else {
                        i18 = 0;
                    }
                    iglVarA = n0iVar.b.b;
                    if (iglVarA == null) {
                        iglVarA = iug.a();
                    }
                    b3 = b;
                    List listA = gn1.A(this.i, i17, i18, arrayList3, iglVarA, i26, i15, i16, new gzh(q0iVar, b3));
                    if (b2 != 0) {
                        t0iVar8 = (t0i) CollectionsKt.firstOrNull(arrayList3);
                        if (t0iVar8 != null) {
                            numValueOf = Integer.valueOf(t0iVar8.a);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        t0iVar5 = (t0i) x42Var.n();
                        if (t0iVar5 != null) {
                            numValueOf = Integer.valueOf(t0iVar5.a);
                        } else {
                            numValueOf = null;
                        }
                    }
                    if (b2 != 0) {
                        t0iVar7 = (t0i) CollectionsKt.f0(arrayList3);
                        if (t0iVar7 != null) {
                            numValueOf2 = Integer.valueOf(t0iVar7.a);
                        }
                    } else {
                        t0iVar6 = (t0i) x42Var.q();
                        if (t0iVar6 != null) {
                            numValueOf2 = Integer.valueOf(t0iVar6.a);
                        }
                    }
                    if (i8 >= i48 || i14 > iG2) {
                        b4 = b3;
                    } else {
                        b4 = 0;
                    }
                    nok nokVar = (nok) p0iVar.invoke(Integer.valueOf(i15), Integer.valueOf(i16), new owh(uhlVar, arrayList3, listA, zH, (byte) 1));
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    List listK = uf30.K(iIntValue, iIntValue2, arrayList3, listA);
                    if (z) {
                        lboVar = lbo.Vertical;
                    } else {
                        lboVar = lbo.Horizontal;
                    }
                    s0iVar = new s0i(t0iVar2, i10, b4, f2, nokVar, f4, z6, to6Var, mzhVar, q0iVar.f, listK, i30, i36, i48, lboVar, i25, iN5);
                }
                i15 = i11;
                i16 = i13;
                t0iVar3 = (t0i) x42Var.n();
                if (t0iVar3 != null) {
                    i17 = t0iVar3.a;
                } else {
                    i17 = 0;
                }
                t0iVar4 = (t0i) x42Var.q();
                if (t0iVar4 != null) {
                    i18 = t0iVar4.a;
                } else {
                    i18 = 0;
                }
                iglVarA = n0iVar.b.b;
                if (iglVarA == null) {
                    iglVarA = iug.a();
                }
                b3 = b;
                List listA2 = gn1.A(this.i, i17, i18, arrayList3, iglVarA, i26, i15, i16, new gzh(q0iVar, b3));
                if (b2 != 0) {
                    t0iVar8 = (t0i) CollectionsKt.firstOrNull(arrayList3);
                    if (t0iVar8 != null) {
                        numValueOf = Integer.valueOf(t0iVar8.a);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    t0iVar5 = (t0i) x42Var.n();
                    if (t0iVar5 != null) {
                        numValueOf = Integer.valueOf(t0iVar5.a);
                    } else {
                        numValueOf = null;
                    }
                }
                if (b2 != 0) {
                    t0iVar7 = (t0i) CollectionsKt.f0(arrayList3);
                    if (t0iVar7 != null) {
                        numValueOf2 = Integer.valueOf(t0iVar7.a);
                    }
                } else {
                    t0iVar6 = (t0i) x42Var.q();
                    if (t0iVar6 != null) {
                        numValueOf2 = Integer.valueOf(t0iVar6.a);
                    }
                }
                if (i8 >= i48) {
                    b4 = b3;
                } else {
                    b4 = b3;
                }
                nok nokVar2 = (nok) p0iVar.invoke(Integer.valueOf(i15), Integer.valueOf(i16), new owh(uhlVar, arrayList3, listA2, zH, (byte) 1));
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                List listK2 = uf30.K(iIntValue, iIntValue2, arrayList3, listA2);
                if (z) {
                    lboVar = lbo.Vertical;
                } else {
                    lboVar = lbo.Horizontal;
                }
                s0iVar = new s0i(t0iVar2, i10, b4, f2, nokVar2, f4, z6, to6Var, mzhVar, q0iVar.f, listK2, i30, i36, i48, lboVar, i25, iN5);
            }
            e1i e1iVar3 = e1iVar;
            e1iVar3.g(s0iVar, fhxVar.H(), false);
            go8 go8Var = e1iVar3.a;
            return s0iVar;
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }
}
