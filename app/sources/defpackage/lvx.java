package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lvx {
    public static final yux Companion = new yux();
    public final kvx a;

    public /* synthetic */ lvx(int i, kvx kvxVar) {
        if (1 == (i & 1)) {
            this.a = kvxVar;
        } else {
            waj.j0(i, 1, xux.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lvx) && Intrinsics.f(this.a, ((lvx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SurfaceTypesApiModel(surfaceTypes=" + this.a + ")";
    }
}
