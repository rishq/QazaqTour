package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z8g {
    public final x8g a;
    public final x8g b;

    public z8g(x8g x8gVar, x8g x8gVar2) {
        x8gVar.getClass();
        x8gVar2.getClass();
        this.a = x8gVar;
        this.b = x8gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z8g)) {
            return false;
        }
        z8g z8gVar = (z8g) obj;
        return Intrinsics.f(this.a, z8gVar.a) && Intrinsics.f(this.b, z8gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "IconSources(wire=" + this.a + ", colored=" + this.b + ")";
    }
}
