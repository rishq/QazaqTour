package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mqk implements oqk {
    public final String a;

    public mqk(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mqk) && Intrinsics.f(this.a, ((mqk) obj).a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) - 930897029;
    }

    public final String toString() {
        return d6e.B("Skipped(uri=", this.a, ", reason=unsupported mime type)");
    }
}
