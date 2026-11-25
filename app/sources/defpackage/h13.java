package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h13 {
    public final float a;
    public final cpy b;
    public final boolean c;

    public h13(float f, cpy cpyVar, boolean z) {
        this.a = f;
        this.b = cpyVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h13)) {
            return false;
        }
        h13 h13Var = (h13) obj;
        return Float.compare(this.a, h13Var.a) == 0 && Intrinsics.f(this.b, h13Var.b) && this.c == h13Var.c;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        cpy cpyVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BarGraphValue(value=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", bold=");
        return u.m(")", sb, this.c);
    }

    public /* synthetic */ h13(float f, cpy cpyVar, int i) {
        this(f, (i & 2) != 0 ? null : cpyVar, false);
    }
}
