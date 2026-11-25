package com.qazaqtour.qazaqtour.apiclient;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.add;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.ycd;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lycd;", "Ladd;", "collector", "", "collect", "(Ladd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1 implements ycd {
    final /* synthetic */ ycd $this_unsafeTransform$inlined;
    final /* synthetic */ String $url$inlined;

    /* JADX INFO: renamed from: com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    @pf8(c = "com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1", f = "GlideResponseInterceptor.kt", l = {SyslogConstants.LOG_ALERT}, m = "collect", v = 2)
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1.this.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements add {
        final /* synthetic */ add $this_unsafeFlow;
        final /* synthetic */ String $url$inlined;

        /* JADX INFO: renamed from: com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        @pf8(c = "com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1$2", f = "GlideResponseInterceptor.kt", l = {217}, m = "emit", v = 2)
        public static final class AnonymousClass1 extends yk6 {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // defpackage.x23
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Level.ALL_INT;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(add addVar, String str) {
            this.$this_unsafeFlow = addVar;
            this.$url$inlined = str;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.add
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i = anonymousClass1.label;
                if ((i & Level.ALL_INT) != 0) {
                    anonymousClass1.label = i - Level.ALL_INT;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.result;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i2 = anonymousClass1.label;
            if (i2 == 0) {
                hzg.W(obj2);
                add addVar = this.$this_unsafeFlow;
                if (Intrinsics.f(((InterceptedImageResponse) obj).getImageUrl(), this.$url$inlined)) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 1;
                    if (addVar.emit(obj, anonymousClass1) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj2);
            }
            return Unit.a;
        }
    }

    public GlideResponseInterceptor$getResponseForImageUrl$$inlined$filter$1(ycd ycdVar, String str) {
        this.$this_unsafeTransform$inlined = ycdVar;
        this.$url$inlined = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public Object collect(add addVar, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(obj);
            ycd ycdVar = this.$this_unsafeTransform$inlined;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(addVar, this.$url$inlined);
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 1;
            if (ycdVar.collect(anonymousClass2, anonymousClass1) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
