package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bsh {
    public final Map a;
    public final k9p b;
    public final List c;
    public final boolean d;

    public bsh(Map map, k9p k9pVar, List list, boolean z) {
        list.getClass();
        this.a = map;
        this.b = k9pVar;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bsh)) {
            return false;
        }
        bsh bshVar = (bsh) obj;
        return this.a.equals(bshVar.a) && this.b.equals(bshVar.b) && Intrinsics.f(this.c, bshVar.c) && this.d == bshVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "LayerDownloadStatusUiModel(layerDownloadStatuses=" + this.a + ", parkDownloadStatus=" + this.b + ", areaDownloadStatus=" + this.c + ", isSmartDownload=" + this.d + ")";
    }
}
