package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yc3 implements iat, flg {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;

    public yc3(xc3 xc3Var, Bitmap bitmap) {
        mcj.I(bitmap, "Bitmap must not be null");
        this.c = bitmap;
        mcj.I(xc3Var, "BitmapPool must not be null");
        this.d = xc3Var;
    }

    public static yc3 b(xc3 xc3Var, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new yc3(xc3Var, bitmap);
    }

    @Override // defpackage.flg
    public final void a() {
        switch (this.b) {
            case 0:
                ((Bitmap) this.c).prepareToDraw();
                break;
            default:
                iat iatVar = (iat) this.d;
                if (iatVar instanceof flg) {
                    ((flg) iatVar).a();
                }
                break;
        }
    }

    @Override // defpackage.iat
    public final void c() {
        switch (this.b) {
            case 0:
                ((xc3) this.d).g((Bitmap) this.c);
                break;
            default:
                ((iat) this.d).c();
                break;
        }
    }

    @Override // defpackage.iat
    public final Class d() {
        switch (this.b) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // defpackage.iat
    public final Object get() {
        switch (this.b) {
            case 0:
                return (Bitmap) this.c;
            default:
                return new BitmapDrawable((Resources) this.c, (Bitmap) ((iat) this.d).get());
        }
    }

    @Override // defpackage.iat
    public final int getSize() {
        switch (this.b) {
            case 0:
                return ta20.E((Bitmap) this.c);
            default:
                return ((iat) this.d).getSize();
        }
    }

    public yc3(Resources resources, iat iatVar) {
        mcj.I(resources, "Argument must not be null");
        this.c = resources;
        mcj.I(iatVar, "Argument must not be null");
        this.d = iatVar;
    }
}
