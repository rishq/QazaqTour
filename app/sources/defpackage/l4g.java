package defpackage;

import com.alltrails.alltrails.apiclient.BandwidthSamplingEventListener;
import com.alltrails.alltrails.apiclient.CompositeEventListener;
import com.alltrails.alltrails.apiclient.ConfigInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.DeviceInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.GlideResponseInterceptor;
import com.alltrails.alltrails.apiclient.HttpClientName;
import com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor;
import com.alltrails.alltrails.apiclient.NetworkUsageEventListener;
import com.alltrails.alltrails.apiclient.RequestHeaderInterceptor;
import com.alltrails.alltrails.apiclient.SwitchApiEnvironmentInterceptor;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l4g implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ l4g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.i = obj7;
        this.j = obj8;
        this.k = obj9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        Object obj9 = this.d;
        Object obj10 = this.c;
        switch (b) {
            case 0:
                SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor = (SwitchApiEnvironmentInterceptor) obj6;
                NetworkLoggingInterceptor networkLoggingInterceptor = (NetworkLoggingInterceptor) obj5;
                rmj rmjVar = (rmj) obj4;
                BandwidthSamplingEventListener bandwidthSamplingEventListener = (BandwidthSamplingEventListener) obj3;
                NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) obj2;
                t2o t2oVar = (t2o) obj;
                t2oVar.getClass();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                t2oVar.d(60L, timeUnit);
                t2oVar.f(120L, timeUnit);
                t2oVar.c.add(new RequestHeaderInterceptor("Accept", "image/webp,image/*"));
                t2oVar.a((DeviceInformationServiceRequestInterceptor) obj10);
                t2oVar.a((ConfigInformationServiceRequestInterceptor) obj9);
                t2oVar.a((GlideResponseInterceptor) obj8);
                Iterator it = ((Set) obj7).iterator();
                while (it.hasNext()) {
                    t2oVar.a((nvg) it.next());
                }
                vei veiVarB = a.b();
                rmjVar.getClass();
                if (rmjVar instanceof qmj) {
                    veiVarB.add(bandwidthSamplingEventListener);
                }
                nn3.Companion.getClass();
                nn3 nn3VarA = mn3.a();
                nn3 nn3Var = nn3.Prod;
                if (nn3VarA != nn3Var) {
                    networkUsageEventListener.setClientName(HttpClientName.GlideOkHttpClient);
                    veiVarB.add(networkUsageEventListener);
                }
                vei veiVarA = a.a(veiVarB);
                if (!veiVarA.isEmpty()) {
                    Object compositeEventListener = (pxa) CollectionsKt.z0(veiVarA);
                    if (compositeEventListener == null) {
                        compositeEventListener = new CompositeEventListener(veiVarA);
                    }
                    t2oVar.e = new o6s(compositeEventListener, (byte) 17);
                }
                if (mn3.a() != nn3Var) {
                    t2oVar.a(switchApiEnvironmentInterceptor);
                }
                t2oVar.a(networkLoggingInterceptor);
                break;
            case 1:
                fqw fqwVar = (fqw) obj10;
                fqw fqwVar2 = (fqw) obj9;
                List list = (List) obj8;
                bls blsVar = (bls) obj7;
                bls blsVar2 = (bls) obj6;
                Function0 function0 = (Function0) obj5;
                to6 to6Var = (to6) obj4;
                uhl uhlVar = (uhl) obj3;
                pr4 pr4Var = (pr4) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                float fG = (zBooleanValue ? fqwVar : fqwVar2).g();
                float fM = rjw.m(fG, list, blsVar.b, blsVar2.b);
                if (fG != fM) {
                    ln1.f0(to6Var, null, null, new gjw(fG, fM, function0, zBooleanValue, fqwVar, fqwVar2, uhlVar, blsVar, blsVar2, pr4Var, null), 3);
                } else if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.d(new j900((byte) 27));
                y4cVar.h(((uex) obj10).a);
                y4cVar.d(new j900((byte) 10));
                y4cVar.m(new h900((uex) obj9, (uex) obj8, (uex) obj7, (uex) obj6, (byte) 3));
                y4cVar.m(new h900((uex) obj5, (uex) obj4, (uex) obj3, (uex) obj2, (byte) 4));
                break;
        }
        return Unit.a;
    }
}
