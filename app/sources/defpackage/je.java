package defpackage;

import com.mapbox.common.Cancelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class je implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Cancelable b;

    public /* synthetic */ je(Cancelable cancelable, byte b) {
        this.a = b;
        this.b = cancelable;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        switch (this.a) {
            case 0:
                this.b.cancel();
                break;
            case 1:
                this.b.cancel();
                break;
            case 2:
                this.b.cancel();
                break;
            default:
                this.b.cancel();
                break;
        }
    }
}
