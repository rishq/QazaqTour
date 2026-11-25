package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gqh {
    public final Bitmap a;
    public final Bitmap b;
    public final Bitmap c;
    public final Bitmap d;
    public final oph e;
    public final int f;

    public gqh(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, oph ophVar, int i) {
        bitmap.getClass();
        bitmap2.getClass();
        bitmap3.getClass();
        bitmap4.getClass();
        ophVar.getClass();
        this.a = bitmap;
        this.b = bitmap2;
        this.c = bitmap3;
        this.d = bitmap4;
        this.e = ophVar;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gqh)) {
            return false;
        }
        gqh gqhVar = (gqh) obj;
        return Intrinsics.f(this.a, gqhVar.a) && Intrinsics.f(this.b, gqhVar.b) && Intrinsics.f(this.c, gqhVar.c) && Intrinsics.f(this.d, gqhVar.d) && this.e == gqhVar.e && this.f == gqhVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LandmarkShareableImageAttr(dem=" + this.a + ", camera=" + this.b + ", flags=" + this.c + ", overlay=" + this.d + ", overlayOrientation=" + this.e + ", rotationDegrees=" + this.f + ")";
    }
}
