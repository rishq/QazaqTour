package com.alltrails.alltrails.apiclient;

import defpackage.add;
import defpackage.cn1;
import defpackage.hzg;
import defpackage.k530;
import defpackage.kbt;
import defpackage.lwx;
import defpackage.m4w;
import defpackage.mvg;
import defpackage.n6t;
import defpackage.nvg;
import defpackage.pf8;
import defpackage.rhl;
import defpackage.vo6;
import defpackage.w1s;
import defpackage.w8b;
import defpackage.xdd;
import defpackage.y3e;
import defpackage.ycd;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/alltrails/alltrails/apiclient/GlideResponseInterceptor;", "Lnvg;", "<init>", "()V", "", RtspHeaders.Values.URL, "Lycd;", "Lkbt;", "getResponseForImageUrl", "(Ljava/lang/String;)Lycd;", "Lmvg;", "chain", "intercept", "(Lmvg;)Lkbt;", "", "Lrhl;", "Lcom/alltrails/alltrails/apiclient/InterceptedImageResponse;", "imageInterceptFlows", "Ljava/util/Map;", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlideResponseInterceptor implements nvg {
    public static final long IMAGE_LOAD_TIMEOUT_MILLIS = 10000;
    public static final String TAG = "GlideResponseInterceptor";
    private final Map<String, rhl> imageInterceptFlows = new LinkedHashMap();

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.GlideResponseInterceptor$getResponseForImageUrl$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ladd;", "Lkbt;", "", "it", "", "<anonymous>", "(Ladd;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 4, 0})
    @pf8(c = "com.alltrails.alltrails.apiclient.GlideResponseInterceptor$getResponseForImageUrl$3", f = "GlideResponseInterceptor.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class AnonymousClass3 extends lwx implements y3e {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$url = str;
        }

        @Override // defpackage.y3e
        public final Object invoke(add addVar, Throwable th, Continuation<? super Unit> continuation) {
            return GlideResponseInterceptor.this.new AnonymousClass3(this.$url, continuation).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            GlideResponseInterceptor.this.imageInterceptFlows.remove(this.$url);
            return Unit.a;
        }
    }

    public final ycd getResponseForImageUrl(String url) {
        url.getClass();
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.imageInterceptFlows.put(url, m4wVarC);
        return new xdd(new GlideResponseInterceptor$getResponseForImageUrl$$inlined$map$1(new w8b(new GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1(m4wVarC, url), (byte) 1)), new AnonymousClass3(url, null), (byte) 0);
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        chain.getClass();
        w1s w1sVar = (w1s) chain;
        n6t n6tVar = w1sVar.e;
        String str = n6tVar.a.i;
        kbt kbtVarB = w1sVar.b(n6tVar);
        rhl rhlVar = this.imageInterceptFlows.get(str);
        if (rhlVar != null) {
            rhlVar.a(new InterceptedImageResponse(str, kbtVarB));
        }
        return kbtVarB;
    }
}
