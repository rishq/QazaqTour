package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zys {
    public final String a;
    public final vnv b;
    public final to6 c;
    public final io6 d;
    public final io6 e;
    public final dax f;
    public final anc g;
    public final zgj h;
    public final Object i;
    public final LinkedHashMap j;
    public final Object k;
    public et8 l;
    public uys m;
    public final AtomicLong n;

    public zys(String str, vnv vnvVar, to6 to6Var, io6 io6Var, io6 io6Var2, dax daxVar, anc ancVar, zgj zgjVar) {
        vnvVar.getClass();
        daxVar.getClass();
        zgjVar.getClass();
        this.a = str;
        this.b = vnvVar;
        this.c = to6Var;
        this.d = io6Var;
        this.e = io6Var2;
        this.f = daxVar;
        this.g = ancVar;
        this.h = zgjVar;
        this.i = new Object();
        this.j = new LinkedHashMap();
        this.k = new Object();
        this.n = new AtomicLong(0L);
    }

    public static LinkedHashMap c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    public static LinkedHashMap f(String str, Map map) {
        for (String str2 : StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null)) {
            Map map2 = map instanceof Map ? (Map) map : null;
            if (map2 == null || (map = map2.get(str2)) == 0) {
                return null;
            }
        }
        Map map3 = map instanceof Map ? (Map) map : null;
        if (map3 != null) {
            return c(map3);
        }
        return null;
    }

    public static void g(zys zysVar, k92 k92Var, uv2 uv2Var) {
        int size;
        zysVar.getClass();
        wys wysVar = new wys(zysVar, uv2Var);
        synchronized (zysVar.i) {
            try {
                zysVar.a();
                LinkedHashMap linkedHashMap = zysVar.j;
                String str = k92Var.a;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                List list = (List) arrayList;
                list.add(wysVar);
                size = list.size();
            } catch (Throwable th) {
                throw th;
            }
        }
        zysVar.h.debug("Added subscriber for key: " + k92Var.a + ". Total subscribers: " + size);
        ln1.f0(zysVar.c, null, null, new tqg(zysVar, wysVar, k92Var, null, (byte) 23), 3);
    }

    public final void a() {
        Iterator it = this.j.entrySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            int size2 = list.size();
            oz4.A(list, vxr.j);
            size += size2 - list.size();
            if (list.isEmpty()) {
                it.remove();
            }
        }
        if (size > 0) {
            this.h.debug("Cleaned up " + size + " dead references");
        }
    }

    public final Map b() throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMapC;
        synchronized (this.i) {
            a();
            Unit unit = Unit.a;
        }
        String str = xys.a[this.b.ordinal()] == 1 ? "https://sr-client-cfg.eu.amplitude.com" : "https://sr-client-cfg.amplitude.com";
        String strEncode = URLEncoder.encode(this.a, Charsets.UTF_8.name());
        strEncode.getClass();
        g4g g4gVarS = this.g.s(new f4g(u.j(str, "/config/", c.q(strEncode, Marker.ANY_NON_NULL_MARKER, "%20", false), "?config_group=android"), e4g.GET, sjk.e(new Pair("X-Client-Platform", "Android"), new Pair("X-Client-Version", String.valueOf(2)), new Pair("X-Client-Library", "amplitude-kotlin/0.0.1")), null, false, SyslogConstants.LOG_CLOCK));
        int i = g4gVarS.a;
        if (200 > i || i >= 300) {
            if (400 > i || i >= 500) {
                this.h.warn("Failed to fetch remote config: " + g4gVarS.a + ": " + g4gVarS.d);
                return null;
            }
            this.h.error("Client error on fetch remote config: " + g4gVarS.a + ": " + g4gVarS.d);
            return null;
        }
        String str2 = g4gVarS.b;
        zgj zgjVar = this.h;
        if (str2 != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("configs");
                if (jSONObjectOptJSONObject == null) {
                    zgjVar.warn("No 'configs' key found in response");
                    return null;
                }
                if (jSONObjectOptJSONObject.length() == 0) {
                    zgjVar.debug("Server returned empty configs — project may have no blades enabled");
                    aaa aaaVar = aaa.b;
                    aaaVar.getClass();
                    return aaaVar;
                }
                linkedHashMapC = c(p45.g0(jSONObjectOptJSONObject));
                if (linkedHashMapC.isEmpty()) {
                    zgjVar.warn("No valid configs found in response");
                    return null;
                }
                zgjVar.debug("Successfully parsed config blob with " + linkedHashMapC.size() + " top-level keys");
                if (linkedHashMapC != null) {
                    return linkedHashMapC;
                }
            } catch (Exception e) {
                zgjVar.error("Failed to parse configs from response: " + e.getMessage());
                linkedHashMapC = null;
            }
        }
        zgjVar.warn("Response body is null, returning null config map");
        return null;
    }

    public final LinkedHashMap d() {
        zgj zgjVar = this.h;
        try {
            String strC = ((l91) this.f).c(cax.REMOTE_CONFIG);
            if (strC != null && !StringsKt.T(strC)) {
                LinkedHashMap linkedHashMapC = c(p45.g0(new JSONObject(strC)));
                Set setKeySet = linkedHashMapC.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.L((String) it.next(), ".", false)) {
                            zgjVar.debug("Detected old pre-flattened cache format; ignoring stale blob");
                            return null;
                        }
                    }
                }
                zgjVar.debug("Successfully loaded stored config blob with " + linkedHashMapC.size() + " top-level keys");
                return linkedHashMapC;
            }
            zgjVar.debug("No stored config found in storage");
            return null;
        } catch (Exception e) {
            zgjVar.error("Failed to parse all stored configs: " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00a8, please report this as an issue */
    public final Object e(long j, yk6 yk6Var) {
        yys yysVar;
        Object fctVar;
        long j2;
        Map map;
        long j3;
        Object fctVar2;
        Throwable thB;
        if (yk6Var instanceof yys) {
            yysVar = (yys) yk6Var;
            int i = yysVar.m;
            if ((i & Level.ALL_INT) != 0) {
                yysVar.m = i - Level.ALL_INT;
            } else {
                yysVar = new yys(this, yk6Var);
            }
        } else {
            yysVar = new yys(this, yk6Var);
        }
        Object obj = yysVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yysVar.m;
        zgj zgjVar = this.h;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                try {
                    ect ectVar = gct.c;
                    fctVar = b();
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB2 = gct.b(fctVar);
                tys tysVar = tys.a;
                if (thB2 != null) {
                    zgjVar.error("Error fetching remote configs: " + thB2.getMessage());
                    return tysVar;
                }
                Map map2 = (Map) fctVar;
                if (map2 == null) {
                    return tysVar;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    io6 io6Var = this.e;
                    wc1 wc1Var = new wc1((Object) this, (Object) map2, jCurrentTimeMillis, (Continuation) null, (byte) 12);
                    try {
                        yysVar.j = map2;
                        j2 = j;
                        try {
                            yysVar.h = j2;
                            yysVar.i = jCurrentTimeMillis;
                            yysVar.m = 1;
                            if (ln1.K0(io6Var, wc1Var, yysVar) == vo6Var) {
                                return vo6Var;
                            }
                            map = map2;
                            j3 = jCurrentTimeMillis;
                            fctVar2 = Unit.a;
                            ect ectVar3 = gct.c;
                        } catch (Throwable th2) {
                            th = th2;
                            map = map2;
                            j3 = jCurrentTimeMillis;
                            ect ectVar4 = gct.c;
                            fctVar2 = new fct(th);
                            Map map3 = map;
                            long j4 = j3;
                            long j5 = j2;
                            thB = gct.b(fctVar2);
                            if (thB != null) {
                                zgjVar.error("Failed to persist remote configs (delivering anyway): " + thB.getMessage());
                            }
                            return new uys(map3, j4, j5);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j2 = j;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j2 = j;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = yysVar.i;
                long j6 = yysVar.h;
                map = yysVar.j;
                try {
                    hzg.W(obj);
                    j2 = j6;
                    try {
                        fctVar2 = Unit.a;
                        ect ectVar5 = gct.c;
                    } catch (Throwable th5) {
                        th = th5;
                        ect ectVar6 = gct.c;
                        fctVar2 = new fct(th);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    j2 = j6;
                    ect ectVar7 = gct.c;
                    fctVar2 = new fct(th);
                    Map map4 = map;
                    long j7 = j3;
                    long j8 = j2;
                    thB = gct.b(fctVar2);
                    if (thB != null) {
                        zgjVar.error("Failed to persist remote configs (delivering anyway): " + thB.getMessage());
                    }
                    return new uys(map4, j7, j8);
                }
            }
            Map map5 = map;
            long j9 = j3;
            long j10 = j2;
            thB = gct.b(fctVar2);
            if (thB != null) {
                zgjVar.error("Failed to persist remote configs (delivering anyway): " + thB.getMessage());
            }
            return new uys(map5, j9, j10);
        } catch (CancellationException e2) {
            throw e2;
        }
    }
}
