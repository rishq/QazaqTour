package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class owd implements g0l {
    public final /* synthetic */ y a;

    public owd(y yVar) {
        this.a = yVar;
    }

    @Override // defpackage.g0l
    public final void a(Menu menu) {
        this.a.q(menu);
    }

    @Override // defpackage.g0l
    public final void b(Menu menu) {
        this.a.t(menu);
    }

    @Override // defpackage.g0l
    public final boolean c(MenuItem menuItem) {
        return this.a.p(menuItem);
    }

    @Override // defpackage.g0l
    public final void d(Menu menu, MenuInflater menuInflater) {
        this.a.k(menu, menuInflater);
    }
}
