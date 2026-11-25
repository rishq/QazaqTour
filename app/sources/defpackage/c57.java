package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c57 {
    public int a = -1;
    public int b = 0;
    public final ScaleGestureDetector c;
    public VelocityTracker d;
    public boolean e;
    public float f;
    public float g;
    public final float h;
    public final float i;
    public final ykg j;

    public c57(Context context, ykg ykgVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.h = viewConfiguration.getScaledTouchSlop();
        this.j = ykgVar;
        this.c = new ScaleGestureDetector(context, new b57(this, (byte) 0));
    }

    public final void a(MotionEvent motionEvent) {
        float x;
        float y;
        float x2;
        float y2;
        int iRound;
        int i;
        int iRound2;
        int i2;
        float x3;
        float y3;
        int i3;
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            ykg ykgVar = this.j;
            if (action == 1) {
                this.a = -1;
                if (this.e && this.d != null) {
                    try {
                        x2 = motionEvent.getX(this.b);
                    } catch (Exception unused) {
                        x2 = motionEvent.getX();
                    }
                    this.f = x2;
                    try {
                        y2 = motionEvent.getY(this.b);
                    } catch (Exception unused2) {
                        y2 = motionEvent.getY();
                    }
                    this.g = y2;
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000);
                    float xVelocity = this.d.getXVelocity();
                    float yVelocity = this.d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                        vbq vbqVar = (vbq) ykgVar.c;
                        PhotoView photoView = vbqVar.i;
                        cw7 cw7Var = new cw7(vbqVar, photoView.getContext());
                        vbqVar.t = cw7Var;
                        int width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
                        int height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
                        int i4 = (int) (-xVelocity);
                        int i5 = (int) (-yVelocity);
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
                        if (rectF != null) {
                            int iRound3 = Math.round(-rectF.left);
                            float f = width;
                            if (f < rectF.width()) {
                                iRound = Math.round(rectF.width() - f);
                                i = 0;
                            } else {
                                iRound = iRound3;
                                i = iRound;
                            }
                            int iRound4 = Math.round(-rectF.top);
                            float f2 = height;
                            if (f2 < rectF.height()) {
                                iRound2 = Math.round(rectF.height() - f2);
                                i2 = 0;
                            } else {
                                iRound2 = iRound4;
                                i2 = iRound2;
                            }
                            cw7Var.c = iRound3;
                            cw7Var.d = iRound4;
                            if (iRound3 != iRound || iRound4 != iRound2) {
                                ((OverScroller) cw7Var.e).fling(iRound3, iRound4, i4, i5, i, iRound, i2, iRound2, 0, 0);
                            }
                        }
                        photoView.post(vbqVar.t);
                    }
                }
                VelocityTracker velocityTracker = this.d;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.d = null;
                }
            } else if (action == 2) {
                try {
                    x3 = motionEvent.getX(this.b);
                } catch (Exception unused3) {
                    x3 = motionEvent.getX();
                }
                try {
                    y3 = motionEvent.getY(this.b);
                } catch (Exception unused4) {
                    y3 = motionEvent.getY();
                }
                float f3 = x3 - this.f;
                float f4 = y3 - this.g;
                boolean z = this.e;
                if (!z) {
                    z = Math.sqrt((double) ((f4 * f4) + (f3 * f3))) >= ((double) this.h);
                    this.e = z;
                }
                if (z) {
                    vbq vbqVar2 = (vbq) ykgVar.c;
                    c57 c57Var = vbqVar2.k;
                    if (!c57Var.c.isInProgress()) {
                        vbqVar2.n.postTranslate(f3, f4);
                        vbqVar2.b();
                        ViewParent parent = vbqVar2.i.getParent();
                        if (vbqVar2.g && !c57Var.c.isInProgress() && !vbqVar2.h) {
                            int i6 = vbqVar2.u;
                            if ((i6 == 2 || ((i6 == 0 && f3 >= 1.0f) || ((i6 == 1 && f3 <= -1.0f) || (((i3 = vbqVar2.v) == 0 && f4 >= 1.0f) || (i3 == 1 && f4 <= -1.0f))))) && parent != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                        } else if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f = x3;
                    this.g = y3;
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                }
            } else if (action == 3) {
                this.a = -1;
                VelocityTracker velocityTracker3 = this.d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.d = null;
                }
            } else if (action == 6) {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.a) {
                    int i7 = action2 != 0 ? 0 : 1;
                    this.a = motionEvent.getPointerId(i7);
                    this.f = motionEvent.getX(i7);
                    this.g = motionEvent.getY(i7);
                }
            }
        } else {
            this.a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            try {
                x = motionEvent.getX(this.b);
            } catch (Exception unused5) {
                x = motionEvent.getX();
            }
            this.f = x;
            try {
                y = motionEvent.getY(this.b);
            } catch (Exception unused6) {
                y = motionEvent.getY();
            }
            this.g = y;
            this.e = false;
        }
        int i8 = this.a;
        this.b = motionEvent.findPointerIndex(i8 != -1 ? i8 : 0);
    }
}
