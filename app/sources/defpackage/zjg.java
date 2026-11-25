package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zjg implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zjg(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ckg) obj).b();
                break;
            case 1:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                try {
                    recordingDetailFragment.e0().G.k(Integer.valueOf(recordingDetailFragment.a0().U.getScrollY()));
                    int scrollY = recordingDetailFragment.a0().U.getScrollY();
                    g7 g7Var = recordingDetailFragment.B;
                    if (scrollY > 0) {
                        ((q5z) g7Var.getValue()).H6(false);
                    } else {
                        ((q5z) g7Var.getValue()).H6(true);
                    }
                } catch (IllegalStateException unused) {
                    y.c("RecordingDetailFragment", "View was cleared before scroll listener cleanup", true);
                    return;
                }
                break;
            default:
                gj30 gj30Var = (gj30) obj;
                v2y v2yVar = gj30Var.B;
                WebView webView = gj30Var.d;
                if (webView != null) {
                    int scrollY2 = webView.getScrollY();
                    int i = scrollY2 - gj30Var.y;
                    gj30Var.y = scrollY2;
                    ArrayList arrayList = gj30Var.A;
                    if (arrayList == null || !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (((ValueAnimator) it.next()).isRunning()) {
                                break;
                            }
                        }
                    }
                    if (scrollY2 <= ((Number) v2yVar.getValue()).intValue()) {
                        gj30Var.z = 0;
                        gj30Var.e(false);
                    } else if (i != 0) {
                        boolean z = i > 0;
                        int i2 = gj30Var.z;
                        if (z != (i2 > 0)) {
                            gj30Var.z = 0;
                            i2 = 0;
                        }
                        int i3 = i2 + i;
                        gj30Var.z = i3;
                        if (i3 > ((Number) v2yVar.getValue()).intValue()) {
                            gj30Var.e(true);
                        } else if (gj30Var.z < (-((Number) v2yVar.getValue()).intValue())) {
                            gj30Var.e(false);
                        }
                    }
                }
                break;
        }
    }
}
