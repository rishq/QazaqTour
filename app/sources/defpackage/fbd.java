package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fbd extends hbd {
    public final String a;

    public fbd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fbd) && Intrinsics.f(this.a, ((fbd) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(false) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return d6e.B("OnShowMapOptionsEvent(currentLayer=", this.a, ", is3dTerrainAvailableOnAnyMapLayer=false)");
    }
}
