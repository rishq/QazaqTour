package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oze extends Drawable implements Animatable {
    public final ng3 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int g;
    public boolean i;
    public Paint j;
    public Rect k;
    public boolean f = true;
    public final int h = -1;

    public oze(ng3 ng3Var) {
        this.b = ng3Var;
    }

    public final void a() {
        mcj.G("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.e);
        uze uzeVar = (uze) this.b.b;
        if (uzeVar.a.l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.c) {
            return;
        }
        this.c = true;
        ArrayList arrayList = uzeVar.c;
        if (uzeVar.j) {
            k530.f("Cannot subscribe to a cleared frame loader");
            return;
        }
        if (arrayList.contains(this)) {
            k530.f("Cannot subscribe twice in a row");
            return;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !uzeVar.f) {
            uzeVar.f = true;
            uzeVar.j = false;
            uzeVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.e) {
            return;
        }
        if (this.i) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            Rect rect = this.k;
            if (rect == null) {
                rect = new Rect();
                this.k = rect;
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, rect);
            this.i = false;
        }
        uze uzeVar = (uze) this.b.b;
        sze szeVar = uzeVar.i;
        Bitmap bitmap = szeVar != null ? szeVar.f : uzeVar.l;
        Rect rect2 = this.k;
        if (rect2 == null) {
            rect2 = new Rect();
            this.k = rect2;
        }
        Paint paint = this.j;
        if (paint == null) {
            paint = new Paint(2);
            this.j = paint;
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect2, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((uze) this.b.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((uze) this.b.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.j;
        if (paint == null) {
            paint = new Paint(2);
            this.j = paint;
        }
        paint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.j;
        if (paint == null) {
            paint = new Paint(2);
            this.j = paint;
        }
        paint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        mcj.G("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.e);
        this.f = z;
        if (!z) {
            this.c = false;
            uze uzeVar = (uze) this.b.b;
            ArrayList arrayList = uzeVar.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                uzeVar.f = false;
            }
        } else if (this.d) {
            a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.d = true;
        this.g = 0;
        if (this.f) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d = false;
        this.c = false;
        uze uzeVar = (uze) this.b.b;
        ArrayList arrayList = uzeVar.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            uzeVar.f = false;
        }
    }
}
