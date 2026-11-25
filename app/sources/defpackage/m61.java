package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m61 implements icg {
    public final Image b;
    public final kx50[] c;
    public final jt2 d;

    public m61(Image image) {
        this.b = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.c = new kx50[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.c[i] = new kx50((Object) planes[i], (byte) 3);
            }
        } else {
            this.c = new kx50[0];
        }
        this.d = new jt2(f6y.b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // defpackage.icg
    public final sbg S0() {
        return this.d;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // defpackage.icg
    public final int d() {
        return this.b.getHeight();
    }

    @Override // defpackage.icg
    public final int getFormat() {
        return this.b.getFormat();
    }

    @Override // defpackage.icg
    public final int getWidth() {
        return this.b.getWidth();
    }

    @Override // defpackage.icg
    public final kx50[] k0() {
        return this.c;
    }

    @Override // defpackage.icg
    public final Image u() {
        return this.b;
    }

    @Override // defpackage.icg
    public final Rect w0() {
        return this.b.getCropRect();
    }
}
