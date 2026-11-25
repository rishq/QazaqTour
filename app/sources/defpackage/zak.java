package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zak implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapShareFragment c;

    public /* synthetic */ zak(MapShareFragment mapShareFragment, byte b) {
        this.b = b;
        this.c = mapShareFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        MapShareFragment mapShareFragment = this.c;
        switch (b) {
            case 0:
                int i = MapShareFragment.E;
                pd00 trailPhoto = ((a8k) obj).getTrailPhoto();
                if (trailPhoto == null || trailPhoto.getRemoteId() == 0) {
                    y.c("MapShareFragment", "Unable to create photo on server", true);
                    mapShareFragment.l0();
                    mapShareFragment.U(null, mapShareFragment.getString(R.string.share_failure_text), null);
                } else {
                    mapShareFragment.v0(trailPhoto.getRemoteId());
                    mapShareFragment.e0().b(new a2w(trailPhoto.getRemoteId(), mapShareFragment.g0()));
                    mapShareFragment.l0();
                    mapShareFragment.e0().b(new b2w(mapShareFragment.g0()));
                }
                return Unit.a;
            case 1:
                Throwable th = (Throwable) obj;
                int i2 = MapShareFragment.E;
                th.getClass();
                y.b("MapShareFragment", "Error retrieving map " + mapShareFragment.x, th);
                return Unit.a;
            case 2:
                a8k a8kVar = (a8k) obj;
                int i3 = MapShareFragment.E;
                a8kVar.getClass();
                long localId = a8kVar.getLocalId();
                Long l = mapShareFragment.y;
                return Boolean.valueOf(l != null && localId == l.longValue());
            case 3:
                Throwable th2 = (Throwable) obj;
                int i4 = MapShareFragment.E;
                th2.getClass();
                y.b("MapShareFragment", "Error when attempting to create local photo on server", th2);
                mapShareFragment.l0();
                mapShareFragment.U(null, mapShareFragment.getString(R.string.share_failure_text), null);
                mapShareFragment.e0().b(new b2w(mapShareFragment.g0()));
                return Unit.a;
            default:
                if (((Throwable) obj) instanceof IOException) {
                    mapShareFragment.U(mapShareFragment.getString(R.string.network_connection_required_title), mapShareFragment.getString(R.string.network_connection_required_text), null);
                }
                return Unit.a;
        }
    }
}
