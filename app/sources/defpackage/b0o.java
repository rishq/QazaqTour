package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b0o {
    public final h40 a;
    public final boolean b;
    public final eez c;
    public final boolean d;

    public b0o(h40 h40Var, boolean z, eez eezVar, boolean z2) {
        eezVar.getClass();
        this.a = h40Var;
        this.b = z;
        this.c = eezVar;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0o)) {
            return false;
        }
        b0o b0oVar = (b0o) obj;
        return Intrinsics.f(this.a, b0oVar.a) && this.b == b0oVar.b && this.c == b0oVar.c && this.d == b0oVar.d;
    }

    public final int hashCode() {
        h40 h40Var = this.a;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + jg3.b((h40Var == null ? 0 : h40Var.hashCode()) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "RecorderState(mapIdentity=" + this.a + ", isOffRoute=" + this.b + ", status=" + this.c + ", hasProgress=" + this.d + ")";
    }
}
