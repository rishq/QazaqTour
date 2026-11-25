package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g0w extends k0w {
    public final Bitmap a;
    public final Bitmap b;
    public final int c;

    public g0w(Bitmap bitmap, Bitmap bitmap2, int i) {
        this.a = bitmap;
        this.b = bitmap2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0w)) {
            return false;
        }
        g0w g0wVar = (g0w) obj;
        return Intrinsics.f(this.a, g0wVar.a) && Intrinsics.f(this.b, g0wVar.b) && this.c == g0wVar.c;
    }

    public final int hashCode() {
        Bitmap bitmap = this.a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveToFileSystem(picture=");
        sb.append(this.a);
        sb.append(", overlay=");
        sb.append(this.b);
        sb.append(", fileIndex=");
        return d6e.q(sb, ")", this.c);
    }
}
