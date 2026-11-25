package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d63 implements qo00 {
    public static Bitmap c(Bitmap bitmap, dhw dhwVar, Path path, Path path2, float f) {
        bitmap.getClass();
        dhwVar.getClass();
        ut3 ut3Var = dhwVar.a;
        cg9 cg9Var = ut3Var instanceof cg9 ? (cg9) ut3Var : null;
        if (cg9Var == null) {
            k530.f("Width required for poi pin");
            return null;
        }
        int i = cg9Var.c;
        ut3 ut3Var2 = dhwVar.b;
        cg9 cg9Var2 = ut3Var2 instanceof cg9 ? (cg9) ut3Var2 : null;
        if (cg9Var2 == null) {
            k530.f("Height required for poi pin");
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, cg9Var2.c, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        int iArgb = Color.argb(255, 255, 255, 255);
        paint.reset();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(iArgb);
        paint.setStrokeWidth(f);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        canvas.drawPath(path, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iArgb);
        canvas.drawPath(path2, paint);
        return bitmapCreateBitmap;
    }
}
