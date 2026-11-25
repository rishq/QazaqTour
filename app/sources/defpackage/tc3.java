package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.alltrails.alltrails.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class tc3 implements ydy {
    public final View b;
    public final dn20 c;
    public Animatable d;
    public final /* synthetic */ byte e;

    public tc3(ImageView imageView, byte b) {
        this.e = b;
        mcj.I(imageView, "Argument must not be null");
        this.b = imageView;
        this.c = new dn20(imageView);
    }

    @Override // defpackage.ydy
    public final void a(tfw tfwVar) {
        this.c.b.remove(tfwVar);
    }

    public void b(Bitmap bitmap) {
        ((ImageView) this.b).setImageBitmap(bitmap);
    }

    @Override // defpackage.ydy
    public final void c(Drawable drawable) {
        f(null);
        this.d = null;
        ((ImageView) this.b).setImageDrawable(drawable);
    }

    @Override // defpackage.ydy
    public final void d(Object obj, np00 np00Var) {
        if (np00Var != null && np00Var.a(obj, this)) {
            if (!(obj instanceof Animatable)) {
                this.d = null;
                return;
            }
            Animatable animatable = (Animatable) obj;
            this.d = animatable;
            animatable.start();
            return;
        }
        f(obj);
        if (!(obj instanceof Animatable)) {
            this.d = null;
            return;
        }
        Animatable animatable2 = (Animatable) obj;
        this.d = animatable2;
        animatable2.start();
    }

    @Override // defpackage.ydy
    public final void e(Drawable drawable) {
        dn20 dn20Var = this.c;
        ViewTreeObserver viewTreeObserver = dn20Var.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(dn20Var.c);
        }
        dn20Var.c = null;
        dn20Var.b.clear();
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
        f(null);
        this.d = null;
        ((ImageView) this.b).setImageDrawable(drawable);
    }

    public void f(Object obj) {
        switch (this.e) {
            case 0:
                b((Bitmap) obj);
                break;
            default:
                ((ImageView) this.b).setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // defpackage.ydy
    public final void g(tfw tfwVar) {
        dn20 dn20Var = this.c;
        ArrayList arrayList = dn20Var.b;
        View view = dn20Var.a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = dn20Var.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = dn20Var.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            tfwVar.l(iA, iA2);
            return;
        }
        if (!arrayList.contains(tfwVar)) {
            arrayList.add(tfwVar);
        }
        if (dn20Var.c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            gr4 gr4Var = new gr4(dn20Var);
            dn20Var.c = gr4Var;
            viewTreeObserver.addOnPreDrawListener(gr4Var);
        }
    }

    @Override // defpackage.ydy
    public final o6t getRequest() {
        Object tag = this.b.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof o6t) {
                return (o6t) tag;
            }
            k530.l("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // defpackage.ydy
    public final void h(o6t o6tVar) {
        this.b.setTag(R.id.glide_custom_view_target_tag, o6tVar);
    }

    @Override // defpackage.ydy
    public final void i(Drawable drawable) {
        f(null);
        this.d = null;
        ((ImageView) this.b).setImageDrawable(drawable);
    }

    @Override // defpackage.i8i
    public final void onStart() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // defpackage.i8i
    public final void onStop() {
        Animatable animatable = this.d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.b;
    }

    @Override // defpackage.i8i
    public final void onDestroy() {
    }
}
