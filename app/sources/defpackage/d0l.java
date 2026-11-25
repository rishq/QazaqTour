package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d0l extends tmi implements nzk {
    public static final Method D;
    public xp30 C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.nzk
    public final void e(dzk dzkVar, MenuItem menuItem) {
        xp30 xp30Var = this.C;
        if (xp30Var != null) {
            xp30Var.e(dzkVar, menuItem);
        }
    }

    @Override // defpackage.nzk
    public final void l(dzk dzkVar, ozk ozkVar) {
        xp30 xp30Var = this.C;
        if (xp30Var != null) {
            xp30Var.l(dzkVar, ozkVar);
        }
    }

    @Override // defpackage.tmi
    public final ut9 q(Context context, boolean z) {
        c0l c0lVar = new c0l(context, z);
        c0lVar.setHoverListener(this);
        return c0lVar;
    }
}
