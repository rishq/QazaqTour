package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ug8 implements vg8 {
    public final rie a;

    public ug8(rie rieVar) {
        this.a = rieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ug8) && Intrinsics.f(this.a, ((ug8) obj).a);
    }

    public final int hashCode() {
        rie rieVar = this.a;
        if (rieVar == null) {
            return 0;
        }
        return rieVar.hashCode();
    }

    public final String toString() {
        return "Enabled(offTrailPoiSearchBounds=" + this.a + ")";
    }
}
