package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i200 implements j200 {
    public final x8g a;
    public final e9g b;

    public i200(x8g x8gVar, e9g e9gVar) {
        this.a = x8gVar;
        this.b = e9gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i200)) {
            return false;
        }
        i200 i200Var = (i200) obj;
        return Intrinsics.f(this.a, i200Var.a) && Intrinsics.f(this.b, i200Var.b);
    }

    public final int hashCode() {
        x8g x8gVar = this.a;
        return this.b.hashCode() + ((x8gVar == null ? 0 : x8gVar.hashCode()) * 31);
    }

    public final String toString() {
        return "OnTrailDirections(icon=" + this.a + ", iconStyle=" + this.b + ")";
    }

    public /* synthetic */ i200(x8g x8gVar) {
        this(x8gVar, c9g.b);
    }
}
