package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sl50 implements sl60 {
    public final wl60 a;
    public final wl60 b;

    public sl50(iu40 iu40Var, rl60 rl60Var) {
        this.a = iu40Var;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ck50 g() {
        return new ck50(((iu40) this.a).a(), (Intent) this.b.g(), (byte) 4);
    }
}
