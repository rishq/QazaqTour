package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbu {
    public final rau a;
    public final boolean b;

    public bbu(rau rauVar, boolean z) {
        rauVar.getClass();
        this.a = rauVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bbu)) {
            return false;
        }
        bbu bbuVar = (bbu) obj;
        return Intrinsics.f(this.a, bbuVar.a) && this.b == bbuVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RoutingOptionRowViewState(option=" + this.a + ", isSelected=" + this.b + ")";
    }
}
