package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uc3 {
    public final Uri a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final Exception g;

    public uc3(Uri uri, Bitmap bitmap, int i, int i2, boolean z, boolean z2, Exception exc) {
        this.a = uri;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        this.g = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc3)) {
            return false;
        }
        uc3 uc3Var = (uc3) obj;
        return this.a.equals(uc3Var.a) && Intrinsics.f(this.b, uc3Var.b) && this.c == uc3Var.c && this.d == uc3Var.d && this.e == uc3Var.e && this.f == uc3Var.f && Intrinsics.f(this.g, uc3Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Bitmap bitmap = this.b;
        int iA = d6e.a(this.d, d6e.a(this.c, (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31), 31);
        boolean z = this.e;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iA + r4) * 31;
        boolean z2 = this.f;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        Exception exc = this.g;
        return i2 + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        return "Result(uri=" + this.a + ", bitmap=" + this.b + ", loadSampleSize=" + this.c + ", degreesRotated=" + this.d + ", flipHorizontally=" + this.e + ", flipVertically=" + this.f + ", error=" + this.g + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
