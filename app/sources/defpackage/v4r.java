package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v4r {
    public Size a;
    public final FrameLayout b;
    public final p4r c;
    public boolean d = false;

    public v4r(FrameLayout frameLayout, p4r p4rVar) {
        this.b = frameLayout;
        this.c = p4rVar;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void e(cux cuxVar, v90 v90Var);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        p4r p4rVar = this.c;
        p4rVar.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            chj.c0("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (p4rVar.f()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(p4rVar.d());
            } else {
                Display display = viewA.getDisplay();
                boolean z = false;
                boolean z2 = (!p4rVar.g || display == null || display.getRotation() == p4rVar.e) ? false : true;
                boolean z3 = p4rVar.g;
                if (!z3) {
                    if ((!z3 ? p4rVar.c : -doj.P(p4rVar.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    chj.F("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = p4rVar.e(size, layoutDirection);
            viewA.setPivotX(0.0f);
            viewA.setPivotY(0.0f);
            viewA.setScaleX(rectFE.width() / p4rVar.a.getWidth());
            viewA.setScaleY(rectFE.height() / p4rVar.a.getHeight());
            viewA.setTranslationX(rectFE.left - viewA.getLeft());
            viewA.setTranslationY(rectFE.top - viewA.getTop());
        }
    }

    public lpi g() {
        return dfg.d;
    }

    public void c() {
    }

    public void d() {
    }
}
