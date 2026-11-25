package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.db.MetadataUpdater$MetadataCountry;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.client.plugins.HttpCallValidatorKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.server.netty.NettyApplicationEngine;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.http.HttpConstants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j0b implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ j0b(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 10;
        switch (this.b) {
            case 0:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof l0b) {
                    return (l0b) element;
                }
                return null;
            case 1:
                Pair pair = (Pair) obj;
                pair.getClass();
                List list = (List) pair.b;
                Map map = (Map) pair.c;
                ArrayList<b40> arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((b40) obj2).getOriginalMapId() != 0) {
                        arrayList.add(obj2);
                    }
                }
                int iA = rjk.a(jz4.q(10, arrayList));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (b40 b40Var : arrayList) {
                    linkedHashMap.put(Long.valueOf(b40Var.getOriginalMapId()), Long.valueOf(b40Var.getLocalId()));
                }
                return new Pair(linkedHashMap, map);
            case 2:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                return new dhb((Map) pair2.b, (Map) pair2.c);
            case 3:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.g(m0iVar, 5, null, a930.d, 6);
                return Unit.a;
            case 4:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, "Filter");
                return Unit.a;
            case 5:
                List list2 = (List) obj;
                list2.getClass();
                List list3 = list2;
                int iA2 = rjk.a(jz4.q(10, list3));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                for (Object obj3 : list3) {
                    linkedHashMap2.put(Long.valueOf(((b40) obj3).getLocalId()), obj3);
                }
                return linkedHashMap2;
            case 6:
                return HttpCallValidatorKt.HttpCallValidator$lambda$2((ClientPluginBuilder) obj);
            case 7:
                return HttpClient.lambda$2$lambda$1((HttpClient) obj);
            case 8:
                return HttpClientConfig.install$lambda$2(obj);
            case 9:
                return HttpClientConfig.engineConfig$lambda$0((HttpClientEngineConfig) obj);
            case 10:
                rn4 rn4Var = (rn4) obj;
                rn4Var.getClass();
                rn4.a(rn4Var, "JsonPrimitive", new p9h(new alg((byte) 9)));
                rn4.a(rn4Var, "JsonNull", new p9h(new alg(b)));
                rn4.a(rn4Var, "JsonLiteral", new p9h(new alg((byte) 11)));
                rn4.a(rn4Var, "JsonObject", new p9h(new alg((byte) 12)));
                rn4.a(rn4Var, "JsonArray", new p9h(new alg(HttpConstants.CR)));
                return Unit.a;
            case 11:
                List list4 = (List) obj;
                return new e1i(((Number) list4.get(0)).intValue(), ((Number) list4.get(1)).intValue());
            case 12:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("MapDownloadStateMonitor", "Error with updateSubject", th);
                return Unit.a;
            case 13:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setDuration(50L);
                return Unit.a;
            case 14:
                MetadataUpdater$MetadataCountry metadataUpdater$MetadataCountry = (MetadataUpdater$MetadataCountry) obj;
                metadataUpdater$MetadataCountry.getClass();
                return new fp6(0, metadataUpdater$MetadataCountry.getName(), metadataUpdater$MetadataCountry.getIso_3166_code(), 1, null);
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                j2p j2pVar = (j2p) obj;
                StringBuilder sb = new StringBuilder("[");
                sb.append(j2pVar.b);
                sb.append(", ");
                return rr4.p(sb, j2pVar.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
            case 18:
                return new cy2(uq50.z((hw6) obj));
            case 19:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 20:
                enl enlVar = (enl) obj;
                enlVar.getClass();
                return enlVar.d;
            case 21:
                return NettyApplicationEngine.Configuration.configureBootstrap$lambda$0((ServerBootstrap) obj);
            case 22:
                return NettyApplicationEngine.Configuration.channelPipelineConfig$lambda$1((ChannelPipeline) obj);
            case 23:
                return OkHttpConfig.config$lambda$0((t2o) obj);
            case 24:
                return OkHttpEngine.clientCache$lambda$0((OkHttpClient) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Context) obj).getClass();
                return y9a.b;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                InputStream inputStream = (InputStream) obj;
                inputStream.getClass();
                return inputStream;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Throwable) obj).getClass();
                return Boolean.FALSE;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                return bool2;
        }
    }
}
