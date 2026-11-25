package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f05 {
    public final byte a;
    public final tkr b;
    public zng c;
    public zng d;
    public ukr e;
    public final ColorDrawable f;
    public boolean g;
    public int h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f05(int i, int i2) {
        tkr tkrVar = new tkr();
        tkrVar.a = -1;
        tkrVar.b = -1;
        zng zngVar = zng.e;
        tkrVar.c = zngVar;
        tkrVar.d = false;
        tkrVar.e = null;
        tkrVar.f = 0.0f;
        tkrVar.g = 0.0f;
        tkrVar.h = 1.0f;
        this.b = tkrVar;
        this.c = zngVar;
        this.d = zngVar;
        this.e = null;
        if (i != 1 && i != 2 && i != 4 && i != 8) {
            k530.l(fbu.f(i, "Unexpected side: "));
            throw null;
        }
        this.a = i;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f = colorDrawable;
        this.h = 0;
        this.g = true;
        if (i2 != 0) {
            this.h = i2;
            colorDrawable.setColor(i2);
            tkrVar.e = colorDrawable;
            zxm zxmVar = tkrVar.i;
            if (zxmVar != null) {
                ((View) zxmVar.d).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f) {
        float f2 = f * 1.0f;
        tkr tkrVar = this.b;
        if (tkrVar.h != f2) {
            tkrVar.h = f2;
            zxm zxmVar = tkrVar.i;
            if (zxmVar != null) {
                ((View) zxmVar.d).setAlpha(f2);
            }
        }
    }

    public final void b(float f) {
        float f2 = f * 1.0f;
        tkr tkrVar = this.b;
        byte b = this.a;
        if (b == 1) {
            float f3 = (-(1.0f - f2)) * tkrVar.a;
            if (tkrVar.f != f3) {
                tkrVar.f = f3;
                zxm zxmVar = tkrVar.i;
                if (zxmVar != null) {
                    ((View) zxmVar.d).setTranslationX(f3);
                    return;
                }
                return;
            }
            return;
        }
        if (b == 2) {
            float f4 = (-(1.0f - f2)) * tkrVar.b;
            if (tkrVar.g != f4) {
                tkrVar.g = f4;
                zxm zxmVar2 = tkrVar.i;
                if (zxmVar2 != null) {
                    ((View) zxmVar2.d).setTranslationY(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (b == 4) {
            float f5 = (1.0f - f2) * tkrVar.a;
            if (tkrVar.f != f5) {
                tkrVar.f = f5;
                zxm zxmVar3 = tkrVar.i;
                if (zxmVar3 != null) {
                    ((View) zxmVar3.d).setTranslationX(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (b != 8) {
            return;
        }
        float f6 = (1.0f - f2) * tkrVar.b;
        if (tkrVar.g != f6) {
            tkrVar.g = f6;
            zxm zxmVar4 = tkrVar.i;
            if (zxmVar4 != null) {
                ((View) zxmVar4.d).setTranslationY(f6);
            }
        }
    }
}
