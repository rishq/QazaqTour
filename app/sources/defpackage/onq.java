package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class onq implements qnq {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public onq(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof onq)) {
            return false;
        }
        onq onqVar = (onq) obj;
        return Intrinsics.f(this.a, onqVar.a) && Intrinsics.f(this.b, onqVar.b) && this.c == onqVar.c && this.d == onqVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", isMetric=", ")", rr4.w("Stats(distance=", this.a, ", elevation=", this.b, ", fromTrailhead="), this.c, this.d);
    }
}
