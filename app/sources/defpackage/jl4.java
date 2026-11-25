package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jl4 {
    public final String a;
    public final x8g b;

    public jl4(String str, x8g x8gVar) {
        str.getClass();
        this.a = str;
        this.b = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl4)) {
            return false;
        }
        jl4 jl4Var = (jl4) obj;
        return Intrinsics.f(this.a, jl4Var.a) && Intrinsics.f(this.b, jl4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        x8g x8gVar = this.b;
        return iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode());
    }

    public final String toString() {
        return "ChipsProps(label=" + this.a + ", icon=" + this.b + ")";
    }
}
