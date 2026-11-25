package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatSpinner;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xl1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xl1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Activity activity;
        byte b = this.b;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().b()) {
                    appCompatSpinner.g.k(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                dm1 dm1Var = (dm1) obj;
                AppCompatSpinner appCompatSpinner2 = dm1Var.G;
                if (appCompatSpinner2.isAttachedToWindow() && appCompatSpinner2.getGlobalVisibleRect(dm1Var.E)) {
                    dm1Var.s();
                    dm1Var.a();
                } else {
                    dm1Var.dismiss();
                }
                break;
            case 2:
                jb4 jb4Var = (jb4) obj;
                ArrayList arrayList = jb4Var.i;
                if (jb4Var.b() && arrayList.size() > 0 && !((ib4) arrayList.get(0)).a.y) {
                    View view = jb4Var.p;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((ib4) it.next()).a.a();
                        }
                    } else {
                        jb4Var.dismiss();
                    }
                    break;
                }
                break;
            case 3:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.j;
                navigationView.getLocationOnScreen(iArr);
                boolean z2 = iArr[1] == 0;
                uvl uvlVar = navigationView.h;
                if (uvlVar.w != z2) {
                    uvlVar.w = z2;
                    int i = (uvlVar.c.getChildCount() == 0 && uvlVar.w) ? uvlVar.y : 0;
                    NavigationMenuView navigationMenuView = uvlVar.b;
                    navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
                }
                navigationView.setDrawTopInsetForeground(z2 && navigationView.m);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    boolean z3 = activity.findViewById(R.id.content).getHeight() == navigationView.getHeight();
                    boolean z4 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;
                    if (z3 && z4 && navigationView.n) {
                        z = true;
                    }
                    navigationView.setDrawBottomInsetForeground(z);
                }
                break;
            default:
                i2x i2xVar = (i2x) obj;
                d0l d0lVar = i2xVar.i;
                if (i2xVar.b() && !d0lVar.y) {
                    View view2 = i2xVar.n;
                    if (view2 != null && view2.isShown()) {
                        d0lVar.a();
                    } else {
                        i2xVar.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
