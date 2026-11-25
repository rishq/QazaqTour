package defpackage;

import com.mapbox.common.Cancelable;
import com.mapbox.common.location.LocationObserver;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zo8 implements LocationObserver {
    public boolean a;
    public final /* synthetic */ Cancelable b;
    public final /* synthetic */ acr c;

    public zo8(Cancelable cancelable, acr acrVar) {
        this.b = cancelable;
        this.c = acrVar;
        this.a = cancelable != null;
    }

    @Override // com.mapbox.common.location.LocationObserver
    public final void onLocationUpdateReceived(List list) {
        list.getClass();
        if (this.a) {
            Cancelable cancelable = this.b;
            if (cancelable != null) {
                cancelable.cancel();
            }
            this.a = false;
        }
        al6.X0(this.c, CollectionsKt.d0(list));
    }
}
