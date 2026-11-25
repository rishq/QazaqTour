package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s3q implements u3q {
    public final Uri a;

    public final boolean equals(Object obj) {
        if (obj instanceof s3q) {
            return Intrinsics.f(this.a, ((s3q) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Local(uri=" + this.a + ")";
    }
}
