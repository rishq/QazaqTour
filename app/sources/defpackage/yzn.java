package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yzn implements a0o {
    public final h40 a;
    public final vie b;
    public final long c;

    public yzn(long j, h40 h40Var, vie vieVar) {
        this.a = h40Var;
        this.b = vieVar;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yzn)) {
            return false;
        }
        yzn yznVar = (yzn) obj;
        return Intrinsics.f(this.a, yznVar.a) && Intrinsics.f(this.b, yznVar.b) && this.c == yznVar.c;
    }

    public final int hashCode() {
        h40 h40Var = this.a;
        int iHashCode = (h40Var == null ? 0 : h40Var.hashCode()) * 31;
        vie vieVar = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (vieVar != null ? vieVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Alert(mapIdentity=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", triggeringIntervalMs=");
        return d6e.r(sb, ")", this.c);
    }
}
