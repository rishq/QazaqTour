package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class joh {
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public joh(String str, String str2, int i) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = uq50.b(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof joh)) {
            return false;
        }
        joh johVar = (joh) obj;
        return Intrinsics.f(this.a, johVar.a) && this.b.equals(johVar.b) && this.c == johVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d6e.q(rr4.w("LandManager(id=", this.a, ", displayName=", this.b, ", colorArgb="), ")", this.c);
    }
}
