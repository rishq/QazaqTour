package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpPlainTextKt;
import io.ktor.client.plugins.HttpRedirectKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.HttpUrlEncodedKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.auth.HttpAuthHeaderKt;
import io.ktor.server.application.PluginBuilder;
import io.ktor.server.routing.IgnoreTrailingSlashKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hyf implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ hyf(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                qtr qtrVar = (qtr) obj;
                qtrVar.getClass();
                return qtrVar.a();
            case 1:
                return HttpAuthHeaderKt.unescaped$lambda$2((MatchResult) obj);
            case 2:
                return HttpClientEngineFactory.DefaultImpls.create$lambda$0((HttpClientEngineConfig) obj);
            case 3:
                return HttpClientJvmKt.HttpClient$lambda$0((HttpClientConfig) obj);
            case 4:
                return HttpClientKt.HttpClient$lambda$0((HttpClientConfig) obj);
            case 5:
                return HttpClientPlugin.DefaultImpls.prepare$lambda$0(obj);
            case 6:
                return HttpPlainTextKt.HttpPlainText$lambda$6((ClientPluginBuilder) obj);
            case 7:
                return HttpRedirectKt.HttpRedirect$lambda$2((ClientPluginBuilder) obj);
            case 8:
                return HttpRequestKt.invoke$lambda$2((URLBuilder) obj);
            case 9:
                return HttpRequestKt.url$lambda$1((URLBuilder) obj);
            case 10:
                return HttpRequestLifecycleKt.HttpRequestLifecycle$lambda$0((ClientPluginBuilder) obj);
            case 11:
                return HttpRequestRetryKt.HttpRequestRetry$lambda$1((ClientPluginBuilder) obj);
            case 12:
                return HttpTimeoutKt.HttpTimeout$lambda$1((ClientPluginBuilder) obj);
            case 13:
                return HttpUrlEncodedKt.formUrlEncodeTo$lambda$5((Pair) obj);
            case 14:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.o(mivVar);
                return Unit.a;
            case 15:
                return IgnoreTrailingSlashKt.IgnoreTrailingSlash$lambda$0((PluginBuilder) obj);
            case 16:
                return Unit.a;
            case 17:
                ((String) obj).getClass();
                return Unit.a;
            case 18:
                uz5 uz5Var = (uz5) obj;
                uz5Var.getClass();
                return new f36.c(uz5Var);
            case 19:
                Long l = (Long) obj;
                l.getClass();
                return new f36.b(l.longValue());
            case 20:
                rv5 rv5Var = (rv5) obj;
                rv5Var.getClass();
                return rv5Var.getFollowRequests();
            case 21:
                dpd dpdVar = (dpd) obj;
                dpdVar.getClass();
                List<uz5> received = dpdVar.getReceived();
                return received == null ? y9a.b : received;
            case 22:
                List list = (List) obj;
                list.getClass();
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new d26((uz5) it.next(), false));
                }
                return arrayList;
            case 23:
                if (((Boolean) obj).booleanValue()) {
                    y.e("QazaqTour", "Sending crash results");
                    FirebaseCrashlytics.getInstance().sendUnsentReports();
                } else {
                    y.e("QazaqTour", "No crash reports to send");
                }
                return Unit.a;
            case 24:
                ((gng) obj).getClass();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((gng) obj).getClass();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.o(mivVar2);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.o(mivVar3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((gng) obj).getClass();
                return Unit.a;
            default:
                return Unit.a;
        }
    }
}
