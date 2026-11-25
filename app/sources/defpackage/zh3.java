package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zh3 extends jh3 {
    public final boolean a;
    public final boolean b;
    public final i530 c;

    public zh3(i530 i530Var, View view) {
        ColorStateList backgroundTintList;
        this.c = i530Var;
        boolean z = (view.getSystemUiVisibility() & 8192) != 0;
        this.b = z;
        bmk bmkVar = BottomSheetBehavior.z(view).h;
        if (bmkVar != null) {
            backgroundTintList = bmkVar.b.c;
        } else {
            WeakHashMap weakHashMap = tj20.a;
            backgroundTintList = view.getBackgroundTintList();
        }
        if (backgroundTintList != null) {
            this.a = a930.I(backgroundTintList.getDefaultColor());
        } else if (view.getBackground() instanceof ColorDrawable) {
            this.a = a930.I(((ColorDrawable) view.getBackground()).getColor());
        } else {
            this.a = z;
        }
    }

    @Override // defpackage.jh3
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.jh3
    public final void b(View view) {
        d(view);
    }

    @Override // defpackage.jh3
    public final void c(View view, int i) {
        d(view);
    }

    public final void d(View view) {
        int top = view.getTop();
        i530 i530Var = this.c;
        if (top < i530Var.d()) {
            int i = ai3.r;
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(this.a ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            view.setPadding(view.getPaddingLeft(), i530Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            int i2 = ai3.r;
            int systemUiVisibility2 = view.getSystemUiVisibility();
            view.setSystemUiVisibility(this.b ? systemUiVisibility2 | 8192 : systemUiVisibility2 & (-8193));
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
