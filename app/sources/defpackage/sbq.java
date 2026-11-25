package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sbq implements GestureDetector.OnDoubleTapListener {
    public final /* synthetic */ vbq b;

    public sbq(vbq vbqVar) {
        this.b = vbqVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        vbq vbqVar = this.b;
        try {
            float fG = vbqVar.g();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = vbqVar.e;
            if (fG < f) {
                vbqVar.i(f, x, y, true);
                return true;
            }
            if (fG >= f) {
                float f2 = vbqVar.f;
                if (fG < f2) {
                    vbqVar.i(f2, x, y, true);
                    return true;
                }
            }
            vbqVar.i(vbqVar.d, x, y, true);
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        vbq vbqVar = this.b;
        PhotoView photoView = vbqVar.i;
        View.OnClickListener onClickListener = vbqVar.r;
        if (onClickListener != null) {
            onClickListener.onClick(photoView);
        }
        vbqVar.c();
        Matrix matrixF = vbqVar.f();
        RectF rectF = vbqVar.o;
        Drawable drawable = photoView.getDrawable();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrixF.mapRect(rectF);
        } else {
            rectF = null;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (rectF == null || !rectF.contains(x, y)) {
            return false;
        }
        rectF.width();
        rectF.height();
        b6o b6oVar = vbqVar.q;
        if (b6oVar == null) {
            return true;
        }
        b6oVar.b();
        return true;
    }
}
