package defpackage;

import co.datadome.sdk.DataDomeInterceptor;
import com.alltrails.alltrails.apiclient.BandwidthSamplingEventListener;
import com.alltrails.alltrails.apiclient.CompositeEventListener;
import com.alltrails.alltrails.apiclient.ConfigInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.DeviceInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.HttpClientName;
import com.alltrails.alltrails.apiclient.NetworkConstraintAwareTimeoutInterceptor;
import com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor;
import com.alltrails.alltrails.apiclient.NetworkUsageEventListener;
import com.alltrails.alltrails.apiclient.ReceivedCookiesInterceptor;
import com.alltrails.alltrails.apiclient.SwitchApiEnvironmentInterceptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b00 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;

    public b00(i550 i550Var, a40 a40Var, DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor, ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor, DataDomeInterceptor dataDomeInterceptor, SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor, NetworkLoggingInterceptor networkLoggingInterceptor, ReceivedCookiesInterceptor receivedCookiesInterceptor, fg10 fg10Var, qf8 qf8Var, sk2 sk2Var, NetworkConstraintAwareTimeoutInterceptor networkConstraintAwareTimeoutInterceptor, NetworkUsageEventListener networkUsageEventListener, BandwidthSamplingEventListener bandwidthSamplingEventListener, rmj rmjVar) {
        deviceInformationServiceRequestInterceptor.getClass();
        configInformationServiceRequestInterceptor.getClass();
        dataDomeInterceptor.getClass();
        switchApiEnvironmentInterceptor.getClass();
        networkLoggingInterceptor.getClass();
        qf8Var.getClass();
        networkUsageEventListener.getClass();
        rmjVar.getClass();
        this.a = i550Var;
        this.b = a40Var;
        this.c = deviceInformationServiceRequestInterceptor;
        this.d = configInformationServiceRequestInterceptor;
        this.e = dataDomeInterceptor;
        this.f = switchApiEnvironmentInterceptor;
        this.g = networkLoggingInterceptor;
        this.h = receivedCookiesInterceptor;
        this.i = fg10Var;
        this.j = qf8Var;
        this.k = sk2Var;
        this.l = networkConstraintAwareTimeoutInterceptor;
        this.m = networkUsageEventListener;
        this.n = bandwidthSamplingEventListener;
        this.o = rmjVar;
    }

    public OkHttpClient a(final Set set, final boolean z, final boolean z2, final HttpClientName httpClientName) {
        httpClientName.getClass();
        return ((i550) this.a).o(new Function1() { // from class: a00
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                t2o t2oVar = (t2o) obj;
                t2oVar.getClass();
                ArrayList arrayList = t2oVar.c;
                boolean z3 = z2;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (z3) {
                    t2oVar.c(20L, timeUnit);
                } else {
                    t2oVar.d(20L, timeUnit);
                    t2oVar.f(120L, timeUnit);
                }
                vei veiVarB = a.b();
                b00 b00Var = this;
                rmj rmjVar = (rmj) b00Var.o;
                rmjVar.getClass();
                if (rmjVar instanceof qmj) {
                    veiVarB.add((BandwidthSamplingEventListener) b00Var.n);
                }
                HttpClientName httpClientName2 = HttpClientName.AllTrailsApiClient;
                HttpClientName httpClientName3 = httpClientName;
                if (httpClientName3 == httpClientName2) {
                    NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) b00Var.m;
                    networkUsageEventListener.setClientName(httpClientName3);
                    veiVarB.add(networkUsageEventListener);
                }
                vei veiVarA = a.a(veiVarB);
                Object compositeEventListener = (pxa) CollectionsKt.z0(veiVarA);
                if (compositeEventListener == null) {
                    compositeEventListener = new CompositeEventListener(veiVarA);
                }
                byte[] bArr = ua20.a;
                t2oVar.e = new o6s(compositeEventListener, (byte) 17);
                t2oVar.h = z;
                t2oVar.j = vl6.l0;
                arrayList.add((NetworkConstraintAwareTimeoutInterceptor) b00Var.l);
                t2oVar.a((DeviceInformationServiceRequestInterceptor) b00Var.c);
                t2oVar.a((ConfigInformationServiceRequestInterceptor) b00Var.d);
                t2oVar.a((SwitchApiEnvironmentInterceptor) b00Var.f);
                t2oVar.a((DataDomeInterceptor) b00Var.e);
                t2oVar.a((NetworkLoggingInterceptor) b00Var.g);
                arrayList.add((fg10) b00Var.i);
                arrayList.add((a40) b00Var.b);
                arrayList.add((sk2) b00Var.k);
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    t2oVar.a((qf8) b00Var.j);
                    arrayList.add(new t4g());
                    arrayList.add((ReceivedCookiesInterceptor) b00Var.h);
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    t2oVar.a((nvg) it.next());
                }
                return Unit.a;
            }
        });
    }

    public b00(fcj fcjVar, lns lnsVar, lns lnsVar2, r79 r79Var, ug5 ug5Var, c6j c6jVar, hct hctVar, aal aalVar, aps apsVar, ug1 ug1Var, c66 c66Var, a1n a1nVar, dyg dygVar, pk5 pk5Var) {
        y2y.a.getClass();
        pl5 pl5Var = x2y.b;
        a1nVar.getClass();
        pl5Var.getClass();
        this.a = fcjVar;
        this.b = lnsVar;
        this.c = lnsVar2;
        this.d = r79Var;
        this.e = ug5Var;
        this.f = c6jVar;
        this.g = hctVar;
        this.h = aalVar;
        this.i = apsVar;
        this.j = ug1Var;
        this.k = c66Var;
        this.l = a1nVar;
        this.m = dygVar;
        this.n = pk5Var;
        this.o = pl5Var;
    }
}
