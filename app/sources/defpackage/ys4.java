package defpackage;

import co.datadome.sdk.DataDomeInterceptor;
import com.qazaqtour.qazaqtour.apiclient.ConfigInformationServiceRequestInterceptor;
import com.qazaqtour.qazaqtour.apiclient.DeviceInformationServiceRequestInterceptor;
import com.qazaqtour.qazaqtour.apiclient.HttpClientName;
import com.qazaqtour.qazaqtour.apiclient.NetworkLoggingInterceptor;
import com.qazaqtour.qazaqtour.apiclient.NetworkUsageEventListener;
import com.qazaqtour.qazaqtour.apiclient.RequestHeaderInterceptor;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ys4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ DeviceInformationServiceRequestInterceptor c;
    public final /* synthetic */ DataDomeInterceptor d;
    public final /* synthetic */ ConfigInformationServiceRequestInterceptor e;
    public final /* synthetic */ NetworkUsageEventListener f;
    public final /* synthetic */ NetworkLoggingInterceptor g;

    public /* synthetic */ ys4(DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor, DataDomeInterceptor dataDomeInterceptor, ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor, NetworkUsageEventListener networkUsageEventListener, NetworkLoggingInterceptor networkLoggingInterceptor, byte b) {
        this.b = b;
        this.c = deviceInformationServiceRequestInterceptor;
        this.d = dataDomeInterceptor;
        this.e = configInformationServiceRequestInterceptor;
        this.f = networkUsageEventListener;
        this.g = networkLoggingInterceptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        NetworkLoggingInterceptor networkLoggingInterceptor = this.g;
        NetworkUsageEventListener networkUsageEventListener = this.f;
        ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor = this.e;
        DataDomeInterceptor dataDomeInterceptor = this.d;
        DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor = this.c;
        t2o t2oVar = (t2o) obj;
        switch (b) {
            case 0:
                t2oVar.getClass();
                t2oVar.d(60L, timeUnit);
                t2oVar.f(120L, timeUnit);
                ArrayList arrayList = t2oVar.c;
                arrayList.add(deviceInformationServiceRequestInterceptor);
                arrayList.add(dataDomeInterceptor);
                arrayList.add(configInformationServiceRequestInterceptor);
                arrayList.add(new RequestHeaderInterceptor("Accept", "image/webp,image/*"));
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    networkUsageEventListener.setClientName(HttpClientName.CoilOkHttpClient);
                    t2oVar.e = new o6s(networkUsageEventListener, (byte) 17);
                }
                arrayList.add(networkLoggingInterceptor);
                break;
            default:
                t2oVar.getClass();
                t2oVar.d(60L, timeUnit);
                t2oVar.f(120L, timeUnit);
                ArrayList arrayList2 = t2oVar.c;
                arrayList2.add(deviceInformationServiceRequestInterceptor);
                arrayList2.add(dataDomeInterceptor);
                arrayList2.add(configInformationServiceRequestInterceptor);
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    networkUsageEventListener.setClientName(HttpClientName.VideoOkHttpClient);
                    t2oVar.e = new o6s(networkUsageEventListener, (byte) 17);
                }
                arrayList2.add(networkLoggingInterceptor);
                break;
        }
        return Unit.a;
    }
}
