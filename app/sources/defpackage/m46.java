package defpackage;

import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m46 implements l46 {
    public final y a;

    public m46(y yVar) {
        yVar.getClass();
        this.a = yVar;
    }

    @Override // defpackage.l46
    public final void d(boolean z) {
        ConnectionsFragment.r.getClass();
        ConnectionsFragment connectionsFragmentH = vs5.h(false);
        y yVar = this.a;
        yVar.getClass();
        a aVar = new a(yVar);
        aVar.d("ConnectionsFragment");
        aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        aVar.n(R.id.full_screen_layout, connectionsFragmentH, "ConnectionsFragment");
        aVar.g();
    }
}
