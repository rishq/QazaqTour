package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class arl extends oul {
    public static final zql Companion = new zql();
    public final String b;
    public final boolean c;
    public final boolean d;

    public /* synthetic */ arl(String str, int i, boolean z, boolean z2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, yql.a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof arl)) {
            return false;
        }
        arl arlVar = (arl) obj;
        return Intrinsics.f(this.b, arlVar.b) && this.c == arlVar.c && this.d == arlVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return u.m(")", sh5.r(this.c, "Challenge(challengeId=", this.b, ", shouldAutoJoin=", ", shouldShare="), this.d);
    }

    public arl(String str, boolean z, boolean z2) {
        this.b = str;
        this.c = z;
        this.d = z2;
    }
}
