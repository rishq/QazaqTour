package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m2y {
    public final String a;
    public final czx b;
    public final String c;
    public final String d;

    public m2y(String str, czx czxVar, String str2, String str3) {
        czxVar.getClass();
        this.a = str;
        this.b = czxVar;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2y)) {
            return false;
        }
        m2y m2yVar = (m2y) obj;
        return this.a.equals(m2yVar.a) && this.b == m2yVar.b && this.c.equals(m2yVar.c) && Intrinsics.f(this.d, m2yVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskRowUi(name=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", duration=");
        return rr4.r(sb, this.c, ", error=", this.d, ")");
    }
}
