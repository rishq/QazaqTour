package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b3w implements g3w {
    public final String a;
    public final String b;

    public b3w(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3w)) {
            return false;
        }
        b3w b3wVar = (b3w) obj;
        return Intrinsics.f(this.a, b3wVar.a) && this.b.equals(b3wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("CopyLink(label=", this.a, ", link=", this.b, ")");
    }
}
