package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s8g implements u8g {
    public final x8g a;
    public final cpy b;
    public final e9g c;

    public s8g(x8g x8gVar, cpy cpyVar, e9g e9gVar) {
        this.a = x8gVar;
        this.b = cpyVar;
        this.c = e9gVar;
    }

    public final cpy a() {
        return this.b;
    }

    public final e9g b() {
        return this.c;
    }

    public final x8g c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8g)) {
            return false;
        }
        s8g s8gVar = (s8g) obj;
        return Intrinsics.f(this.a, s8gVar.a) && Intrinsics.f(this.b, s8gVar.b) && Intrinsics.f(this.c, s8gVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Icon(value=" + this.a + ", contentDescription=" + this.b + ", style=" + this.c + ")";
    }
}
