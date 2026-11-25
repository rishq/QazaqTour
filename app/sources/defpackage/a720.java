package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a720 implements Comparable {
    public final int b;
    public final int c;
    public final int d;
    public final ArrayList e;

    public a720(int i, int i2, int i3, ArrayList arrayList) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = arrayList;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a720 a720Var = (a720) obj;
        a720Var.getClass();
        return Intrinsics.g((this.c * 100) + (this.b * 10000) + this.d, (a720Var.c * 100) + (a720Var.b * 10000) + a720Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a720)) {
            return false;
        }
        a720 a720Var = (a720) obj;
        return this.b == a720Var.b && this.c == a720Var.c && this.d == a720Var.d && this.e.equals(a720Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + d6e.a(this.d, d6e.a(this.c, Integer.hashCode(this.b) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.b, this.c, "Stat(year=", ", month=", ", day=");
        sbS.append(this.d);
        sbS.append(", map=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
