package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hl4 {
    public final String a;
    public final bpy b;
    public final boolean c;
    public final x8g d;
    public final ufx e;

    public hl4(String str, bpy bpyVar, boolean z, x8g x8gVar, ufx ufxVar) {
        str.getClass();
        this.a = str;
        this.b = bpyVar;
        this.c = z;
        this.d = x8gVar;
        this.e = ufxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl4)) {
            return false;
        }
        hl4 hl4Var = (hl4) obj;
        return Intrinsics.f(this.a, hl4Var.a) && this.b.equals(hl4Var.b) && this.c == hl4Var.c && Intrinsics.f(this.d, hl4Var.d) && Intrinsics.f(this.e, hl4Var.e);
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31, this.c);
        x8g x8gVar = this.d;
        int iHashCode = (iB + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31;
        ufx ufxVar = this.e;
        return iHashCode + (ufxVar != null ? ufxVar.hashCode() : 0);
    }

    public final String toString() {
        return "ChipOption(uid=" + this.a + ", label=" + this.b + ", isSelected=" + this.c + ", icon=" + this.d + ", iconTint=" + this.e + ")";
    }
}
