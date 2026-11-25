package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class aln {
    public static final zkn Companion = new zkn();
    public final String a;
    public final String b;
    public final boolean c;

    public /* synthetic */ aln(int i, boolean z, String str, String str2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ykn.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aln)) {
            return false;
        }
        aln alnVar = (aln) obj;
        return Intrinsics.f(this.a, alnVar.a) && Intrinsics.f(this.b, alnVar.b) && this.c == alnVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", rr4.w("Safety(title=", this.a, ", description=", this.b, ", descriptionInRequestedLanguage="), this.c);
    }
}
