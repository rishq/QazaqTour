package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorDelegate;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Snapshotter;
import com.typesafe.config.ConfigException;
import io.netty.channel.ChannelException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p7t implements h4e, q96, etg, MapLoadingErrorDelegate, Expected.Transformer, Expected.Action {
    public final /* synthetic */ byte b;

    public /* synthetic */ p7t(byte b) {
        this.b = b;
    }

    public static Integer a(IInterface iInterface) {
        u6g u6gVar = (u6g) ((w6g) iInterface);
        u6gVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.health.platform.client.service.IHealthDataService");
            u6gVar.b.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return Integer.valueOf(parcelObtain2.readInt());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException((str + obj + CoreConstants.SINGLE_QUOTE_CHAR).toString());
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new ConfigException.BugOrBroken(str + obj + obj2 + obj3, null);
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new ChannelException(th);
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new Error(str + obj);
    }

    @Override // defpackage.q96
    public void accept(Object obj) {
        ((ogu) obj).b.getClass();
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        return null;
    }

    @Override // defpackage.etg
    public i3 b(st2 st2Var, h1v h1vVar, g1v g1vVar) {
        switch (this.b) {
            case 5:
                return new e1v(st2Var, g1vVar);
            default:
                return new f1v(st2Var, g1vVar);
        }
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object obj) {
        switch (this.b) {
            case 15:
                return Snapshotter.cameraForCoordinates$lambda$20((String) obj);
            case 19:
                String str = (String) obj;
                str.getClass();
                MapboxLogger.logE("SourceState", "Failed to add source: ".concat(str));
                return Boolean.FALSE;
            default:
                Value value = (Value) obj;
                value.getClass();
                Object contents = value.getContents();
                contents.getClass();
                return (Map) contents;
        }
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        switch (this.b) {
            case 16:
                str.getClass();
                MapboxLogger.logE("SnowStateApplier", "Failed to add snow: ".concat(str));
                break;
            default:
                MapboxLogger.logE("SourceState", "setStyleGeoJSONSourceData failed: " + str);
                break;
        }
    }

    @Override // com.mapbox.maps.MapLoadingErrorDelegate
    public void sendMapLoadingError(MapLoadingError mapLoadingError) {
        switch (this.b) {
            case 13:
                mapLoadingError.getClass();
                break;
            default:
                mapLoadingError.getClass();
                break;
        }
    }
}
