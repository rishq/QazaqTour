package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class r6b {
    public static final q6b Companion = new q6b();
    public final String a;
    public final String b;

    public /* synthetic */ r6b(int i, String str, String str2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, p6b.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6b)) {
            return false;
        }
        r6b r6bVar = (r6b) obj;
        return Intrinsics.f(this.a, r6bVar.a) && Intrinsics.f(this.b, r6bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("EditCustomVariant(expKey=", this.a, ", variantName=", this.b, ")");
    }

    public r6b(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
