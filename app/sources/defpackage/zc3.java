package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zc3 implements po00 {
    @Override // defpackage.po00
    public final iat a(Context context, iat iatVar, int i, int i2) {
        if (!ta20.T(i, i2)) {
            k530.l(fbu.e(i, i2, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        xc3 xc3Var = a.a(context).c;
        Bitmap bitmap = (Bitmap) iatVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(xc3Var, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? iatVar : yc3.b(xc3Var, bitmapC);
    }

    public Bitmap c(xc3 xc3Var, Bitmap bitmap, int i, int i2) {
        Paint paint = so00.a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return so00.b(xc3Var, bitmap, i, i2);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }
}
