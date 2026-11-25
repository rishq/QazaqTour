package io.embrace.android.embracesdk.internal.api.delegate;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import defpackage.blg;
import defpackage.c1g;
import defpackage.c7a;
import defpackage.cal;
import defpackage.d43;
import defpackage.egh;
import defpackage.gk;
import defpackage.jq6;
import defpackage.mut;
import defpackage.nln;
import defpackage.out;
import defpackage.pfy;
import defpackage.s8h;
import defpackage.stg;
import defpackage.t4w;
import defpackage.t7a;
import defpackage.ta20;
import defpackage.tos;
import defpackage.vy2;
import defpackage.x4a;
import defpackage.xxg;
import defpackage.y6a;
import defpackage.ywu;
import defpackage.zbh;
import defpackage.zxg;
import io.embrace.android.embracesdk.internal.ReactNativeInternalInterface;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010/¨\u00060"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/ReactNativeInternalInterfaceImpl;", "La7a;", "Lio/embrace/android/embracesdk/internal/ReactNativeInternalInterface;", "Ly6a;", "embrace", "impl", "Lcal;", "bootstrapper", "Lmut;", "rnBundleIdTracker", "Lc1g;", "hostedSdkVersionInfo", "Lxxg;", "logger", "<init>", "(Ly6a;La7a;Lcal;Lmut;Lc1g;Lxxg;)V", "", "name", ContentType.Message.TYPE, LinkHeader.Parameters.Type, "stacktrace", "", "logUnhandledJsException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "number", "setJavaScriptPatchNumber", "(Ljava/lang/String;)V", "version", "setReactNativeSdkVersion", "setReactNativeVersionNumber", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, RtspHeaders.Values.URL, "setJavaScriptBundleUrl", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "Ly6a;", "La7a;", "Lcal;", "Lmut;", "Lc1g;", "Lxxg;", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReactNativeInternalInterfaceImpl implements a7a, ReactNativeInternalInterface {
    private final cal bootstrapper;
    private final y6a embrace;
    private final c1g hostedSdkVersionInfo;
    private final a7a impl;
    private final xxg logger;
    private final mut rnBundleIdTracker;

    public ReactNativeInternalInterfaceImpl(y6a y6aVar, a7a a7aVar, cal calVar, mut mutVar, c1g c1gVar, xxg xxgVar) {
        y6aVar.getClass();
        a7aVar.getClass();
        calVar.getClass();
        mutVar.getClass();
        c1gVar.getClass();
        xxgVar.getClass();
        this.embrace = y6aVar;
        this.impl = a7aVar;
        this.bootstrapper = calVar;
        this.rnBundleIdTracker = mutVar;
        this.hostedSdkVersionInfo = c1gVar;
        this.logger = xxgVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ywu logUnhandledJsException$lambda$0(String str, String str2, String str3, String str4, ReactNativeInternalInterfaceImpl reactNativeInternalInterfaceImpl, pfy pfyVar) {
        pfyVar.getClass();
        s8h s8hVar = new s8h();
        s8hVar.a = str;
        s8hVar.b = str2;
        s8hVar.c = str3;
        s8hVar.d = str4;
        t7a t7aVarB = ((blg) reactNativeInternalInterfaceImpl.bootstrapper.b).b();
        x4a.d.getClass();
        String str5 = x4a.e;
        egh eghVarH0 = jq6.h0(tos.b(s8h.class));
        t7aVarB.getClass();
        pfyVar.a(str5, ta20.C(c7a.a.c(eghVarH0, s8hVar)), true);
        return new ywu(pfyVar);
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

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void logUnhandledJsException(String name, String message, String type, String stacktrace) {
        name.getClass();
        message.getClass();
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("log JS exception");
            return;
        }
        zbh zbhVar = (zbh) ((stg) this.bootstrapper.d.d().b).b(tos.a.b(zbh.class));
        if (zbhVar != null) {
            zbhVar.m = new gk(name, message, type, stacktrace, this);
        }
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setJavaScriptBundleUrl(Context context, String url) {
        context.getClass();
        url.getClass();
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("set JavaScript bundle URL");
            return;
        }
        out outVar = (out) this.rnBundleIdTracker;
        if (Intrinsics.f(((t4w) outVar.c).e("io.embrace.jsbundle.url"), url)) {
            return;
        }
        ((t4w) outVar.c).b(new nln(url, (byte) 16));
        vy2 vy2Var = outVar.d;
        Future futureSubmit = vy2Var.a.submit(new d43(outVar, url, (byte) 4));
        futureSubmit.getClass();
        outVar.e = futureSubmit;
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setJavaScriptPatchNumber(String number) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("set JavaScript patch number");
        } else {
            if (number == null || number.length() == 0) {
                return;
            }
            this.hostedSdkVersionInfo.setJavaScriptPatchNumber(number);
        }
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setReactNativeSdkVersion(String version) {
        if (this.embrace.j.a()) {
            this.hostedSdkVersionInfo.w(version);
        } else {
            ((zxg) this.logger).b("set React Native SDK version");
        }
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setReactNativeVersionNumber(String version) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("set React Native version number");
        } else {
            if (version == null || version.length() == 0) {
                return;
            }
            this.hostedSdkVersionInfo.n(version);
        }
    }
}
