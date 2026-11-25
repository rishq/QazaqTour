package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ulk implements ewq {
    public final long b;
    public final jzk c;
    public final j39 d;
    public final Function2 e;

    public ulk(long j, jzk jzkVar, j39 j39Var, Function2 function2) {
        jzkVar.getClass();
        j39Var.getClass();
        function2.getClass();
        this.b = j;
        this.c = jzkVar;
        this.d = j39Var;
        this.e = function2;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        long j3;
        Sequence sequenceS;
        Object next;
        qugVar.getClass();
        int i = qugVar.a;
        huhVar.getClass();
        j39 j39Var = this.d;
        int iN = j39Var.N(16.0f);
        huh huhVar2 = huh.Ltr;
        int i2 = huhVar == huhVar2 ? 1 : -1;
        long j4 = this.b;
        int iN2 = j39Var.N(Float.intBitsToFloat((int) (j4 >> 32))) * i2;
        int i3 = qugVar.b;
        int i4 = qugVar.c;
        int i5 = i + iN2;
        int i6 = (int) (j2 >> 32);
        int i7 = (i4 - i6) + iN2;
        int i8 = (int) (j >> 32);
        int i9 = (i8 - i6) - iN;
        jzk jzkVar = this.c;
        boolean z = jzkVar instanceof hzk;
        Object obj = null;
        izk izkVar = izk.a;
        if (z) {
            j3 = j4;
            int iB = (((int) (((((long) ((qugVar.b() / 2) + i3)) & 4294967295L) | (((long) ((qugVar.g() / 2) + i)) << 32)) >> 32)) - (i6 / 2)) + iN2;
            if (iN <= i9) {
                iN = ixr.d(iB, iN, i9);
            }
        } else {
            j3 = j4;
            if (!Intrinsics.f(jzkVar, izkVar)) {
                k530.a();
                return 0L;
            }
            if (huhVar == huhVar2) {
                Integer numValueOf = Integer.valueOf(i5);
                Integer numValueOf2 = Integer.valueOf(i7);
                if (i >= 0) {
                    iN = i9;
                }
                sequenceS = w52.s(new Integer[]{numValueOf, numValueOf2, Integer.valueOf(iN)});
            } else {
                Integer numValueOf3 = Integer.valueOf(i7);
                Integer numValueOf4 = Integer.valueOf(i5);
                if (i4 > i8) {
                    iN = i9;
                }
                sequenceS = w52.s(new Integer[]{numValueOf3, numValueOf4, Integer.valueOf(iN)});
            }
            Iterator it = sequenceS.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int iIntValue = ((Number) next).intValue();
                if (iIntValue >= 0 && iIntValue + i6 <= i8) {
                    break;
                }
            }
            Integer num = (Integer) next;
            iN = num != null ? num.intValue() : i7;
        }
        int iN3 = j39Var.N(48.0f);
        int iN4 = j39Var.N(Float.intBitsToFloat((int) (j3 & 4294967295L)));
        hzk hzkVar = z ? (hzk) jzkVar : null;
        Integer numValueOf5 = hzkVar != null ? Integer.valueOf(-j39Var.N(hzkVar.a)) : null;
        int iIntValue2 = (numValueOf5 != null ? numValueOf5.intValue() : 0) + iN4;
        int i10 = (int) (j2 & 4294967295L);
        int iIntValue3 = (i3 - i10) + iIntValue2;
        int i11 = (i3 - (i10 / 2)) + iIntValue2;
        int i12 = (int) (j & 4294967295L);
        int i13 = (i12 - i10) - iN3;
        if (z) {
            int iN5 = i3 + iN4 + j39Var.N(((hzk) jzkVar).a);
            if (iIntValue3 < 0 || iIntValue3 + i10 > i12 - iN3) {
                if (iN5 < iN3 || iN5 + i10 > i12 - iN3) {
                    if (i13 < iN3) {
                        i13 = iN3;
                    }
                    iIntValue3 = ixr.d(iN5, iN3, i13);
                } else {
                    iIntValue3 = iN5;
                }
            }
        } else {
            if (!Intrinsics.f(jzkVar, izkVar)) {
                k530.a();
                return 0L;
            }
            for (Object obj2 : w52.s(new Integer[]{Integer.valueOf(Math.max(i3 + iIntValue2, iN3)), Integer.valueOf(iIntValue3), Integer.valueOf(i11), Integer.valueOf(i13)})) {
                int iIntValue4 = ((Number) obj2).intValue();
                if (iIntValue4 >= iN3 && iIntValue4 + i10 <= i12 - iN3) {
                    obj = obj2;
                    break;
                }
            }
            Integer num2 = (Integer) obj;
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            }
        }
        this.e.invoke(qugVar, new qug(iN, iIntValue3, i6 + iN, i10 + iIntValue3));
        return (((long) iN) << 32) | (((long) iIntValue3) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ulk) {
            ulk ulkVar = (ulk) obj;
            if (this.b == ulkVar.b && Intrinsics.f(this.c, ulkVar.c) && Intrinsics.f(this.d, ulkVar.d) && Intrinsics.f(this.e, ulkVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + hp9.a(this.b) + ", horizontalPlacement=" + this.c + ", density=" + this.d + ", onPositionCalculated=" + this.e + ")";
    }
}
