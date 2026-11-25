package defpackage;

import android.content.Context;
import android.view.GestureDetector;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lke {
    public jke a;
    public l4n b;
    public final GestureDetector c;
    public final gcl d;
    public final fwt e;
    public final guu f;

    public lke(Context context, jke jkeVar) {
        this.a = jkeVar;
        this.c = new GestureDetector(context, new kke(this, (byte) 0));
        this.d = new gcl(context, new p9b(this));
        tab tabVar = new tab();
        tabVar.c = this;
        this.e = new fwt(context, tabVar);
        ijc ijcVar = new ijc();
        ijcVar.c = this;
        this.f = new guu(context, new b57(ijcVar, (byte) 1));
    }
}
