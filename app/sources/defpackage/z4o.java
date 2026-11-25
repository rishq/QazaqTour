package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z4o implements hd6 {
    public final o38 a;
    public final long b;
    public final long c;
    public final long d;

    public z4o(o38 o38Var, long j, long j2, long j3) {
        this.a = o38Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        ln1.f0(vbh.B(contentListFragment.getLifecycle()), null, null, new tim((Object) this, (Object) contentListFragment, (Continuation) null, (byte) 27), 3);
    }
}
