package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class kqo {
    public static final qpo Companion = new qpo();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new c3n(27))};
    public final List a;

    public /* synthetic */ kqo(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kqo) {
            return this.a.equals(((kqo) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("OverlaysMetadataResponse(items=", ")", this.a);
    }
}
