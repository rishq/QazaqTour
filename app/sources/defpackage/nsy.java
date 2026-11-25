package defpackage;

import com.alltrails.model.MapIdentifier;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nsy {
    public final MapIdentifier a;
    public final List b;
    public final Map c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ nsy(MapIdentifier mapIdentifier, List list, Map map, boolean z, int i) {
        this(mapIdentifier, list, map, (i & 8) == 0, (i & 16) != 0 ? false : z);
    }

    public static nsy a(nsy nsyVar, boolean z) {
        MapIdentifier mapIdentifier = nsyVar.a;
        List list = nsyVar.b;
        Map map = nsyVar.c;
        boolean z2 = nsyVar.d;
        nsyVar.getClass();
        mapIdentifier.getClass();
        return new nsy(mapIdentifier, list, map, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nsy)) {
            return false;
        }
        nsy nsyVar = (nsy) obj;
        return Intrinsics.f(this.a, nsyVar.a) && Intrinsics.f(this.b, nsyVar.b) && Intrinsics.f(this.c, nsyVar.c) && this.d == nsyVar.d && this.e == nsyVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map map = this.c;
        return Boolean.hashCode(this.e) + jg3.b((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TileDownloadResources(mapIdentifier=");
        sb.append(this.a);
        sb.append(", mapLayerDownloads=");
        sb.append(this.b);
        sb.append(", mapLayerDownloadTileStatuses=");
        sb.append(this.c);
        sb.append(", isLoading=");
        sb.append(this.d);
        sb.append(", isSmartDownloaded=");
        return u.m(")", sb, this.e);
    }

    public nsy(MapIdentifier mapIdentifier, List list, Map map, boolean z, boolean z2) {
        mapIdentifier.getClass();
        this.a = mapIdentifier;
        this.b = list;
        this.c = map;
        this.d = z;
        this.e = z2;
    }
}
