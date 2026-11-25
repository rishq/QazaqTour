package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.qazaqtour.denali.view.DenaliTabLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b0a extends onu {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0a(byte b) {
        super((byte) 4);
        this.c = b;
    }

    @Override // defpackage.onu
    public final void k(DenaliTabLayout denaliTabLayout, View view, View view2, float f, Drawable drawable) {
        float fSin;
        float fCos;
        switch (this.c) {
            case 0:
                RectF rectFI = onu.i(denaliTabLayout, view);
                RectF rectFI2 = onu.i(denaliTabLayout, view2);
                if (rectFI.left < rectFI2.left) {
                    double d = (((double) f) * 3.141592653589793d) / 2.0d;
                    fSin = (float) (1.0d - Math.cos(d));
                    fCos = (float) Math.sin(d);
                } else {
                    double d2 = (((double) f) * 3.141592653589793d) / 2.0d;
                    fSin = (float) Math.sin(d2);
                    fCos = (float) (1.0d - Math.cos(d2));
                }
                drawable.setBounds(ve1.c((int) rectFI.left, fSin, (int) rectFI2.left), drawable.getBounds().top, ve1.c((int) rectFI.right, fCos, (int) rectFI2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f >= 0.5f) {
                    view = view2;
                }
                RectF rectFI3 = onu.i(denaliTabLayout, view);
                float fB = f < 0.5f ? ve1.b(1.0f, 0.0f, 0.0f, 0.5f, f) : ve1.b(0.0f, 1.0f, 0.5f, 1.0f, f);
                drawable.setBounds((int) rectFI3.left, drawable.getBounds().top, (int) rectFI3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fB * 255.0f));
                break;
        }
    }
}
