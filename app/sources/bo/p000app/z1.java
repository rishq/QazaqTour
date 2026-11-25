package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.SdkFlavor;
import java.util.EnumSet;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002j\u0002`\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\r\u001a\u0004\u0018\u00010\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\u0007\u0010\fR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0007\u0010\u0016R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\n\u0010\u0011R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001e\u0010!\u001a\u0004\u0018\u00010\u001d8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\u0007\u0010 R\u001e\u0010&\u001a\u0004\u0018\u00010\"8&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b\u0007\u0010%R\u001e\u0010)\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\u0011R\u001e\u0010,\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u0011R\u001e\u00100\u001a\u0004\u0018\u00010-8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010.\"\u0004\b\u0007\u0010/R\u001e\u00102\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010\u000f\"\u0004\b#\u0010\u0011R\u001e\u00103\u001a\u0004\u0018\u00010\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u000f\"\u0004\b\u0007\u0010\u0011R\u001e\u00108\u001a\u0004\u0018\u0001048&@&X¦\u000e¢\u0006\f\u001a\u0004\b(\u00105\"\u0004\b6\u00107R*\u0010?\u001a\u0010\u0012\u0004\u0012\u00020:\u0018\u000109j\u0004\u0018\u0001`;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b\u0007\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020D8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010ER\u0014\u0010G\u001a\u00020D8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010Eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006HÀ\u0006\u0001"}, d2 = {"Lbo/app/z1;", "Lbo/app/l2;", "", "", "Lcom/braze/communication/MutableHttpHeaders;", "existingHeaders", "", "a", "(Ljava/util/Map;)V", "Lbo/app/k0;", "f", "()Lbo/app/k0;", "(Lbo/app/k0;)V", "device", "getDeviceId", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "deviceId", "", "j", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "requestInitiationTime", "getApiKey", "apiKey", "getSdkVersion", "g", "sdkVersion", "Lcom/braze/enums/SdkFlavor;", "getSdkFlavor", "()Lcom/braze/enums/SdkFlavor;", "(Lcom/braze/enums/SdkFlavor;)V", "sdkFlavor", "Lbo/app/x3;", DateTokenConverter.CONVERTER_KEY, "()Lbo/app/x3;", "(Lbo/app/x3;)V", "outboundUser", "getHostAppVersion", "c", "hostAppVersion", "getHostAppSemanticVersionCode", "e", "hostAppSemanticVersionCode", "Lbo/app/k;", "()Lbo/app/k;", "(Lbo/app/k;)V", "customEvents", "k", "sdkAuthSignature", "userId", "Lbo/app/w3;", "()Lbo/app/w3;", "setOutboundRespondWith", "(Lbo/app/w3;)V", "outboundRespondWith", "Ljava/util/EnumSet;", "Lcom/braze/enums/BrazeSdkMetadata;", "Lcom/braze/enums/MetadataTags;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/EnumSet;", "(Ljava/util/EnumSet;)V", "sdkMetadata", "Lorg/json/JSONObject;", "l", "()Lorg/json/JSONObject;", "payload", "", "()Z", "containsNoNewData", "doesSendOptionalData", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public interface z1 extends l2 {
    void a(k0 k0Var);

    void a(k kVar);

    void a(x3 x3Var);

    void a(SdkFlavor sdkFlavor);

    void a(Long l);

    void a(String str);

    void a(EnumSet<BrazeSdkMetadata> enumSet);

    void a(Map<String, String> existingHeaders);

    void b(String str);

    boolean b();

    w3 c();

    void c(String str);

    x3 d();

    void d(String str);

    k e();

    void e(String str);

    k0 f();

    void f(String str);

    void g(String str);

    boolean g();

    EnumSet<BrazeSdkMetadata> i();

    Long j();

    JSONObject l();
}
