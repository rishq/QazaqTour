package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jqg implements nqg {
    public final eir a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final float f;

    public jqg(eir eirVar, int i, int i2, String str, String str2, float f) {
        eirVar.getClass();
        str.getClass();
        this.a = eirVar;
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
        if (!(obj instanceof jqg)) {
            return false;
        }
        jqg jqgVar = (jqg) obj;
        return this.a == jqgVar.a && this.b == jqgVar.b && this.c == jqgVar.c && Intrinsics.f(this.d, jqgVar.d) && Intrinsics.f(this.e, jqgVar.e) && Float.compare(this.f, jqgVar.f) == 0;
    }

    public final int hashCode() {
        int iA = fbu.a(d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        String str = this.e;
        return Float.hashCode(this.f) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressTrackerSection(state=");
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
