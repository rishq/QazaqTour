package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jko implements lko {
    public final jhy a;

    public jko(jhy jhyVar) {
        jhyVar.getClass();
        this.a = jhyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jko) && Intrinsics.f(this.a, ((jko) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Terrain(terrainSheetViewState=" + this.a + ")";
    }
}
