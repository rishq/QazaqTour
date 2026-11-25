package com.mapbox.common.geofencing;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ a(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                AddFeatureCallbackNative._init_$lambda$0(this.c);
                break;
            case 1:
                AddObserverCallbackNative._init_$lambda$0(this.c);
                break;
            case 2:
                ClearFeaturesCallbackNative._init_$lambda$0(this.c);
                break;
            case 3:
                ConfigureCallbackNative._init_$lambda$0(this.c);
                break;
            case 4:
                GeofencingUtilsUserConsentResponseCallbackNative._init_$lambda$0(this.c);
                break;
            case 5:
                GetFeatureCallbackNative._init_$lambda$0(this.c);
                break;
            case 6:
                GetOptionsCallbackNative._init_$lambda$0(this.c);
                break;
            case 7:
                RemoveFeatureCallbackNative._init_$lambda$0(this.c);
                break;
            default:
                RemoveObserverCallbackNative._init_$lambda$0(this.c);
                break;
        }
    }
}
