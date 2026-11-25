package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.widget.PopupMenu;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vv10 extends p2e {
    public final long a;
    public final long b;
    public final sdi c;
    public final String d;
    public final hz0 e;
    public final xj00 f;

    public vv10(long j, long j2, sdi sdiVar, String str, hz0 hz0Var, xj00 xj00Var) {
        sdiVar.getClass();
        str.getClass();
        hz0Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = sdiVar;
        this.d = str;
        this.e = hz0Var;
        this.f = xj00Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
        userDetailsFragment.getClass();
        Context contextRequireContext = userDetailsFragment.requireContext();
        contextRequireContext.getClass();
        ConstraintLayout constraintLayout = userDetailsFragment.V().u.m.h.s;
        constraintLayout.getClass();
        this.e.b(new f55(String.valueOf(this.a), String.valueOf(this.b), qe0.Unfollow));
        PopupMenu popupMenu = new PopupMenu(contextRequireContext, constraintLayout);
        popupMenu.getMenu().add(0, 0, 0, this.d);
        if (this.c.getRel() == wdi.Unblock) {
            MenuItem menuItemFindItem = popupMenu.getMenu().findItem(0);
            menuItemFindItem.getClass();
            p9q.u(menuItemFindItem, contextRequireContext);
        }
        popupMenu.setOnMenuItemClickListener(new kpd(this, (byte) 4));
        popupMenu.setOnDismissListener(new o03(this, (byte) 1));
        popupMenu.show();
    }
}
