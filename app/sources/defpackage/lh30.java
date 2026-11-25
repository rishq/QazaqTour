package defpackage;

import com.userleap.internal.ui.SprigNestedScrollView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lh30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oi30 c;

    public /* synthetic */ lh30(oi30 oi30Var, byte b) {
        this.b = b;
        this.c = oi30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        oi30 oi30Var = this.c;
        switch (b) {
            case 0:
                SprigNestedScrollView sprigNestedScrollView = oi30Var.f;
                if (sprigNestedScrollView != null) {
                    oi30Var.b(sprigNestedScrollView.getScrollY());
                }
                break;
            default:
                SprigNestedScrollView sprigNestedScrollView2 = oi30Var.f;
                if (sprigNestedScrollView2 != null) {
                    sprigNestedScrollView2.k(130);
                }
                SprigNestedScrollView sprigNestedScrollView3 = oi30Var.f;
                if (sprigNestedScrollView3 != null) {
                    sprigNestedScrollView3.postDelayed(new lh30(oi30Var, (byte) 0), 100L);
                }
                break;
        }
    }
}
