package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z4r {
    public final bpy a;
    public final bpy b;
    public final x8g c;
    public final boolean d;
    public final boolean e;

    public z4r(bpy bpyVar, bpy bpyVar2, x8g x8gVar, boolean z, boolean z2) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = x8gVar;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z4r)) {
            return false;
        }
        z4r z4rVar = (z4r) obj;
        return this.a.equals(z4rVar.a) && this.b.equals(z4rVar.b) && Intrinsics.f(this.c, z4rVar.c) && this.d == z4rVar.d && this.e == z4rVar.e;
    }

    public final int hashCode() {
        int iA = d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
        x8g x8gVar = this.c;
        return Boolean.hashCode(this.e) + jg3.b((iA + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryButtonState(text=");
        sb.append(this.a);
        sb.append(", clickLabel=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", isLoading=");
        sb.append(this.d);
        sb.append(", isAccent=");
        return u.m(")", sb, this.e);
    }
}
