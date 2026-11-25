package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.media.MediaCodecInfo;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.module.MapboxHttpClient;
import com.mapbox.maps.FeatureStateOperationCallback;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorDelegate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vgk implements Expected.Transformer, FeatureStateOperationCallback, MapLoadingErrorDelegate, uin, qpk {
    public final /* synthetic */ byte b;

    public /* synthetic */ vgk(byte b) {
        this.b = b;
    }

    public static /* bridge */ /* synthetic */ MeasurementManager a(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint b(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ void m(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString().toString());
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        ihnVar.b(new q2("Running a suspending sync task over rxjava. This should use workmanager instead of concat to an observable chain. The observable chain prevents retries and makes one failure fail the batch.", (byte) 7));
    }

    @Override // defpackage.qpk
    public int h(Object obj) {
        String str = ((kpk) obj).a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object obj) {
        return MapboxHttpClient.getLifeCycleStateCallback$lambda$4$lambda$3((String) obj);
    }

    @Override // com.mapbox.maps.FeatureStateOperationCallback
    public void run(Expected expected) {
        switch (this.b) {
            case 1:
                expected.getClass();
                break;
            case 2:
            default:
                expected.getClass();
                break;
            case 3:
                expected.getClass();
                break;
            case 4:
                expected.getClass();
                break;
            case 5:
                expected.getClass();
                break;
        }
    }

    @Override // com.mapbox.maps.MapLoadingErrorDelegate
    public void sendMapLoadingError(MapLoadingError mapLoadingError) {
        mapLoadingError.getClass();
    }
}
