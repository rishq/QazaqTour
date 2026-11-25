package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l2b {
    public final WeakReference a;
    public final j2b b;
    public final /* synthetic */ m2b c;

    public l2b(m2b m2bVar, Context context) {
        this.c = m2bVar;
        this.a = new WeakReference(context);
        j2b j2bVar = new j2b(this, (byte) 0);
        this.b = j2bVar;
        context.registerDeviceIdChangeListener(new k2b(m2bVar.v.a(m2bVar.t, null), (byte) 0), j2bVar);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
