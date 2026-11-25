package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.NetworkCaptureConfig;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nwm implements lwm {
    public static final List f = iz4.j("-----BEGIN PUBLIC KEY-----", "-----END PUBLIC KEY-----", "\\r", "\\n", "\\t", ServerSentEventKt.SPACE);
    public final InstrumentedConfig a;
    public final mys b;
    public final NetworkCaptureConfig c;
    public final wrp d;
    public final v2y e;

    public nwm(InstrumentedConfig instrumentedConfig, mys mysVar) {
        instrumentedConfig.getClass();
        this.a = instrumentedConfig;
        this.b = mysVar;
        this.c = instrumentedConfig.getNetworkCapture();
        this.d = new wrp((byte) 0);
        this.e = myh.b(new tck(this, (byte) 22));
    }

    public final String a() {
        String networkBodyCapturePublicKey = this.c.getNetworkBodyCapturePublicKey();
        if (networkBodyCapturePublicKey != null) {
            Iterator it = f.iterator();
            while (it.hasNext()) {
                networkBodyCapturePublicKey = networkBodyCapturePublicKey != null ? new Regex((String) it.next()).replace(networkBodyCapturePublicKey, "") : null;
            }
        }
        return networkBodyCapturePublicKey;
    }

    public final boolean b() {
        return this.a.getEnabledFeatures().isHttpUrlConnectionCaptureEnabled();
    }

    public final boolean c() {
        return this.a.getEnabledFeatures().isRequestContentLengthCaptureEnabled();
    }

    public final boolean d(String str) {
        Object fctVar;
        str.getClass();
        mys mysVar = this.b;
        Set set = mysVar != null ? mysVar.c : null;
        List<String> ignoredRequestPatternList = set != null ? set : this.c.getIgnoredRequestPatternList();
        wrp wrpVar = this.d;
        wrpVar.getClass();
        ignoredRequestPatternList.getClass();
        ConcurrentHashMap concurrentHashMap = wrpVar.a;
        Collection collection = (Collection) concurrentHashMap.get(ignoredRequestPatternList);
        if (collection == null) {
            Set<String> setQ0 = CollectionsKt.Q0(ignoredRequestPatternList);
            ArrayList arrayList = new ArrayList();
            for (String str2 : setQ0) {
                try {
                    ect ectVar = gct.c;
                    fctVar = Pattern.compile(str2);
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                Pattern pattern = (Pattern) fctVar;
                if (pattern != null) {
                    arrayList.add(pattern);
                }
            }
            if (concurrentHashMap.size() < 1000) {
                concurrentHashMap.put(ignoredRequestPatternList, arrayList);
            }
            collection = arrayList;
        }
        Collection collection2 = collection;
        boolean z = false;
        if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (((Pattern) it.next()).matcher(str).find()) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }
}
