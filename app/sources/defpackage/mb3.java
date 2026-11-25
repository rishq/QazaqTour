package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mb3 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public mb3(int... iArr) {
        List listM0;
        this.a = iArr;
        Integer numB = w52.B(0, iArr);
        this.b = numB != null ? numB.intValue() : -1;
        Integer numB2 = w52.B(1, iArr);
        this.c = numB2 != null ? numB2.intValue() : -1;
        Integer numB3 = w52.B(2, iArr);
        this.d = numB3 != null ? numB3.intValue() : -1;
        if (iArr.length <= 3) {
            listM0 = y9a.b;
        } else {
            if (iArr.length > 1024) {
                k530.l(rr4.p(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), iArr.length, CoreConstants.DOT));
                throw null;
            }
            listM0 = CollectionsKt.M0(new u3(new s52(iArr), 3, iArr.length));
        }
        this.e = listM0;
    }

    public final boolean a(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        mb3 mb3Var = (mb3) obj;
        return this.b == mb3Var.b && this.c == mb3Var.c && this.d == mb3Var.d && Intrinsics.f(this.e, mb3Var.e);
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = (i * 31) + this.c + i;
        int i3 = (i2 * 31) + this.d + i2;
        return this.e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : CollectionsKt.b0(arrayList, ".", null, null, null, 62);
    }
}
