package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a3w implements g3w {
    public final Bitmap a;
    public final gyv b;

    public a3w(Bitmap bitmap, gyv gyvVar) {
        gyvVar.getClass();
        this.a = bitmap;
        this.b = gyvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3w)) {
            return false;
        }
        a3w a3wVar = (a3w) obj;
        return this.a.equals(a3wVar.a) && this.b == a3wVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CopyAsset(bitmap=" + this.a + ", assetType=" + this.b + ")";
    }
}
