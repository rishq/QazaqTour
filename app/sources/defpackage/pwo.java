package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class pwo {
    public static final owo Companion = new owo();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new vpo(4))};
    public final swo a;
    public final List b;

    public pwo(int i, swo swoVar, List list) {
        this.a = (i & 1) == 0 ? null : swoVar;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwo)) {
            return false;
        }
        pwo pwoVar = (pwo) obj;
        return Intrinsics.f(this.a, pwoVar.a) && Intrinsics.f(this.b, pwoVar.b);
    }

    public final int hashCode() {
        swo swoVar = this.a;
        return this.b.hashCode() + ((swoVar == null ? 0 : swoVar.hashCode()) * 31);
    }

    public final String toString() {
        return "PageUiEnvelopeDto(meta=" + this.a + ", sections=" + this.b + ")";
    }
}
