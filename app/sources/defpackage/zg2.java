package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zg2 {
    public final bpy a;
    public final cpy b;
    public final boolean c;
    public final boolean d;

    public zg2(bpy bpyVar, bpy bpyVar2, int i) {
        bpyVar2 = (i & 2) != 0 ? null : bpyVar2;
        boolean z = (i & 4) != 0;
        boolean z2 = (i & 8) == 0;
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg2)) {
            return false;
        }
        zg2 zg2Var = (zg2) obj;
        return this.a.equals(zg2Var.a) && Intrinsics.f(this.b, zg2Var.b) && this.c == zg2Var.c && this.d == zg2Var.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a.a) * 31;
        cpy cpyVar = this.b;
        return Boolean.hashCode(this.d) + jg3.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthHeaderConfig(title=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", showBackButton=");
        return rr4.m(", invisibleToUser=", ")", sb, this.c, this.d);
    }
}
