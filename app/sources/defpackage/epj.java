package defpackage;

import com.mapbox.common.Cancelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class epj implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ els b;

    public /* synthetic */ epj(els elsVar, byte b) {
        this.a = b;
        this.b = elsVar;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        els elsVar = this.b;
        switch (b) {
            case 0:
                Cancelable cancelable = (Cancelable) elsVar.b;
                if (cancelable != null) {
                    cancelable.cancel();
                }
                elsVar.b = null;
                break;
            case 1:
                m7h m7hVar = (m7h) elsVar.b;
                if (m7hVar != null) {
                    m7hVar.a(null);
                }
                elsVar.b = null;
                break;
            default:
                m7h m7hVar2 = (m7h) elsVar.b;
                if (m7hVar2 != null) {
                    m7hVar2.a(null);
                }
                elsVar.b = null;
                break;
        }
    }
}
