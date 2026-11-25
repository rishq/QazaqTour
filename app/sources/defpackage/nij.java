package defpackage;

import io.embrace.android.embracesdk.Severity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nij implements hij {
    public static final /* synthetic */ dgh[] i = {new lkr(nij.class, "logService", "getLogService()Lio/embrace/android/embracesdk/internal/logs/LogService;", 0), new lkr(nij.class, "attachmentService", "getAttachmentService()Lio/embrace/android/embracesdk/internal/logs/attachments/AttachmentService;", 0), new lkr(nij.class, "logger", "getLogger()Lio/embrace/android/embracesdk/internal/logging/InternalLogger;", 0), new lkr(nij.class, "payloadStore", "getPayloadStore()Lio/embrace/android/embracesdk/internal/session/orchestrator/PayloadStore;", 0), new lkr(nij.class, "serializer", "getSerializer()Lio/embrace/android/embracesdk/internal/serialization/PlatformSerializer;", 0), new lkr(nij.class, "telemetryService", "getTelemetryService()Lio/embrace/android/embracesdk/internal/telemetry/TelemetryService;", 0)};
    public final c9j b;
    public final i550 c;
    public final i550 d;
    public final i550 e;
    public final i550 f;
    public final i550 g;
    public final i550 h;

    public nij(cal calVar, c9j c9jVar) {
        this.b = c9jVar;
        byte b = 27;
        this.c = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 1));
        this.d = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 2));
        this.e = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 3));
        this.f = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 4));
        this.g = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 5));
        this.h = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 6));
    }

    public static void b(nij nijVar, Severity severity, String str, Map map, gw7 gw7Var, k92 k92Var, int i2) {
        if ((i2 & 8) != 0) {
            gw7Var = null;
        }
        if ((i2 & 16) != 0) {
            k92Var = null;
        }
        nijVar.getClass();
        severity.getClass();
        str.getClass();
        map.getClass();
        if (nijVar.b.j("log_message", true)) {
            try {
                ect ectVar = gct.c;
                ifj ifjVar = (ifj) nijVar.c.getValue(nijVar, i[0]);
                if (ifjVar == null) {
                    return;
                }
                nijVar.c(map, gw7Var, k92Var, severity, ifjVar, str);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
    }

    public final void a(k92 k92Var) {
        String str;
        l92 l92VarC = k92Var.c();
        int i2 = l92VarC == null ? -1 : iij.a[l92VarC.ordinal()];
        if (i2 == 1) {
            str = "Supplied attachment exceeds 1Mb limit. This attachment will not be uploaded.";
        } else if (i2 == 2) {
            str = "A maximum of 5 attachments are allowed per session. This attachment will not be uploaded.";
        } else if (i2 != 3) {
            return;
        } else {
            str = "An unknown error occurred while processing the attachment.";
        }
        dgh[] dghVarArr = i;
        g8a g8aVar = (g8a) this.h.getValue(this, dghVarArr[5]);
        if (g8aVar != null) {
            g8aVar.c("attachment", vq1.DROP);
        }
        xxg xxgVar = (xxg) this.e.getValue(this, dghVarArr[2]);
        if (xxgVar != null) {
            ((zxg) xxgVar).a(new RuntimeException(str), str);
        }
    }

    public final void c(Map map, gw7 gw7Var, k92 k92Var, Severity severity, ifj ifjVar, String str) {
        hdj hdjVarL;
        kfj kfjVar;
        Function1 nwhVar;
        String strO;
        String strM;
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (gw7Var == null || (hdjVarL = gw7Var.l()) == null) {
            hdjVarL = hdj.NONE;
        }
        if (gw7Var != null && (name = gw7Var.getName()) != null) {
            linkedHashMap.put("exception.type", name);
        }
        if (gw7Var != null && (strM = gw7Var.m()) != null) {
            linkedHashMap.put("exception.message", strM);
        }
        if (gw7Var != null && (strO = gw7Var.o()) != null) {
            linkedHashMap.put("exception.stacktrace", strO);
        }
        if (hdjVarL != hdj.NONE) {
            linkedHashMap.put("emb.exception_handling", hdjVarL.getValue());
        }
        if (k92Var != null) {
            linkedHashMap.putAll(k92Var.b());
        }
        int i2 = iij.b[severity.ordinal()];
        if (i2 == 1) {
            kfjVar = kfj.INFO;
        } else if (i2 == 2) {
            kfjVar = kfj.WARNING;
        } else {
            if (i2 != 3) {
                k530.a();
                return;
            }
            kfjVar = kfj.ERROR;
        }
        Object obj = linkedHashMap.get("emb.type");
        String str2 = obj instanceof String ? (String) obj : null;
        Object obj2 = linkedHashMap.get("emb.private.send_mode");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = linkedHashMap.get("emb.exception_handling");
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str2 != null) {
            ajv.Companion.getClass();
            ajv ajvVarA = ziv.a(str3);
            List listSplit$default = StringsKt__StringsKt.split$default(str2, new String[]{"."}, false, 0, 6, null);
            nwhVar = listSplit$default.size() == 2 ? new nwh((Object) listSplit$default, (Object) ajvVarA, (byte) 23) : null;
            if (nwhVar == null) {
                nwhVar = jij.b;
            }
        } else if (Intrinsics.f(str4, hdj.UNHANDLED.getValue())) {
            nwhVar = kij.b;
        } else {
            nwhVar = Intrinsics.f(str4, hdj.HANDLED.getValue()) ? lij.b : mij.b;
        }
        ((jfj) ifjVar).a(str, kfjVar, linkedHashMap, nwhVar);
        if (k92Var instanceof i92) {
            i92 i92Var = (i92) k92Var;
            if (i92Var.g()) {
                isa isaVar = new isa(null, null, null, null, new Pair(i92Var.d(), i92Var.f()));
                ltp ltpVar = (ltp) this.f.getValue(this, i[3]);
                if (ltpVar != null) {
                    ltpVar.b(isaVar);
                }
            }
        }
    }

    public final String d(StackTraceElement[] stackTraceElementArr) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            t7a t7aVar = (t7a) this.g.getValue(this, i[4]);
            fctVar = t7aVar != null ? f9j.L(t7aVar, stackTraceElementArr) : null;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (String) (fctVar instanceof fct ? null : fctVar);
    }

    @Override // defpackage.hij
    public final void logMessage(String str, Severity severity, Map map) {
        str.getClass();
        severity.getClass();
        map.getClass();
        b(this, severity, str, map, null, null, 24);
    }
}
