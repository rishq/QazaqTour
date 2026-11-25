package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class muc {
    public static final ntc Companion = new ntc();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new jyb(26))};
    public final Boolean a;
    public final List b;

    public muc(int i, Boolean bool, List list) {
        this.a = (i & 1) == 0 ? null : bool;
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
        if (!(obj instanceof muc)) {
            return false;
        }
        muc mucVar = (muc) obj;
        return Intrinsics.f(this.a, mucVar.a) && Intrinsics.f(this.b, mucVar.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        return this.b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31);
    }

    public final String toString() {
        return "FetchTaggedPetsResponse(viewerCanTag=" + this.a + ", pets=" + this.b + ")";
    }
}
