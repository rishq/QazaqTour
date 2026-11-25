package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d5v {
    public final vou a;
    public final String b;
    public final String c;

    public d5v(vou vouVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = vouVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5v)) {
            return false;
        }
        d5v d5vVar = (d5v) obj;
        return this.a.equals(d5vVar.a) && Intrinsics.f(this.b, d5vVar.b) && Intrinsics.f(this.c, d5vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreparedItem(item=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", location=");
        return u.p(sb, this.c, ")");
    }
}
