package defpackage;

import android.widget.PopupMenu;
import com.alltrails.bannertoolbar.BannerToolbar;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o03 implements PopupMenu.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupMenu.OnDismissListener
    public final void onDismiss(PopupMenu popupMenu) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Function0 function0 = ((BannerToolbar) obj).g;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                vv10 vv10Var = (vv10) obj;
                vv10Var.e.b(new e55(String.valueOf(vv10Var.a), String.valueOf(vv10Var.b), qe0.Unfollow));
                break;
        }
    }
}
