package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dm00 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final int e;
    public final String f;

    /* JADX WARN: Illegal instructions before constructor call */
    public dm00(int i, int i2, ArrayList arrayList, List list) {
        List list2 = (i2 & 1) != 0 ? y9a.b : arrayList;
        List list3 = (i2 & 2) != 0 ? y9a.b : list;
        y9a y9aVar = y9a.b;
        this(list2, list3, y9aVar, y9aVar, (i2 & 16) != 0 ? 0 : i, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm00)) {
            return false;
        }
        dm00 dm00Var = (dm00) obj;
        return Intrinsics.f(this.a, dm00Var.a) && Intrinsics.f(this.b, dm00Var.b) && Intrinsics.f(this.c, dm00Var.c) && Intrinsics.f(this.d, dm00Var.d) && this.e == dm00Var.e && Intrinsics.f(this.f, dm00Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + d6e.a(this.e, fbu.b(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbX = rr4.x("Bucket(labels=", ", visits=", ", busyLabelIndices=", this.a, this.b);
        rr4.C(sbX, this.c, ", busyLabels=", this.d, ", selectedBarIndex=");
        sbX.append(this.e);
        sbX.append(", selectedTrafficLabel=");
        sbX.append(this.f);
        sbX.append(")");
        return sbX.toString();
    }

    public dm00(List list, List list2, List list3, List list4, int i, String str) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = i;
        this.f = str;
    }
}
