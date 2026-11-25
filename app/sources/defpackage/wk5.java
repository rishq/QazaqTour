package defpackage;

import androidx.compose.runtime.ComposeRuntimeError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wk5 {
    public static final q8o a = new q8o("provider");
    public static final q8o b = new q8o("provider");
    public static final q8o c = new q8o("compositionLocalMap");
    public static final q8o d = new q8o("providers");
    public static final q8o e = new q8o("reference");

    public static final void a(String str) {
        throw new ComposeRuntimeError(d6e.B("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void b(String str) {
        throw new ComposeRuntimeError(d6e.B("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [y9a] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.ArrayList] */
    public static final dcl c(cm5 cm5Var, ecl eclVar, ekw ekwVar, dr1 dr1Var) {
        ecl eclVar2;
        bkw bkwVar;
        ?? arrayList;
        rce rceVar;
        long[] jArr;
        rce rceVar2;
        bkw bkwVar2;
        long[] jArr2;
        long j;
        int i;
        boolean zG;
        Object obj;
        int i2;
        bkw bkwVar3;
        long j2;
        Object obj2;
        bkw bkwVar4 = new bkw();
        if (ekwVar.p()) {
            bkwVar4.l();
        }
        if (ekwVar.o()) {
            bkwVar4.k();
        }
        int iQ = ekwVar.q();
        if (dr1Var != null && ekwVar.J(iQ) > 0) {
            int iR = ekwVar.r();
            while (iR > 0 && !ekwVar.C(iR)) {
                iR = ekwVar.K(iR);
            }
            if (iR >= 0 && ekwVar.C(iR)) {
                Object objI = ekwVar.I(iR);
                int i3 = iR + 1;
                int iX = ekwVar.x(iR) + iR;
                int iJ = 0;
                while (i3 < iX) {
                    int iX2 = ekwVar.x(i3) + i3;
                    if (iX2 > iQ) {
                        break;
                    }
                    iJ += ekwVar.C(i3) ? 1 : ekwVar.J(i3);
                    i3 = iX2;
                }
                int iJ2 = ekwVar.C(iQ) ? 1 : ekwVar.J(iQ);
                dr1Var.l(objI);
                dr1Var.c(iJ, iJ2);
                dr1Var.q();
            }
        }
        rce rceVar3 = (rce) eclVar.a();
        if (rceVar3.a()) {
            cm5Var.getClass();
            if (cm5Var.o.e > 0) {
                arrayList = new ArrayList();
                nhl nhlVar = cm5Var.o;
                long[] jArr3 = nhlVar.a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j3 = jArr3[i4];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j3 & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    int i9 = i5;
                                    Object obj3 = nhlVar.b[i8];
                                    rceVar2 = rceVar3;
                                    Object obj4 = nhlVar.c[i8];
                                    obj3.getClass();
                                    if (obj4 instanceof ohl) {
                                        ohl ohlVar = (ohl) obj4;
                                        Object[] objArr = ohlVar.b;
                                        long[] jArr4 = ohlVar.a;
                                        jArr2 = jArr3;
                                        int length2 = jArr4.length - 2;
                                        if (length2 >= 0) {
                                            j = j3;
                                            int i10 = 0;
                                            while (true) {
                                                long j4 = jArr4[i10];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                    int i12 = 0;
                                                    while (i12 < i11) {
                                                        if ((j4 & 255) < 128) {
                                                            i2 = i12;
                                                            int i13 = (i10 << 3) + i2;
                                                            j2 = j4;
                                                            Object obj5 = objArr[i13];
                                                            f6s f6sVar = (f6s) obj3;
                                                            obj2 = obj3;
                                                            rce rceVar4 = f6sVar.c;
                                                            if (rceVar4 != null) {
                                                                bkwVar3 = bkwVar4;
                                                                if (ekwVar.y(nat.A(rceVar2), nat.A(rceVar4))) {
                                                                    arrayList.add(new Pair(f6sVar, obj5));
                                                                    ohlVar.m(i13);
                                                                }
                                                            } else {
                                                                bkwVar3 = bkwVar4;
                                                            }
                                                        } else {
                                                            i2 = i12;
                                                            bkwVar3 = bkwVar4;
                                                            j2 = j4;
                                                            obj2 = obj3;
                                                        }
                                                        j4 = j2 >> i9;
                                                        i12 = i2 + 1;
                                                        obj3 = obj2;
                                                        bkwVar4 = bkwVar3;
                                                    }
                                                    bkwVar2 = bkwVar4;
                                                    obj = obj3;
                                                    if (i11 != i9) {
                                                        break;
                                                    }
                                                } else {
                                                    bkwVar2 = bkwVar4;
                                                    obj = obj3;
                                                }
                                                if (i10 == length2) {
                                                    break;
                                                }
                                                i10++;
                                                obj3 = obj;
                                                bkwVar4 = bkwVar2;
                                                i9 = 8;
                                            }
                                        } else {
                                            bkwVar2 = bkwVar4;
                                            j = j3;
                                        }
                                        zG = ohlVar.g();
                                    } else {
                                        bkwVar2 = bkwVar4;
                                        jArr2 = jArr3;
                                        j = j3;
                                        obj4.getClass();
                                        f6s f6sVar2 = (f6s) obj3;
                                        rce rceVar5 = f6sVar2.c;
                                        if (rceVar5 == null || !ekwVar.y(nat.A(rceVar2), nat.A(rceVar5))) {
                                            zG = false;
                                        } else {
                                            arrayList.add(new Pair(f6sVar2, obj4));
                                            zG = true;
                                        }
                                    }
                                    if (zG) {
                                        nhlVar.k(i8);
                                    }
                                    i = 8;
                                } else {
                                    rceVar2 = rceVar3;
                                    bkwVar2 = bkwVar4;
                                    jArr2 = jArr3;
                                    j = j3;
                                    i = i5;
                                }
                                j3 = j >> i;
                                i7++;
                                i5 = i;
                                rceVar3 = rceVar2;
                                jArr3 = jArr2;
                                bkwVar4 = bkwVar2;
                            }
                            rceVar = rceVar3;
                            bkwVar = bkwVar4;
                            jArr = jArr3;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            rceVar = rceVar3;
                            bkwVar = bkwVar4;
                            jArr = jArr3;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                        rceVar3 = rceVar;
                        jArr3 = jArr;
                        bkwVar4 = bkwVar;
                    }
                } else {
                    bkwVar = bkwVar4;
                }
            } else {
                bkwVar = bkwVar4;
                arrayList = y9a.b;
            }
            eclVar2 = eclVar;
            eclVar2.g(CollectionsKt.s0(eclVar.d(), (Iterable) arrayList));
        } else {
            eclVar2 = eclVar;
            bkwVar = bkwVar4;
        }
        ekw ekwVarX = bkwVar.x();
        try {
            ekwVarX.d();
            ekwVarX.Y(126665345, eclVar2.c());
            ekw.D(ekwVarX);
            ekwVarX.b0(eclVar2.f());
            List listH = ekwVar.H(nat.A(eclVar2.a()), ekwVarX);
            ekwVarX.S();
            ekwVarX.i();
            ekwVarX.j();
            ekwVarX.e(true);
            bkw bkwVar5 = bkwVar;
            dcl dclVar = new dcl(bkwVar5);
            List list = listH;
            if (!list.isEmpty()) {
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    rce rceVar6 = (rce) listH.get(i14);
                    if (bkwVar5.y(rceVar6) && (bkwVar5.A(bkwVar5.d(rceVar6)) instanceof f6s)) {
                        vk5 vk5Var = new vk5(cm5Var, eclVar2);
                        ekw ekwVarX2 = bkwVar5.x();
                        try {
                            List list2 = listH;
                            if (!list2.isEmpty()) {
                                int size2 = list2.size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    Object objU = ekwVarX2.U((rce) listH.get(i15));
                                    f6s f6sVar3 = objU instanceof f6s ? (f6s) objU : null;
                                    if (f6sVar3 != null) {
                                        f6sVar3.a = vk5Var;
                                    }
                                }
                            }
                            Unit unit = Unit.a;
                            boolean z = true;
                            return dclVar;
                        } finally {
                            ekwVarX2.e(false);
                        }
                    }
                }
            }
            return dclVar;
        } catch (Throwable th) {
            ekwVarX.e(false);
            throw th;
        }
    }
}
