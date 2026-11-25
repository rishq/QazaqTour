package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class od3 {
    public final Bitmap a;
    public final md3 b;
    public final nd3 c;

    public od3(Bitmap bitmap, md3 md3Var, nd3 nd3Var) {
        md3Var.getClass();
        nd3Var.getClass();
        this.a = bitmap;
        this.b = md3Var;
        this.c = nd3Var;
        bitmap.getWidth();
        bitmap.getHeight();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od3)) {
            return false;
        }
        od3 od3Var = (od3) obj;
        return this.a.equals(od3Var.a) && this.b == od3Var.b && this.c == od3Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BitmapVideoOverlay(bitmap=" + this.a + ", horizontalAlignment=" + this.b + ", verticalAlignment=" + this.c + ")";
    }
}
