package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v0g {
    public final String a;
    public final String b;
    public final boolean c;

    public v0g(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public static v0g a(v0g v0gVar, boolean z) {
        String str = v0gVar.a;
        String str2 = v0gVar.b;
        v0gVar.getClass();
        v0gVar.getClass();
        str.getClass();
        str2.getClass();
        return new v0g(str, str2, z);
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0g)) {
            return false;
        }
        v0g v0gVar = (v0g) obj;
        return Intrinsics.f(this.a, v0gVar.a) && Intrinsics.f(this.b, v0gVar.b) && this.c == v0gVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return u.m(", isLoading=false)", rr4.w("HorizontalTagItem(key=", this.a, ", name=", this.b, ", isSelected="), this.c);
    }
}
