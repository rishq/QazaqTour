package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yxu extends FrameLayout {
    public Drawable b;
    public Rect c;
    public Rect d;
    public boolean e;
    public boolean f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect = this.d;
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.c == null || this.b == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.e) {
            rect.set(0, 0, width, this.c.top);
            this.b.setBounds(rect);
            this.b.draw(canvas);
        }
        if (this.f) {
            rect.set(0, height - this.c.bottom, width, height);
            this.b.setBounds(rect);
            this.b.draw(canvas);
        }
        Rect rect2 = this.c;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.b.setBounds(rect);
        this.b.draw(canvas);
        Rect rect3 = this.c;
        rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
        this.b.setBounds(rect);
        this.b.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.e = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.b = drawable;
    }
}
