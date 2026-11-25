package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w5p implements d6p {
    public final Context a;

    public w5p(Context context) {
        context.getClass();
        this.a = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w5p) {
            return r30.b(22317497L, 22317497L) && Intrinsics.f(this.a, ((w5p) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (Long.hashCode(22317497L) * 31);
    }

    public final String toString() {
        return "ExportMapAsGpx(mapId=" + r30.c(22317497L) + ", context=" + this.a + ")";
    }
}
