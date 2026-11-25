package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ofv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rgv c;

    public /* synthetic */ ofv(rgv rgvVar, byte b) {
        this.b = b;
        this.c = rgvVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        guh guhVar;
        guh guhVar2;
        zis zisVar;
        int i;
        guh guhVar3;
        guh guhVarE;
        int[] iArr;
        int i2;
        int[] iArr2;
        boolean z;
        zis zisVarB;
        int iNextIndex;
        long j;
        to6 to6Var;
        lfv lfvVar;
        byte b = this.b;
        boolean z2 = false;
        int i3 = 1;
        rgv rgvVar = this.c;
        switch (b) {
            case 0:
                z1o z1oVar = (z1o) ((nqw) rgvVar.q).getValue();
                return new z1o(z1oVar != null ? z1oVar.a : 9205357640488583168L);
            case 1:
                z1o z1oVar2 = (z1o) ((nqw) rgvVar.p).getValue();
                return new z1o(z1oVar2 != null ? z1oVar2.a : 9205357640488583168L);
            case 2:
                rgvVar.k();
                return Unit.a;
            case 3:
                zis zisVar2 = o41.f;
                ugv ugvVar = rgvVar.a;
                ((nqw) rgvVar.m).getValue();
                Unit unit = Unit.a;
                if (rgvVar.h() != null && (guhVar = rgvVar.l) != null && guhVar.h()) {
                    ArrayList arrayListD = ugvVar.d(rgvVar.l());
                    ArrayList arrayList = new ArrayList(arrayListD.size());
                    int size = arrayListD.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        sfl sflVar = (sfl) arrayListD.get(i4);
                        lfv lfvVar2 = (lfv) ugvVar.a().e(sflVar.a);
                        Pair pair = lfvVar2 != null ? new Pair(sflVar, lfvVar2) : null;
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    int size2 = arrayList.size();
                    List listJ = arrayList;
                    listJ = arrayList;
                    if (size2 != 0 && size2 != 1) {
                        listJ = iz4.j(CollectionsKt.U(arrayList), CollectionsKt.d0(arrayList));
                    }
                    if (!listJ.isEmpty()) {
                        if (listJ.isEmpty()) {
                            zisVar = zisVar2;
                            guhVar2 = guhVar;
                        } else {
                            int size3 = listJ.size();
                            int i5 = 0;
                            float fMin = Float.POSITIVE_INFINITY;
                            float fMin2 = Float.POSITIVE_INFINITY;
                            float fMax = Float.NEGATIVE_INFINITY;
                            float fMax2 = Float.NEGATIVE_INFINITY;
                            while (i5 < size3) {
                                Pair pair2 = (Pair) listJ.get(i5);
                                sfl sflVar2 = (sfl) pair2.b;
                                lfv lfvVar3 = (lfv) pair2.c;
                                int i6 = lfvVar3.a.b;
                                int i7 = lfvVar3.b.b;
                                if (i6 == i7 || (guhVarE = sflVar2.e()) == null) {
                                    i = size3;
                                    guhVar3 = guhVar;
                                } else {
                                    int iMin = Math.min(i6, i7);
                                    int iMax = Math.max(i6, i7) - i3;
                                    if (iMin == iMax) {
                                        iArr = new int[i3];
                                        iArr[z2 ? 1 : 0] = iMin;
                                    } else {
                                        int[] iArr3 = new int[2];
                                        iArr3[z2 ? 1 : 0] = iMin;
                                        iArr3[i3] = iMax;
                                        iArr = iArr3;
                                    }
                                    int length = iArr.length;
                                    int i8 = z2 ? 1 : 0;
                                    float fMin3 = Float.POSITIVE_INFINITY;
                                    float fMin4 = Float.POSITIVE_INFINITY;
                                    float fMax3 = Float.NEGATIVE_INFINITY;
                                    float fMax4 = Float.NEGATIVE_INFINITY;
                                    while (i8 < length) {
                                        int i9 = iArr[i8];
                                        eny enyVar = (eny) sflVar2.c.invoke();
                                        if (enyVar == null) {
                                            i2 = size3;
                                            iArr2 = iArr;
                                        } else {
                                            i2 = size3;
                                            int length2 = enyVar.a.a.c.length();
                                            iArr2 = iArr;
                                            if (length2 >= 1) {
                                                z = false;
                                                zisVarB = enyVar.b(ixr.d(i9, 0, length2 - 1));
                                            }
                                            fMin3 = Math.min(fMin3, zisVarB.a);
                                            fMin4 = Math.min(fMin4, zisVarB.b);
                                            fMax3 = Math.max(fMax3, zisVarB.c);
                                            fMax4 = Math.max(fMax4, zisVarB.d);
                                            i8++;
                                            z2 = z;
                                            size3 = i2;
                                            iArr = iArr2;
                                        }
                                        zisVarB = zis.e;
                                        z = false;
                                        fMin3 = Math.min(fMin3, zisVarB.a);
                                        fMin4 = Math.min(fMin4, zisVarB.b);
                                        fMax3 = Math.max(fMax3, zisVarB.c);
                                        fMax4 = Math.max(fMax4, zisVarB.d);
                                        i8++;
                                        z2 = z;
                                        size3 = i2;
                                        iArr = iArr2;
                                    }
                                    i = size3;
                                    guhVar3 = guhVar;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fMin3)) << 32);
                                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(fMax3);
                                    long jFloatToRawIntBits3 = ((long) Float.floatToRawIntBits(fMax4)) & 4294967295L;
                                    long jW = guhVar3.w(guhVarE, jFloatToRawIntBits);
                                    long jW2 = guhVar3.w(guhVarE, jFloatToRawIntBits3 | (jFloatToRawIntBits2 << 32));
                                    fMin = Math.min(fMin, Float.intBitsToFloat((int) (jW >> 32)));
                                    fMin2 = Math.min(fMin2, Float.intBitsToFloat((int) (jW & 4294967295L)));
                                    fMax = Math.max(fMax, Float.intBitsToFloat((int) (jW2 >> 32)));
                                    fMax2 = Math.max(fMax2, Float.intBitsToFloat((int) (jW2 & 4294967295L)));
                                }
                                i5++;
                                guhVar = guhVar3;
                                size3 = i;
                                z2 = false;
                                i3 = 1;
                            }
                            guhVar2 = guhVar;
                            zisVar = new zis(fMin, fMin2, fMax, fMax2);
                        }
                        if (!zisVar.equals(zisVar2)) {
                            zis zisVarF = o41.i0(guhVar2).f(zisVar);
                            if (zisVarF.c - zisVarF.a >= 0.0f && zisVarF.d - zisVarF.b >= 0.0f) {
                                zis zisVarJ = zisVarF.j(guhVar2.V(0L));
                                float f = zisVarJ.d;
                                liv livVar = egv.a;
                                return zis.b(zisVarJ, 0.0f, 0.0f, f + 100.0f, 7);
                            }
                        }
                    }
                }
                return null;
            case 4:
                rgv rgvVar2 = this.c;
                rgvVar2.x = true;
                rgvVar2.q();
                ((nqw) rgvVar2.r).setValue(null);
                ((nqw) rgvVar2.s).setValue(null);
                if (rgvVar2.u && rgvVar2.j()) {
                    els elsVar = new els();
                    els elsVar2 = new els();
                    dls dlsVar = new dls();
                    ugv ugvVar2 = rgvVar2.a;
                    ArrayList arrayListD2 = ugvVar2.d(rgvVar2.l());
                    ListIterator listIterator = arrayListD2.listIterator(arrayListD2.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            lfv lfvVar4 = (lfv) ugvVar2.a().e(((sfl) listIterator.previous()).a);
                            if (lfvVar4 != null && lfvVar4.a.b != lfvVar4.b.b) {
                                iNextIndex = listIterator.nextIndex();
                            }
                        } else {
                            iNextIndex = -1;
                        }
                    }
                    if (iNextIndex != -1) {
                        int size4 = arrayListD2.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size4) {
                                sfl sflVar3 = (sfl) arrayListD2.get(i10);
                                j = 0;
                                lfv lfvVar5 = (lfv) ugvVar2.a().e(sflVar3.a);
                                if (lfvVar5 != null) {
                                    vf1 vf1VarI = sflVar3.i();
                                    long jA = uny.a(lfvVar5.a.b, lfvVar5.b.b);
                                    i3 = i10 < iNextIndex ? 0 : 1;
                                    long j2 = sflVar3.a;
                                    if (i3 != 0) {
                                        elsVar.b = vf1VarI;
                                        elsVar2.b = new tny(jA);
                                        dlsVar.b = j2;
                                    }
                                } else {
                                    i10++;
                                }
                            } else {
                                j = 0;
                            }
                        }
                    } else {
                        j = 0;
                    }
                    Object obj = elsVar.b;
                    if (obj != null && elsVar2.b != null && dlsVar.b != j && ((CharSequence) obj).length() > 0 && (to6Var = rgvVar2.v) != null) {
                        ln1.f0(to6Var, null, null, new djq((Object) rgvVar2, (Object) elsVar, (Object) elsVar2, (Object) dlsVar, (Continuation) null, (byte) 14), 3);
                    }
                }
                rgvVar2.u = false;
                return Unit.a;
            case 5:
                rgvVar.b();
                if (rgvVar.i()) {
                    rgvVar.k();
                }
                return Unit.a;
            case 6:
                return Boolean.valueOf((rgvVar.x && rgvVar.i()) ? false : true);
            default:
                ugv ugvVar3 = rgvVar.a;
                ArrayList arrayListD3 = ugvVar3.d(rgvVar.l());
                if (!arrayListD3.isEmpty()) {
                    qgl qglVar = ajj.a;
                    qgl qglVar2 = new qgl();
                    int i11 = 0;
                    lfv lfvVar6 = null;
                    lfv lfvVar7 = null;
                    for (int size5 = arrayListD3.size(); i11 < size5; size5 = size5) {
                        sfl sflVar4 = (sfl) arrayListD3.get(i11);
                        long j3 = sflVar4.a;
                        eny enyVar2 = (eny) sflVar4.c.invoke();
                        if (enyVar2 == null) {
                            lfvVar = null;
                        } else {
                            int length3 = enyVar2.a.a.c.length();
                            lfvVar = new lfv(new kfv(enyVar2.a(0), 0, j3), new kfv(enyVar2.a(Math.max(length3 - 1, 0)), length3, j3), false);
                        }
                        if (lfvVar != null) {
                            if (lfvVar6 == null) {
                                lfvVar6 = lfvVar;
                            }
                            long j4 = sflVar4.a;
                            int iC = qglVar2.c(j4);
                            Object[] objArr = qglVar2.c;
                            Object obj2 = objArr[iC];
                            qglVar2.b[iC] = j4;
                            objArr[iC] = lfvVar;
                            lfvVar7 = lfvVar;
                        }
                        i11++;
                        arrayListD3 = arrayListD3;
                    }
                    if (qglVar2.e != 0) {
                        if (lfvVar6 != lfvVar7) {
                            lfvVar6.getClass();
                            kfv kfvVar = lfvVar6.a;
                            lfvVar7.getClass();
                            lfvVar6 = new lfv(kfvVar, lfvVar7.b, false);
                        }
                        ((nqw) ugvVar3.k).setValue(qglVar2);
                        rgvVar.d.invoke(lfvVar6);
                        rgvVar.t = null;
                    }
                }
                return Unit.a;
        }
    }
}
