package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q3u implements fhm {
    public final quq b;

    public q3u(quq quqVar) {
        this.b = quqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q3u) && Intrinsics.f(this.b, ((q3u) obj).b);
    }

    public final int hashCode() {
        quq quqVar = this.b;
        if (quqVar == null) {
            return 0;
        }
        return quqVar.hashCode();
    }

    public final String toString() {
        return "PreviewPolyline(data=" + this.b + ")";
    }
}
