package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gr4 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public gr4(dn20 dn20Var) {
        this.c = new WeakReference(dn20Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ClockFaceView clockFaceView = (ClockFaceView) obj;
                ClockHandView clockHandView = clockFaceView.u;
                if (clockFaceView.isShown()) {
                    clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
                    int height = ((clockFaceView.getHeight() / 2) - clockHandView.i) - clockFaceView.B;
                    if (height != clockFaceView.s) {
                        clockFaceView.s = height;
                        clockFaceView.r();
                        clockHandView.r = clockFaceView.s;
                        clockHandView.invalidate();
                    }
                }
                break;
            default:
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                dn20 dn20Var = (dn20) ((WeakReference) obj).get();
                if (dn20Var != null) {
                    ArrayList arrayList = dn20Var.b;
                    View view = dn20Var.a;
                    if (!arrayList.isEmpty()) {
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int iA = dn20Var.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        int iA2 = dn20Var.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            while (it.hasNext()) {
                                ((tfw) it.next()).l(iA, iA2);
                            }
                            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(dn20Var.c);
                            }
                            dn20Var.c = null;
                            arrayList.clear();
                        }
                    }
                }
                break;
        }
        return true;
    }

    public gr4(ClockFaceView clockFaceView) {
        this.c = clockFaceView;
    }
}
