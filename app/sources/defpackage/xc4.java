package defpackage;

import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xc4 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc4(Object obj, Object obj2, Object obj3, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listA;
        byte b = this.h;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                List list = (List) obj2;
                wc4 wc4Var = ((yc4) obj3).b;
                if (wc4Var != null && (listA = wc4Var.a((String) obj, list)) != null) {
                    list = listA;
                }
                List<Certificate> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (Certificate certificate : list2) {
                    certificate.getClass();
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 1:
                return new uoj((MapboxMap) ((xs2) obj3).b, (MapTelemetry) obj2, (MapGeofencingConsent) obj);
            case 2:
                wc4 wc4Var2 = ((yc4) obj3).b;
                wc4Var2.getClass();
                return wc4Var2.a(((uu) obj).i.d, ((iif) obj2).a());
            default:
                b2 b2Var = (b2) obj3;
                b2Var.removeOnAttachStateChangeListener((czd) obj2);
                o41.F(b2Var).a.remove((vj20) obj);
                return Unit.a;
        }
    }
}
