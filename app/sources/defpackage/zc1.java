package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zc1 implements iat {
    public final /* synthetic */ byte b;
    public final Object c;

    public zc1(byte[] bArr) {
        this.b = (byte) 1;
        mcj.I(bArr, "Argument must not be null");
        this.c = bArr;
    }

    @Override // defpackage.iat
    public final void c() {
        switch (this.b) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.c;
                animatedImageDrawable.stop();
                animatedImageDrawable.clearAnimationCallbacks();
                break;
        }
    }

    @Override // defpackage.iat
    public final Class d() {
        switch (this.b) {
            case 0:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return this.c.getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // defpackage.iat
    public final Object get() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (AnimatedImageDrawable) obj;
            case 1:
                return (byte[]) obj;
            case 2:
                return obj;
            default:
                return (Bitmap) obj;
        }
    }

    @Override // defpackage.iat
    public final int getSize() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj;
                return ta20.F(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
            case 1:
                return ((byte[]) obj).length;
            case 2:
                return 1;
            default:
                return ta20.E((Bitmap) obj);
        }
    }

    public /* synthetic */ zc1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public zc1(Object obj) {
        this.b = (byte) 2;
        mcj.I(obj, "Argument must not be null");
        this.c = obj;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void e() {
    }
}
