package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class l6u {
    public static final k6u Companion = new k6u();
    public final String a;
    public final String b;

    public /* synthetic */ l6u(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, j6u.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6u)) {
            return false;
        }
        l6u l6uVar = (l6u) obj;
        return Intrinsics.f(this.a, l6uVar.a) && Intrinsics.f(this.b, l6uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("AlertApiModel(level=", this.a, ", message=", this.b, ")");
    }
}
