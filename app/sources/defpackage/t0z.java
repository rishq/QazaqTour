package defpackage;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t0z implements pc, bzk {
    public final /* synthetic */ Toolbar b;

    public /* synthetic */ t0z(Toolbar toolbar) {
        this.b = toolbar;
    }

    @Override // defpackage.bzk
    public void j(dzk dzkVar) {
        Toolbar toolbar = this.b;
        a aVar = toolbar.b.u;
        if (aVar == null || !aVar.m()) {
            Iterator it = toolbar.H.b.iterator();
            while (it.hasNext()) {
                ((g0l) it.next()).b(dzkVar);
            }
        }
        y0z y0zVar = toolbar.P;
        if (y0zVar != null) {
            y0zVar.j(dzkVar);
        }
    }

    @Override // defpackage.bzk
    public boolean n(dzk dzkVar, MenuItem menuItem) {
        return false;
    }
}
