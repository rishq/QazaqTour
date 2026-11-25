package defpackage;

import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.google.android.material.appbar.AppBarLayout;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ad6 implements ik1 {
    public int a = -1;
    public boolean b;
    public final /* synthetic */ ContentListFragment c;
    public final /* synthetic */ String d;

    public ad6(ContentListFragment contentListFragment, String str) {
        this.c = contentListFragment;
        this.d = str;
    }

    @Override // defpackage.ik1
    public final void a(AppBarLayout appBarLayout, int i) {
        int totalScrollRange = this.a;
        if (totalScrollRange == -1) {
            totalScrollRange = appBarLayout.getTotalScrollRange();
            this.a = totalScrollRange;
        }
        int i2 = totalScrollRange + i;
        ContentListFragment contentListFragment = this.c;
        if (i2 == 0) {
            this.b = true;
            pw5 pw5Var = ContentListFragment.i1;
            contentListFragment.b0().E.setTitle(this.d);
        } else if (this.b) {
            pw5 pw5Var2 = ContentListFragment.i1;
            contentListFragment.b0().E.setTitle(ServerSentEventKt.SPACE);
            this.b = false;
        }
    }
}
