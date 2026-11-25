package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f8d implements l7d, s9d {
    public final e9d a;

    public f8d(e9d e9dVar) {
        e9dVar.getClass();
        this.a = e9dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f8d) && Intrinsics.f(this.a, ((f8d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UpdateMapPadding(state=" + this.a + ")";
    }
}
