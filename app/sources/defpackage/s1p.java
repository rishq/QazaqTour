package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s1p extends v1p {
    public final Throwable b;

    public s1p(Throwable th) {
        th.getClass();
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1p) && Intrinsics.f(this.b, ((s1p) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return ndx.d("LoadResult.Error(\n                    |   throwable: " + this.b + "\n                    |) ");
    }
}
