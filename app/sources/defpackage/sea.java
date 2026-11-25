package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class sea {
    public static final rea Companion = new rea();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qba(4))};
    public final List a;

    public sea(bge bgeVar) {
        bgeVar.getClass();
        bge.Companion.getClass();
        List listC = a.c(bgeVar.getSerializedName());
        listC.getClass();
        this.a = listC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sea) && Intrinsics.f(this.a, ((sea) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Request(requestedFeatures=", ")", this.a);
    }

    public /* synthetic */ sea(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            waj.j0(i, 1, qea.a.getDescriptor());
            throw null;
        }
    }
}
