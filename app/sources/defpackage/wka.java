package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wka {
    public static final vka Companion = new vka();
    public final cka a;

    public /* synthetic */ wka(int i, cka ckaVar) {
        if (1 == (i & 1)) {
            this.a = ckaVar;
        } else {
            waj.j0(i, 1, uka.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wka) && Intrinsics.f(this.a, ((wka) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Stamp(image=" + this.a + ")";
    }
}
