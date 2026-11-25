package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class hia {
    public static final dia Companion = new dia();
    public static final xvh[] c;
    public final Map a;
    public final List b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new qba((byte) 11)), myh.a(f2iVar, new qba((byte) 12))};
    }

    public /* synthetic */ hia(int i, Map map, List list) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, cia.a.getDescriptor());
            throw null;
        }
        this.a = map;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hia)) {
            return false;
        }
        hia hiaVar = (hia) obj;
        return Intrinsics.f(this.a, hiaVar.a) && Intrinsics.f(this.b, hiaVar.b);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "PublicLandsStyleResponse(sources=" + this.a + ", layers=" + this.b + ")";
    }
}
