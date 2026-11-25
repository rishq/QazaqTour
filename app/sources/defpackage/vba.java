package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class vba {
    public static final uba Companion = new uba();
    public final long a;
    public final long b;
    public final yba c;

    public /* synthetic */ vba(int i, long j, long j2, yba ybaVar) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, tba.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        this.c = ybaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vba)) {
            return false;
        }
        vba vbaVar = (vba) obj;
        return this.a == vbaVar.a && this.b == vbaVar.b && Intrinsics.f(this.c, vbaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MapVideo(id=", ", mapId=");
        sbP.append(this.b);
        sbP.append(", video=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
