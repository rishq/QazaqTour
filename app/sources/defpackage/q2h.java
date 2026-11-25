package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class q2h implements hq10 {
    public final WeakReference a;
    public final String b;

    public q2h(WeakReference weakReference, String str) {
        this.a = weakReference;
        this.b = str;
    }

    @Override // defpackage.hq10
    public final Object a(Continuation continuation) {
        Context context = (Context) this.a.get();
        boolean z = false;
        if (context == null) {
            y.h("IsPermissionGranted", "Context unavailable for permission check");
        } else if (szr.n(context, this.b) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
