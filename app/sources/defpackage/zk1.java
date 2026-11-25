package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zk1 extends rm20 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zk1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.rm20, defpackage.qm20
    public void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((il1) ((vd) obj).c).w.setVisibility(0);
                break;
            case 1:
                il1 il1Var = (il1) obj;
                il1Var.w.setVisibility(0);
                if (il1Var.w.getParent() instanceof View) {
                    View view = (View) il1Var.w.getParent();
                    WeakHashMap weakHashMap = tj20.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }

    @Override // defpackage.qm20
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                il1 il1Var = (il1) ((vd) obj).c;
                il1Var.w.setAlpha(1.0f);
                il1Var.z.d(null);
                il1Var.z = null;
                break;
            case 1:
                il1 il1Var2 = (il1) obj;
                il1Var2.w.setAlpha(1.0f);
                il1Var2.z.d(null);
                il1Var2.z = null;
                break;
            default:
                il1 il1Var3 = (il1) ((tb60) obj).d;
                il1Var3.w.setVisibility(8);
                PopupWindow popupWindow = il1Var3.x;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (il1Var3.w.getParent() instanceof View) {
                    View view = (View) il1Var3.w.getParent();
                    WeakHashMap weakHashMap = tj20.a;
                    view.requestApplyInsets();
                }
                il1Var3.w.e();
                il1Var3.z.d(null);
                il1Var3.z = null;
                ViewGroup viewGroup = il1Var3.B;
                WeakHashMap weakHashMap2 = tj20.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
