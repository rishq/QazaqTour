package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gdg extends hdg {
    public final kdg a;

    public gdg(kdg kdgVar) {
        kdgVar.getClass();
        this.a = kdgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gdg) && Intrinsics.f(this.a, ((gdg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Submodel(imageSliderSubmodel=" + this.a + ")";
    }
}
