package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e3w implements g3w {
    public final vyv a;
    public final Bitmap b;
    public final gyv c;
    public final String d;

    public e3w(vyv vyvVar, Bitmap bitmap, gyv gyvVar, String str) {
        vyvVar.getClass();
        gyvVar.getClass();
        this.a = vyvVar;
        this.b = bitmap;
        this.c = gyvVar;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3w)) {
            return false;
        }
        e3w e3wVar = (e3w) obj;
        return Intrinsics.f(this.a, e3wVar.a) && this.b.equals(e3wVar.b) && this.c == e3wVar.c && this.d.equals(e3wVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ShareAsset(destination=" + this.a + ", bitmap=" + this.b + ", assetType=" + this.c + ", body=" + this.d + ")";
    }
}
