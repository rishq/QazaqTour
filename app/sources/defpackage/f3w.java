package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f3w implements g3w {
    public final Bitmap a;
    public final String b;
    public final gyv c;

    public f3w(Bitmap bitmap, String str, gyv gyvVar) {
        gyvVar.getClass();
        this.a = bitmap;
        this.b = str;
        this.c = gyvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3w)) {
            return false;
        }
        f3w f3wVar = (f3w) obj;
        return this.a.equals(f3wVar.a) && this.b.equals(f3wVar.b) && this.c == f3wVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ShareInstagramStoryAsset(bitmap=" + this.a + ", link=" + this.b + ", assetType=" + this.c + ")";
    }
}
