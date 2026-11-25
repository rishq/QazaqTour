package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v0z implements f0l {
    public dzk b;
    public ozk c;
    public final /* synthetic */ Toolbar d;

    public v0z(Toolbar toolbar) {
        this.d = toolbar;
    }

    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final boolean d(ozk ozkVar) {
        Toolbar toolbar = this.d;
        KeyEvent.Callback callback = toolbar.j;
        if (callback instanceof sy4) {
            ((sy4) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.j);
        toolbar.removeView(toolbar.i);
        toolbar.j = null;
        ArrayList arrayList = toolbar.F;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.c = null;
        toolbar.requestLayout();
        ozkVar.C = false;
        ozkVar.n.r(false);
        toolbar.v();
        return true;
    }

    @Override // defpackage.f0l
    public final int getId() {
        return 0;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        return null;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        if (this.c != null) {
            dzk dzkVar = this.b;
            if (dzkVar != null) {
                int size = dzkVar.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.b.getItem(i) == this.c) {
                        return;
                    }
                }
            }
            d(this.c);
        }
    }

    @Override // defpackage.f0l
    public final boolean j() {
        return false;
    }

    @Override // defpackage.f0l
    public final boolean k(ozk ozkVar) {
        Toolbar toolbar = this.d;
        toolbar.c();
        ViewParent parent = toolbar.i.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.i);
            }
            toolbar.addView(toolbar.i);
        }
        View actionView = ozkVar.getActionView();
        toolbar.j = actionView;
        this.c = ozkVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.j);
            }
            w0z w0zVarH = Toolbar.h();
            w0zVarH.a = (toolbar.o & SyslogConstants.LOG_ALERT) | 8388611;
            w0zVarH.b = (byte) 2;
            toolbar.j.setLayoutParams(w0zVarH);
            toolbar.addView(toolbar.j);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((w0z) childAt.getLayoutParams()).b != 2 && childAt != toolbar.b) {
                toolbar.removeViewAt(childCount);
                toolbar.F.add(childAt);
            }
        }
        toolbar.requestLayout();
        ozkVar.C = true;
        ozkVar.n.r(false);
        KeyEvent.Callback callback = toolbar.j;
        if (callback instanceof sy4) {
            ((sy4) callback).onActionViewExpanded();
        }
        toolbar.v();
        return true;
    }

    @Override // defpackage.f0l
    public final void l(Context context, dzk dzkVar) {
        ozk ozkVar;
        dzk dzkVar2 = this.b;
        if (dzkVar2 != null && (ozkVar = this.c) != null) {
            dzkVar2.d(ozkVar);
        }
        this.b = dzkVar;
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
    }
}
