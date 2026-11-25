package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h2w implements q2w {
    public final fyv a;
    public final Bitmap b;

    public h2w(fyv fyvVar, Bitmap bitmap) {
        fyvVar.getClass();
        this.a = fyvVar;
        this.b = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2w)) {
            return false;
        }
        h2w h2wVar = (h2w) obj;
        return Intrinsics.f(this.a, h2wVar.a) && this.b.equals(h2wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnAssetBitmapReady(request=" + this.a + ", bitmap=" + this.b + ")";
    }
}
