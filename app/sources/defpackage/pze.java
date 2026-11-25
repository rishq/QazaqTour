package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pze implements iat, flg {
    public final Drawable b;
    public final /* synthetic */ byte c;

    public pze(Drawable drawable, byte b) {
        this.c = b;
        mcj.I(drawable, "Argument must not be null");
        this.b = drawable;
    }

    @Override // defpackage.flg
    public void a() {
        byte b = this.c;
        Drawable drawable = this.b;
        switch (b) {
            case 0:
                ((uze) ((oze) drawable).b.b).l.prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof oze) {
                    ((uze) ((oze) drawable).b.b).l.prepareToDraw();
                }
                break;
        }
    }

    @Override // defpackage.iat
    public final void c() {
        lwh lwhVar;
        lwh lwhVar2;
        lwh lwhVar3;
        switch (this.c) {
            case 0:
                oze ozeVar = (oze) this.b;
                ozeVar.stop();
                ozeVar.e = true;
                uze uzeVar = (uze) ozeVar.b.b;
                m7t m7tVar = uzeVar.d;
                uzeVar.c.clear();
                Bitmap bitmap = uzeVar.l;
                if (bitmap != null) {
                    uzeVar.e.g(bitmap);
                    uzeVar.l = null;
                }
                uzeVar.f = false;
                sze szeVar = uzeVar.i;
                if (szeVar != null) {
                    m7tVar.j(szeVar);
                    uzeVar.i = null;
                }
                sze szeVar2 = uzeVar.k;
                if (szeVar2 != null) {
                    m7tVar.j(szeVar2);
                    uzeVar.k = null;
                }
                sze szeVar3 = uzeVar.m;
                if (szeVar3 != null) {
                    m7tVar.j(szeVar3);
                    uzeVar.m = null;
                }
                g2x g2xVar = uzeVar.a;
                ijc ijcVar = g2xVar.c;
                g2xVar.l = null;
                byte[] bArr = g2xVar.i;
                if (bArr != null && (lwhVar3 = (lwh) ijcVar.c) != null) {
                    lwhVar3.i(bArr);
                }
                int[] iArr = g2xVar.j;
                if (iArr != null && (lwhVar2 = (lwh) ijcVar.c) != null) {
                    lwhVar2.i(iArr);
                }
                Bitmap bitmap2 = g2xVar.m;
                if (bitmap2 != null) {
                    ((xc3) ijcVar.b).g(bitmap2);
                }
                g2xVar.m = null;
                g2xVar.d = null;
                g2xVar.s = null;
                byte[] bArr2 = g2xVar.e;
                if (bArr2 != null && (lwhVar = (lwh) ijcVar.c) != null) {
                    lwhVar.i(bArr2);
                }
                uzeVar.j = true;
                break;
        }
    }

    @Override // defpackage.iat
    public final Class d() {
        switch (this.c) {
            case 0:
                return oze.class;
            default:
                return this.b.getClass();
        }
    }

    @Override // defpackage.iat
    public final Object get() {
        Drawable drawable = this.b;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // defpackage.iat
    public final int getSize() {
        byte b = this.c;
        Drawable drawable = this.b;
        switch (b) {
            case 0:
                uze uzeVar = (uze) ((oze) drawable).b.b;
                g2x g2xVar = uzeVar.a;
                return (g2xVar.j.length * 4) + g2xVar.d.limit() + g2xVar.i.length + uzeVar.n;
            default:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    private final void b() {
    }
}
