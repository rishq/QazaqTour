package io.ktor.server.routing;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.HttpHeaders;
import defpackage.hzg;
import defpackage.iz4;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mq9;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.xwt;
import defpackage.y3e;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.KtorDsl;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a4\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a<\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u000b\u001a4\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\n\u0010\r\u001a<\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a4\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\b\u001a4\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\b\u001a<\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0011\u001a@\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u00152\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a4\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00152\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aH\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b \u0010!\u001a@\u0010 \u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b \u0010\"\u001aH\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b#\u0010!\u001aT\u0010#\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\\\u0010#\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a@\u0010#\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b#\u0010\"\u001aH\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b*\u0010!\u001a@\u0010*\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b*\u0010\"\u001aH\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b+\u0010!\u001a@\u0010+\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b+\u0010\"\u001aT\u0010+\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b,\u0010'\u001a\\\u0010+\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b-\u0010)\u001aH\u0010.\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b.\u0010!\u001a@\u0010.\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b.\u0010\"\u001aT\u0010.\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b/\u0010'\u001a\\\u0010.\u001a\u00020\u0000\"\n\b\u0000\u0010$\u0018\u0001*\u00020\u001e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\f\u001a)\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0%¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b0\u0010)\u001aH\u00101\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b1\u0010!\u001a@\u00101\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b1\u0010\"\u001aH\u00102\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b2\u0010!\u001a@\u00102\u001a\u00020\u0000*\u00020\u00002+\u0010\f\u001a'\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001bj\u0002`\u001f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b2\u0010\"\u001a\u0019\u00103\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b3\u00104\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00065"}, d2 = {"Lio/ktor/server/routing/Route;", "", "path", "Lkotlin/Function1;", "", "Lr5c;", "build", xwt.TYPE, "(Lio/ktor/server/routing/Route;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Lio/ktor/http/HttpMethod;", "method", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Lio/ktor/http/HttpMethod;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "body", "(Lio/ktor/server/routing/Route;Lio/ktor/http/HttpMethod;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "name", "value", "param", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "optionalParam", "header", "", "Lio/ktor/http/ContentType;", "contentTypes", HttpHeaders.ACCEPT, "(Lio/ktor/server/routing/Route;[Lio/ktor/http/ContentType;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "contentType", "(Lio/ktor/server/routing/Route;Lio/ktor/http/ContentType;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Lkotlin/Function2;", "Lio/ktor/server/routing/RoutingContext;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/server/routing/RoutingHandler;", "get", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lio/ktor/server/routing/Route;", "(Lio/ktor/server/routing/Route;Lkotlin/jvm/functions/Function2;)Lio/ktor/server/routing/Route;", "post", "R", "Lkotlin/Function3;", "postTyped", "(Lio/ktor/server/routing/Route;Ly3e;)Lio/ktor/server/routing/Route;", "postTypedPath", "(Lio/ktor/server/routing/Route;Ljava/lang/String;Ly3e;)Lio/ktor/server/routing/Route;", "head", "put", "putTyped", "putTypedPath", "patch", "patchTyped", "patchTypedPath", "delete", "options", "createRouteFromPath", "(Lio/ktor/server/routing/Route;Ljava/lang/String;)Lio/ktor/server/routing/Route;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RoutingBuilderKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RoutingPathSegmentKind.values().length];
            try {
                iArr[RoutingPathSegmentKind.Parameter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingPathSegmentKind.Constant.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$patch$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$patch$3", f = "RoutingBuilder.kt", l = {473, 324}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(y3e y3eVar, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$body, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$patch$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$patch$4", f = "RoutingBuilder.kt", l = {473, 340}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(y3e y3eVar, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$body, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$post$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$post$2", f = "RoutingBuilder.kt", l = {473, 178}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(y3e y3eVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$body, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$post$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$post$3", f = "RoutingBuilder.kt", l = {473, 194}, m = "invokeSuspend")
    public static final class C04403 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04403(y3e y3eVar, Continuation<? super C04403> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04403 c04403 = new C04403(this.$body, continuation);
            c04403.L$0 = obj;
            return c04403;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04403) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$put$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$put$3", f = "RoutingBuilder.kt", l = {473, 269}, m = "invokeSuspend")
    public static final class C04413 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04413(y3e y3eVar, Continuation<? super C04413> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04413 c04413 = new C04413(this.$body, continuation);
            c04413.L$0 = obj;
            return c04413;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04413) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingBuilderKt$put$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RoutingBuilderKt$put$4", f = "RoutingBuilder.kt", l = {473, 285}, m = "invokeSuspend")
    public static final class C04424 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04424(y3e y3eVar, Continuation<? super C04424> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04424 c04424 = new C04424(this.$body, continuation);
            c04424.L$0 = obj;
            return c04424;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04424) create(routingContext, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                ((RoutingContext) this.L$0).getCall();
                Intrinsics.k();
                throw null;
            }
            if (i == 1) {
                RoutingContext routingContext = (RoutingContext) this.L$1;
                y3e y3eVar = (y3e) this.L$0;
                hzg.W(obj);
                if (obj == null) {
                    Intrinsics.k();
                    throw null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (y3eVar.invoke(routingContext, obj, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            ((RoutingContext) this.L$0).getCall();
            Intrinsics.k();
            throw null;
        }
    }

    @KtorDsl
    public static final Route accept(Route route, ContentType[] contentTypeArr, Function1<? super Route, Unit> function1) {
        route.getClass();
        contentTypeArr.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new HttpMultiAcceptRouteSelector(iz4.j(Arrays.copyOf(contentTypeArr, contentTypeArr.length))));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route contentType(Route route, ContentType contentType, Function1<? super Route, Unit> function1) {
        route.getClass();
        contentType.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new ContentTypeHeaderRouteSelector(contentType));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    public static final Route createRouteFromPath(Route route, String str) {
        RouteSelector parameter;
        route.getClass();
        str.getClass();
        List<RoutingPathSegment> parts = RoutingPath.INSTANCE.parse(str).getParts();
        int size = parts.size();
        for (int i = 0; i < size; i++) {
            RoutingPathSegment routingPathSegment = parts.get(i);
            String value = routingPathSegment.getValue();
            int i2 = WhenMappings.$EnumSwitchMapping$0[routingPathSegment.getKind().ordinal()];
            if (i2 == 1) {
                parameter = PathSegmentSelectorBuilder.INSTANCE.parseParameter(value);
            } else {
                if (i2 != 2) {
                    k530.a();
                    return null;
                }
                parameter = PathSegmentSelectorBuilder.INSTANCE.parseConstant(value);
            }
            route = route.createChild(parameter);
        }
        return c.m(str, "/", false) ? route.createChild(TrailingSlashRouteSelector.INSTANCE) : route;
    }

    @KtorDsl
    public static final Route delete(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getDelete(), new mq9(function2, (byte) 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$10(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$11(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route get(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getGet(), new mq9(function2, (byte) 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$1(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route head(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getHead(), new mq9(function2, (byte) 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit head$lambda$4(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit head$lambda$5(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route header(Route route, String str, String str2, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        str2.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new HttpHeaderRouteSelector(str, str2));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route method(Route route, HttpMethod httpMethod, Function1<? super Route, Unit> function1) {
        route.getClass();
        httpMethod.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new HttpMethodRouteSelector(httpMethod));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route optionalParam(Route route, String str, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new OptionalParameterRouteSelector(str));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route options(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getOptions(), new mq9(function2, (byte) 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit options$lambda$12(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit options$lambda$13(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route param(Route route, String str, String str2, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        str2.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new ConstantParameterRouteSelector(str, str2));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route patch(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getPatch(), new mq9(function2, (byte) 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit patch$lambda$8(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit patch$lambda$9(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route patchTyped(Route route, y3e y3eVar) {
        route.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final <R> Route patchTypedPath(Route route, String str, y3e y3eVar) {
        route.getClass();
        str.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route post(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getPost(), new mq9(function2, (byte) 24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit post$lambda$2(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit post$lambda$3(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route postTyped(Route route, y3e y3eVar) {
        route.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final <R> Route postTypedPath(Route route, String str, y3e y3eVar) {
        route.getClass();
        str.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route put(Route route, String str, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        str.getClass();
        function2.getClass();
        return route(route, str, HttpMethod.INSTANCE.getPut(), new mq9(function2, (byte) 21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit put$lambda$6(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit put$lambda$7(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route putTyped(Route route, y3e y3eVar) {
        route.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final <R> Route putTypedPath(Route route, String str, y3e y3eVar) {
        route.getClass();
        str.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route route(Route route, String str, HttpMethod httpMethod, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        httpMethod.getClass();
        function1.getClass();
        Route routeCreateChild = createRouteFromPath(route, str).createChild(new HttpMethodRouteSelector(httpMethod));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route param(Route route, String str, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new ParameterRouteSelector(str));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route delete(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getDelete(), new mq9(function2, (byte) 23));
    }

    @KtorDsl
    public static final Route get(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getGet(), new mq9(function2, (byte) 20));
    }

    @KtorDsl
    public static final Route head(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getHead(), new mq9(function2, (byte) 19));
    }

    @KtorDsl
    public static final Route options(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getOptions(), new mq9(function2, (byte) 17));
    }

    @KtorDsl
    public static final Route patch(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getPatch(), new mq9(function2, (byte) 22));
    }

    @KtorDsl
    public static final Route post(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getPost(), new mq9(function2, (byte) 11));
    }

    @KtorDsl
    public static final Route put(Route route, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        function2.getClass();
        return method(route, HttpMethod.INSTANCE.getPut(), new mq9(function2, HttpConstants.CR));
    }

    @KtorDsl
    public static final Route route(Route route, String str, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        Route routeCreateRouteFromPath = createRouteFromPath(route, str);
        function1.invoke(routeCreateRouteFromPath);
        return routeCreateRouteFromPath;
    }
}
