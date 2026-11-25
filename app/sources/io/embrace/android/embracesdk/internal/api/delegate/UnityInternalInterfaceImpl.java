package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import defpackage.c1g;
import defpackage.hdj;
import defpackage.rr4;
import defpackage.sjk;
import defpackage.sxs;
import defpackage.xxg;
import defpackage.y6a;
import defpackage.zxg;
import io.embrace.android.embracesdk.Severity;
import io.embrace.android.embracesdk.internal.UnityInternalInterface;
import io.ktor.http.ContentType;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J)\u0010\u001b\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010!\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&¨\u0006'"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/UnityInternalInterfaceImpl;", "La7a;", "Lio/embrace/android/embracesdk/internal/UnityInternalInterface;", "Ly6a;", "embrace", "impl", "Lc1g;", "hostedSdkVersionInfo", "Lxxg;", "logger", "<init>", "(Ly6a;La7a;Lc1g;Lxxg;)V", "", "name", ContentType.Message.TYPE, "stacktrace", "Lhdj;", "exceptionType", "", "logUnityException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lhdj;)V", "unityVersion", "buildGuid", "unitySdkVersion", "setUnityMetaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "logUnhandledUnityException", "logHandledUnityException", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "Ly6a;", "La7a;", "Lc1g;", "Lxxg;", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnityInternalInterfaceImpl implements a7a, UnityInternalInterface {
    private final y6a embrace;
    private final c1g hostedSdkVersionInfo;
    private final a7a impl;
    private final xxg logger;

    public UnityInternalInterfaceImpl(y6a y6aVar, a7a a7aVar, c1g c1gVar, xxg xxgVar) {
        y6aVar.getClass();
        a7aVar.getClass();
        c1gVar.getClass();
        xxgVar.getClass();
        this.embrace = y6aVar;
        this.impl = a7aVar;
        this.hostedSdkVersionInfo = c1gVar;
        this.logger = xxgVar;
    }

    private final void logUnityException(String name, String message, String stacktrace, hdj exceptionType) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("log Unity exception");
            return;
        }
        LinkedHashMap linkedHashMapF = sjk.f(new Pair("emb.type", "sys.exception"), new Pair("emb.private.send_mode", "immediate"), new Pair("exception.message", message));
        if (name != null) {
            linkedHashMapF.put("exception.type", name);
        }
        if (stacktrace != null) {
            linkedHashMapF.put("exception.stacktrace", stacktrace);
        }
        if (exceptionType != hdj.NONE) {
            linkedHashMapF.put("emb.exception_handling", exceptionType.getValue());
        }
        this.embrace.logMessage("Unity exception", Severity.ERROR, linkedHashMapF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUnityMetaData$lambda$0(UnityInternalInterfaceImpl unityInternalInterfaceImpl, String str, String str2, String str3) {
        unityInternalInterfaceImpl.hostedSdkVersionInfo.n(str);
        unityInternalInterfaceImpl.hostedSdkVersionInfo.w(str2);
        unityInternalInterfaceImpl.hostedSdkVersionInfo.j(str3);
        return Unit.a;
    }

    @Override // defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        this.impl.addEnvelopeResource(key, value);
    }

    @Override // defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return this.impl.isNetworkSpanForwardingEnabled();
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void logHandledUnityException(String name, String message, String stacktrace) {
        name.getClass();
        message.getClass();
        logUnityException(name, message, stacktrace, hdj.HANDLED);
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void logUnhandledUnityException(String name, String message, String stacktrace) {
        name.getClass();
        message.getClass();
        logUnityException(name, message, stacktrace, hdj.UNHANDLED);
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void setUnityMetaData(String unityVersion, String buildGuid, String unitySdkVersion) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("set Unity metadata");
            return;
        }
        if (unityVersion != null && buildGuid != null) {
            if (unitySdkVersion != null) {
                this.hostedSdkVersionInfo.k(new sxs(this, unityVersion, unitySdkVersion, buildGuid, (byte) 11));
            }
        } else {
            String str = unitySdkVersion == null ? "null or previous than 1.7.5" : unitySdkVersion;
            xxg xxgVar = this.logger;
            StringBuilder sbW = rr4.w("Unity metadata is corrupted or malformed. Unity version is ", unityVersion, ", Unity build id is ", buildGuid, " and Unity SDK version is ");
            sbW.append(str);
            ((zxg) xxgVar).a(null, sbW.toString());
        }
    }
}
