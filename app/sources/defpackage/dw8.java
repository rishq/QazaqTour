package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dw8 {
    public final nhy a;
    public final int b;
    public final File c;
    public final edk d;

    public dw8(nhy nhyVar, int i, File file) {
        edk edkVar = edk.Large;
        nhyVar.getClass();
        edkVar.getClass();
        this.a = nhyVar;
        this.b = i;
        this.c = file;
        this.d = edkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw8)) {
            return false;
        }
        dw8 dw8Var = (dw8) obj;
        return Intrinsics.f(this.a, dw8Var.a) && this.b == dw8Var.b && this.c.equals(dw8Var.c) && this.d == dw8Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "PngTerrainTile(terrainTileCoordinates=" + this.a + ", zoom=" + d6e.h(this.b, "TileZoomLevel(value=", ")") + ", file=" + this.c + ", tileSizePx=" + this.d + ")";
    }
}
