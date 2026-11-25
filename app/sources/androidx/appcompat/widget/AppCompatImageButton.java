package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.qazaqtour.qazaqtour.R;
import defpackage.b51;
import defpackage.ok1;
import defpackage.pl1;
import defpackage.rvy;
import defpackage.wpy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {
    public final ok1 b;
    public final pl1 c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rvy.a(context);
        this.d = false;
        wpy.a(getContext(), this);
        ok1 ok1Var = new ok1(this);
        this.b = ok1Var;
        ok1Var.d(attributeSet, i);
        pl1 pl1Var = new pl1(this);
        this.c = pl1Var;
        pl1Var.f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.a();
        }
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            pl1Var.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            return ok1Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            return ok1Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        b51 b51Var;
        pl1 pl1Var = this.c;
        if (pl1Var == null || (b51Var = (b51) pl1Var.d) == null) {
            return null;
        }
        return (ColorStateList) b51Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        b51 b51Var;
        pl1 pl1Var = this.c;
        if (pl1Var == null || (b51Var = (b51) pl1Var.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) b51Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.c.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            pl1Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        pl1 pl1Var = this.c;
        if (pl1Var != null && drawable != null && !this.d) {
            pl1Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (pl1Var != null) {
            pl1Var.c();
            if (this.d) {
                return;
            }
            ImageView imageView = (ImageView) pl1Var.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(pl1Var.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.d = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.c.i(i);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            pl1Var.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            b51 b51Var = (b51) pl1Var.d;
            if (b51Var == null) {
                b51Var = new b51();
                pl1Var.d = b51Var;
            }
            b51Var.c = colorStateList;
            b51Var.b = true;
            pl1Var.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        pl1 pl1Var = this.c;
        if (pl1Var != null) {
            b51 b51Var = (b51) pl1Var.d;
            if (b51Var == null) {
                b51Var = new b51();
                pl1Var.d = b51Var;
            }
            b51Var.d = mode;
            b51Var.a = true;
            pl1Var.c();
        }
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    public AppCompatImageButton(Context context) {
        this(context, null);
    }
}
