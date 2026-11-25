package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sq1 {
    public final String a;
    public final cpy b;
    public final uoy c;
    public final u8g d;

    public sq1(String str, cpy cpyVar, uoy uoyVar, u8g u8gVar) {
        str.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = uoyVar;
        this.d = u8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq1)) {
            return false;
        }
        sq1 sq1Var = (sq1) obj;
        return Intrinsics.f(this.a, sq1Var.a) && this.b.equals(sq1Var.b) && this.c.equals(sq1Var.c) && this.d.equals(sq1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "AppliedFilterChipUiModel(filterFieldUid=" + this.a + ", displayText=" + this.b + ", onClearClickLabel=" + this.c + ", startIcon=" + this.d + ")";
    }
}
