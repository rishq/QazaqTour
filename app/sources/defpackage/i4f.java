package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i4f {
    public final int a;
    public final int b;
    public final Integer c;

    public i4f(int i, int i2, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4f)) {
            return false;
        }
        i4f i4fVar = (i4f) obj;
        return this.a == i4fVar.a && this.b == i4fVar.b && Intrinsics.f(this.c, i4fVar.c);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return iA + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return jwo.l(d6e.s(this.a, this.b, "GraphSize(widthPx=", ", canvasHeightPx=", ", xAxisHeightPx="), this.c, ")");
    }
}
