package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class paq {
    public static final oaq Companion = new oaq();
    public final long a;
    public final String b;

    public /* synthetic */ paq(int i, long j, String str) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, naq.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof paq)) {
            return false;
        }
        paq paqVar = (paq) obj;
        return this.a == paqVar.a && Intrinsics.f(this.b, paqVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PlaceholderPhoto(photoId=", ", thumbHash=", this.b);
        sbS.append(")");
        return sbS.toString();
    }

    public paq(long j, String str) {
        this.a = j;
        this.b = str;
    }
}
