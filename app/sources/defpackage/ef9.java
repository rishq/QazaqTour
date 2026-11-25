package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ef9 {
    public static final df9 Companion = new df9();
    public final String a;
    public final String b;

    public /* synthetic */ ef9(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, cf9.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef9)) {
            return false;
        }
        ef9 ef9Var = (ef9) obj;
        return Intrinsics.f(this.a, ef9Var.a) && Intrinsics.f(this.b, ef9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("DifficultyChipDetail(uid=", this.a, ", display=", this.b, ")");
    }

    public ef9(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
