package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class a2p {
    public static final z1p Companion = new z1p();
    public final w8h a;

    public /* synthetic */ a2p(int i, w8h w8hVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = w8hVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a2p) && Intrinsics.f(this.a, ((a2p) obj).a);
    }

    public final int hashCode() {
        w8h w8hVar = this.a;
        if (w8hVar == null) {
            return 0;
        }
        return w8hVar.b.hashCode();
    }

    public final String toString() {
        return "PaintJson(fillColor=" + this.a + ")";
    }
}
