package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d4w {
    public final Activity a;
    public final hz0 b;
    public final ys0 c;

    public d4w(Activity activity, hz0 hz0Var, ys0 ys0Var) {
        activity.getClass();
        hz0Var.getClass();
        ys0Var.getClass();
        this.a = activity;
        this.b = hz0Var;
        this.c = ys0Var;
    }

    public final void a(c4w c4wVar, long j) {
        c4wVar.getClass();
        Context baseContext = this.a.getBaseContext();
        baseContext.getClass();
        tnt tntVarC = new lie(baseContext).c(null, c4wVar.a, c4wVar.b);
        int i = 0;
        Class<d4w> cls = d4w.class;
        d0f.V0(this.a, null, null, null, tntVarC, new esu(1, this, cls, "onShareChannelSelected", "onShareChannelSelected(Landroid/content/ComponentName;)V", i, (byte) 14), new djv(0, this, cls, "onShareCanceled", "onShareCanceled()V", i, (byte) 25), 14);
        this.b.b(new wyv(null, null, null, null, String.valueOf(j), null, null, null, null, null, null, null, null, null, this.c, 196575));
    }
}
