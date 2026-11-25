package defpackage;

import com.mapbox.common.experimental.MapboxSupport;
import com.mapbox.common.geofencing.GeofencingFactory;
import com.mapbox.common.geofencing.GeofencingObserverNative;
import com.mapbox.common.geofencing.GeofencingServiceNative;
import com.mapbox.common.geofencing.GeofencingUtils;
import com.mapbox.maps.IndoorManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hke implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ hke(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                GeofencingFactory.setPeer$lambda$0(this.c);
                break;
            case 1:
                GeofencingObserverNative._init_$lambda$0(this.c);
                break;
            case 2:
                GeofencingServiceNative._init_$lambda$0(this.c);
                break;
            case 3:
                GeofencingUtils.setPeer$lambda$0(this.c);
                break;
            case 4:
                IndoorManager.setPeer$lambda$0(this.c);
                break;
            default:
                MapboxSupport.setPeer$lambda$0(this.c);
                break;
        }
    }
}
