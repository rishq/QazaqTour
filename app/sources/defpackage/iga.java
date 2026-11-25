package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iga {
    public static final ega Companion = new ega();
    public final hga a;

    public /* synthetic */ iga(int i, hga hgaVar) {
        if (1 == (i & 1)) {
            this.a = hgaVar;
        } else {
            waj.j0(i, 1, dga.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iga) && Intrinsics.f(this.a, ((iga) obj).a);
    }

    public final int hashCode() {
        hga hgaVar = this.a;
        if (hgaVar == null) {
            return 0;
        }
        return hgaVar.hashCode();
    }

    public final String toString() {
        return "Response(navModal=" + this.a + ")";
    }
}
