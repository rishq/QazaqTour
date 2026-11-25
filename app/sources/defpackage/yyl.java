package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yyl extends f0m {
    public final ifv b;

    public yyl(ifv ifvVar) {
        ifvVar.getClass();
        this.b = ifvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yyl) && Intrinsics.f(this.b, ((yyl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "OnTrailDetailClicked(selectedRoute=" + this.b + ")";
    }
}
