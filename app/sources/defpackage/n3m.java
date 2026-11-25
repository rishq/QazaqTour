package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n3m implements h4m {
    public final f5m b;

    public n3m(f5m f5mVar) {
        f5mVar.getClass();
        this.b = f5mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n3m) && Intrinsics.f(this.b, ((n3m) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "BannerViewedEvent(banner=" + this.b + ")";
    }
}
