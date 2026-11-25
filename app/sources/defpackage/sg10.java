package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class sg10 {
    public static final rg10 Companion = new rg10();
    public final String a;

    public /* synthetic */ sg10(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            waj.j0(i, 1, qg10.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sg10) && Intrinsics.f(this.a, ((sg10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("UploadCourseResponse(routeId=", this.a, ")");
    }
}
