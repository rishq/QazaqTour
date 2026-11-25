package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i6a implements p6a {
    public final m6a a;
    public final bpy b;
    public final bpy c;
    public final bpy d;
    public final cpy e;

    public i6a(m6a m6aVar, bpy bpyVar, bpy bpyVar2, bpy bpyVar3, cpy cpyVar) {
        cpyVar.getClass();
        this.a = m6aVar;
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = bpyVar3;
        this.e = cpyVar;
    }

    @Override // defpackage.p6a
    public final o6a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i6a)) {
            return false;
        }
        i6a i6aVar = (i6a) obj;
        return this.a.equals(i6aVar.a) && this.b.equals(i6aVar.b) && this.c.equals(i6aVar.c) && this.d.equals(i6aVar.d) && Intrinsics.f(this.e, i6aVar.e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + jg3.b(rr4.b(this.e, d6e.a(this.d.a, d6e.a(this.c.a, d6e.a(this.b.a, this.a.a.hashCode() * 31, 31), 31), 31), 31), 31, true);
    }

    public final String toString() {
        return "Standard(style=" + this.a + ", featureName=" + this.b + ", title=" + this.c + ", subtitle=" + this.d + ", ctaButton=" + this.e + ", showIcon=true, showTierBadge=true)";
    }
}
