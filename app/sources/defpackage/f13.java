package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f13 {
    public final zyu a;

    public f13(zyu zyuVar) {
        zyuVar.getClass();
        this.a = zyuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f13) && Intrinsics.f(this.a, ((f13) obj).a) && fp9.b(8.0f, 8.0f);
    }

    public final int hashCode() {
        return Float.hashCode(8.0f) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BarGraphScrollable(scrollState=" + this.a + ", minBarSize=" + fp9.c(8.0f) + ")";
    }
}
