package defpackage;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.q;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jwd extends zvd {
    public final q b;
    public final Context c;
    public final Handler d;
    public final xwd e;

    public jwd(q qVar) {
        Handler handler = new Handler();
        this.b = qVar;
        this.c = qVar;
        this.d = handler;
        this.e = new xwd();
    }
}
