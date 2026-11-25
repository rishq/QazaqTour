package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vor {
    public final String a;
    public final String b;
    public final int c;

    public vor(String str, String str2, int i) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vor)) {
            return false;
        }
        vor vorVar = (vor) obj;
        return Intrinsics.f(this.a, vorVar.a) && this.b.equals(vorVar.b) && this.c == vorVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d6e.q(rr4.w("PublicLandsManager(code=", this.a, ", displayName=", this.b, ", colorArgb="), ")", this.c);
    }
}
