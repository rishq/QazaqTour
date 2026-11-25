package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aqg implements dqg {
    public final zpg a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final float f;

    public aqg(zpg zpgVar, int i, int i2, String str, String str2, float f) {
        str.getClass();
        str2.getClass();
        this.a = zpgVar;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
        this.f = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aqg)) {
            return false;
        }
        aqg aqgVar = (aqg) obj;
        return this.a == aqgVar.a && this.b == aqgVar.b && this.c == aqgVar.c && Intrinsics.f(this.d, aqgVar.d) && Intrinsics.f(this.e, aqgVar.e) && Float.compare(this.f, aqgVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fbu.a(fbu.a(d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressTrackerContentSection(state=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", target=");
        jwo.n(this.c, ", label=", this.d, ", trailingLabel=", sb);
        sb.append(this.e);
        sb.append(", progressFraction=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
