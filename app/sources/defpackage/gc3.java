package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gc3 {
    public final Bitmap a;
    public final Uri b;
    public final Exception c;
    public final int d;

    public gc3(Bitmap bitmap, Uri uri, Exception exc, int i) {
        this.a = bitmap;
        this.b = uri;
        this.c = exc;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc3)) {
            return false;
        }
        gc3 gc3Var = (gc3) obj;
        return Intrinsics.f(this.a, gc3Var.a) && Intrinsics.f(this.b, gc3Var.b) && Intrinsics.f(this.c, gc3Var.c) && this.d == gc3Var.d;
    }

    public final int hashCode() {
        Bitmap bitmap = this.a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Uri uri = this.b;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        Exception exc = this.c;
        return Integer.hashCode(this.d) + ((iHashCode2 + (exc != null ? exc.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(bitmap=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", error=");
        sb.append(this.c);
        sb.append(", sampleSize=");
        return rr4.p(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
