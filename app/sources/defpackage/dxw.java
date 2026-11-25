package defpackage;

import android.R;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.qazaqtour.qazaqtour.StartActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dxw extends z930 {
    public bxw e;
    public final cxw f;

    public dxw(StartActivity startActivity) {
        super(startActivity);
        this.f = new cxw(this, startActivity);
    }

    @Override // defpackage.z930
    public final void A(qfu qfuVar) {
        this.d = qfuVar;
        View viewFindViewById = ((StartActivity) this.c).findViewById(R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.e != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.e);
        }
        bxw bxwVar = new bxw(this, viewFindViewById, (byte) 1);
        this.e = bxwVar;
        viewTreeObserver.addOnPreDrawListener(bxwVar);
    }

    @Override // defpackage.z930
    public final void p() {
        int i;
        StartActivity startActivity = (StartActivity) this.c;
        Resources.Theme theme = startActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(com.qazaqtour.qazaqtour.R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            startActivity.setTheme(i);
        }
        ((ViewGroup) startActivity.getWindow().getDecorView()).setOnHierarchyChangeListener(this.f);
    }
}
