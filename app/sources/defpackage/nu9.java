package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nu9 implements ewq {
    public final long b;
    public final j39 c;
    public final Function2 d;

    public nu9(long j, j39 j39Var, Function2 function2) {
        this.b = j;
        this.c = j39Var;
        this.d = function2;
    }

    @Override // defpackage.ewq
    public final long b(qug qugVar, long j, huh huhVar, long j2) {
        Sequence sequenceS;
        Object obj;
        Object next;
        j39 j39Var = this.c;
        int iN = j39Var.N(48.0f);
        long j3 = this.b;
        int iN2 = j39Var.N(Float.intBitsToFloat((int) (j3 >> 32)));
        huh huhVar2 = huh.Ltr;
        int i = iN2 * (huhVar == huhVar2 ? 1 : -1);
        int iN3 = j39Var.N(Float.intBitsToFloat((int) (j3 & 4294967295L)));
        int i2 = qugVar.a;
        int i3 = qugVar.c;
        int i4 = i2 + i;
        int i5 = (int) (j2 >> 32);
        int iIntValue = (i3 - i5) + i;
        int i6 = (int) (j >> 32);
        int i7 = i6 - i5;
        if (huhVar == huhVar2) {
            Integer numValueOf = Integer.valueOf(i4);
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            if (qugVar.a < 0) {
                i7 = 0;
            }
            sequenceS = w52.s(new Integer[]{numValueOf, numValueOf2, Integer.valueOf(i7)});
        } else {
            Integer numValueOf3 = Integer.valueOf(iIntValue);
            Integer numValueOf4 = Integer.valueOf(i4);
            if (i3 <= i6) {
                i7 = 0;
            }
            sequenceS = w52.s(new Integer[]{numValueOf3, numValueOf4, Integer.valueOf(i7)});
        }
        Iterator it = sequenceS.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue2 = ((Number) next).intValue();
            if (iIntValue2 >= 0 && iIntValue2 + i5 <= i6) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            iIntValue = num.intValue();
        }
        int iMax = Math.max(qugVar.d + iN3, iN);
        int i8 = qugVar.b;
        int i9 = (int) (j2 & 4294967295L);
        int iIntValue3 = (i8 - i9) + iN3;
        int i10 = (i8 - (i9 / 2)) + iN3;
        int i11 = (int) (j & 4294967295L);
        for (Object obj2 : w52.s(new Integer[]{Integer.valueOf(iMax), Integer.valueOf(iIntValue3), Integer.valueOf(i10), Integer.valueOf((i11 - i9) - iN)})) {
            int iIntValue4 = ((Number) obj2).intValue();
            if (iIntValue4 >= iN && iIntValue4 + i9 <= i11 - iN) {
                obj = obj2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            iIntValue3 = num2.intValue();
        }
        this.d.invoke(qugVar, new qug(iIntValue, iIntValue3, i5 + iIntValue, i9 + iIntValue3));
        return (((long) iIntValue) << 32) | (((long) iIntValue3) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nu9) {
            nu9 nu9Var = (nu9) obj;
            if (this.b == nu9Var.b && Intrinsics.f(this.c, nu9Var.c) && Intrinsics.f(this.d, nu9Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) hp9.a(this.b)) + ", density=" + this.c + ", onPositionCalculated=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
