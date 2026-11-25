package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eww implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eww(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((Runnable) obj).run();
                break;
            default:
                ((z570) obj).c();
                break;
        }
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((Runnable) obj).run();
                break;
            default:
                ((z570) obj).c();
                break;
        }
    }
}
