package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class zba {
    public static final sba Companion = new sba();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qba(0))};
    public final List a;

    public /* synthetic */ zba(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, rba.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zba) && Intrinsics.f(this.a, ((zba) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Response(mapVideos=", ")", this.a);
    }
}
