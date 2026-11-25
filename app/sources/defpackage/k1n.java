package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k1n extends hsi {
    public final Long b;
    public final int c;
    public final String d;

    public k1n(int i, Long l, String str) {
        super(new ajt(zi3.B(str), i, l));
        this.b = l;
        this.c = i;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1n)) {
            return false;
        }
        k1n k1nVar = (k1n) obj;
        return Intrinsics.f(this.b, k1nVar.b) && this.c == k1nVar.c && Intrinsics.f(this.d, k1nVar.d);
    }

    public final int hashCode() {
        Long l = this.b;
        int iA = d6e.a(this.c, (l == null ? 0 : l.hashCode()) * 31, 31);
        String str = this.d;
        return iA + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowStarsClicked(trailId=");
        sb.append(this.b);
        sb.append(", numStarts=");
        sb.append(this.c);
        sb.append(", activityUid=");
        return u.p(sb, this.d, ")");
    }
}
