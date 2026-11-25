package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class igx implements rgx {
    public static final hgx Companion = new hgx();
    public final j2t a;

    public /* synthetic */ igx(int i, j2t j2tVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = j2tVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof igx) && Intrinsics.f(this.a, ((igx) obj).a);
    }

    public final int hashCode() {
        j2t j2tVar = this.a;
        if (j2tVar == null) {
            return 0;
        }
        return j2tVar.hashCode();
    }

    public final String toString() {
        return "Base(deeplinkRetentionOffer=" + this.a + ")";
    }

    public igx(j2t j2tVar) {
        this.a = j2tVar;
    }
}
