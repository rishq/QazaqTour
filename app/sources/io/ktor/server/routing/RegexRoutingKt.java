package io.ktor.server.routing;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.mq9;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.xwt;
import defpackage.y3e;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u001a4\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a<\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\u000b\u001aH\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aH\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001a\\\u0010\u0014\u001a\u00020\u0000\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\u0011\u001a)\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0016¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aH\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u0013\u001aH\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u0013\u001a\\\u0010\u001a\u001a\u00020\u0000\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\u0011\u001a)\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0016¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0018\u001aH\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u0013\u001a\\\u0010\u001c\u001a\u00020\u0000\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012/\b\u0004\u0010\u0011\u001a)\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0016¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0018\u001aH\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u001e\u0010\u0013\u001aH\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012+\u0010\u0011\u001a'\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\fj\u0002`\u0010¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u001f\u0010\u0013\u001a\u001b\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"Lio/ktor/server/routing/Route;", "Lkotlin/text/Regex;", "path", "Lkotlin/Function1;", "", "Lr5c;", "build", xwt.TYPE, "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Lio/ktor/http/HttpMethod;", "method", "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;Lio/ktor/http/HttpMethod;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Lkotlin/Function2;", "Lio/ktor/server/routing/RoutingContext;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/server/routing/RoutingHandler;", "body", "get", "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;Lkotlin/jvm/functions/Function2;)Lio/ktor/server/routing/Route;", "post", "R", "Lkotlin/Function3;", "postTypedPath", "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;Ly3e;)Lio/ktor/server/routing/Route;", "head", "put", "putTypedPath", "patch", "patchTypedPath", "delete", "options", "regex", "createRouteFromRegexPath", "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;)Lio/ktor/server/routing/Route;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RegexRoutingKt {

    /* JADX INFO: renamed from: io.ktor.server.routing.RegexRoutingKt$patch$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RegexRoutingKt$patch$2", f = "RegexRouting.kt", l = {316, 217}, m = "invokeSuspend")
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

    /* JADX INFO: renamed from: io.ktor.server.routing.RegexRoutingKt$post$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RegexRoutingKt$post$2", f = "RegexRouting.kt", l = {316, 114}, m = "invokeSuspend")
    public static final class C04382 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04382(y3e y3eVar, Continuation<? super C04382> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04382 c04382 = new C04382(this.$body, continuation);
            c04382.L$0 = obj;
            return c04382;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04382) create(routingContext, continuation)).invokeSuspend(Unit.a);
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

    /* JADX INFO: renamed from: io.ktor.server.routing.RegexRoutingKt$put$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.server.routing.RegexRoutingKt$put$2", f = "RegexRouting.kt", l = {316, 175}, m = "invokeSuspend")
    public static final class C04392 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ y3e $body;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04392(y3e y3eVar, Continuation<? super C04392> continuation) {
            super(2, continuation);
            this.$body = y3eVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04392 c04392 = new C04392(this.$body, continuation);
            c04392.L$0 = obj;
            return c04392;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
            return ((C04392) create(routingContext, continuation)).invokeSuspend(Unit.a);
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

    private static final Route createRouteFromRegexPath(Route route, Regex regex) {
        return route.createChild(new PathSegmentRegexRouteSelector(regex));
    }

    @KtorDsl
    public static final Route delete(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getDelete(), new mq9(function2, (byte) 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$5(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route get(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getGet(), new mq9(function2, (byte) 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit get$lambda$0(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route head(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getHead(), new mq9(function2, (byte) 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit head$lambda$2(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route options(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getOptions(), new mq9(function2, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit options$lambda$6(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final Route patch(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getPatch(), new mq9(function2, (byte) 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit patch$lambda$4(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route patchTypedPath(Route route, Regex regex, y3e y3eVar) {
        route.getClass();
        regex.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route post(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getPost(), new mq9(function2, (byte) 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit post$lambda$1(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route postTypedPath(Route route, Regex regex, y3e y3eVar) {
        route.getClass();
        regex.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route put(Route route, Regex regex, Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> function2) {
        route.getClass();
        regex.getClass();
        function2.getClass();
        return route(route, regex, HttpMethod.INSTANCE.getPut(), new mq9(function2, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit put$lambda$3(Function2 function2, Route route) {
        route.getClass();
        route.handle(function2);
        return Unit.a;
    }

    @KtorDsl
    public static final <R> Route putTypedPath(Route route, Regex regex, y3e y3eVar) {
        route.getClass();
        regex.getClass();
        y3eVar.getClass();
        Intrinsics.k();
        throw null;
    }

    @KtorDsl
    public static final Route route(Route route, Regex regex, HttpMethod httpMethod, Function1<? super Route, Unit> function1) {
        route.getClass();
        regex.getClass();
        httpMethod.getClass();
        function1.getClass();
        Route routeCreateChild = createRouteFromRegexPath(route, regex).createChild(new HttpMethodRouteSelector(httpMethod));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    @KtorDsl
    public static final Route route(Route route, Regex regex, Function1<? super Route, Unit> function1) {
        route.getClass();
        regex.getClass();
        function1.getClass();
        Route routeCreateRouteFromRegexPath = createRouteFromRegexPath(route, regex);
        function1.invoke(routeCreateRouteFromRegexPath);
        return routeCreateRouteFromRegexPath;
    }
}
