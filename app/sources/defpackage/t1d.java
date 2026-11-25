package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t1d {
    public final Map a;
    public final k9p b;
    public final List c;
    public final boolean d;

    public t1d(Map map, k9p k9pVar, List list, boolean z) {
        this.a = map;
        this.b = k9pVar;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1d)) {
            return false;
        }
        t1d t1dVar = (t1d) obj;
        return this.a.equals(t1dVar.a) && this.b.equals(t1dVar.b) && this.c.equals(t1dVar.c) && this.d == t1dVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "DownloadState(mapLayerDownloads=" + this.a + ", parkDownload=" + this.b + ", areaDownload=" + this.c + ", isSmartDownload=" + this.d + ")";
    }
}
