package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0w extends k0w {
    public final vyv a;
    public final Bitmap b;
    public final Bitmap c;

    public h0w(vyv vyvVar, Bitmap bitmap, Bitmap bitmap2) {
        this.a = vyvVar;
        this.b = bitmap;
        this.c = bitmap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0w)) {
            return false;
        }
        h0w h0wVar = (h0w) obj;
        return this.a.equals(h0wVar.a) && Intrinsics.f(this.b, h0wVar.b) && Intrinsics.f(this.c, h0wVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Bitmap bitmap = this.b;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.c;
        return iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0);
    }

    public final String toString() {
        return "ShareMemoryImage(destination=" + this.a + ", picture=" + this.b + ", overlay=" + this.c + ")";
    }
}
