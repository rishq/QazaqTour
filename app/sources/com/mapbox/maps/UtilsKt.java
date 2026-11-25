package com.mapbox.maps;

import android.content.Context;
import android.util.TypedValue;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.logger.LogPriority;
import defpackage.boj;
import defpackage.d74;
import defpackage.ea20;
import defpackage.hzg;
import defpackage.io6;
import defpackage.isi;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.ozg;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yk6;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a>\u0010\u0006\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aW\u0010\u000e\u001a\u00028\u0002\"\u0006\b\u0000\u0010\b\u0018\u0001\"\u0006\b\u0001\u0010\t\u0018\u0001\"\u0016\b\u0002\u0010\u0000\u0018\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u001a\b\u0004\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0003H\u0080Hø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0010*\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a]\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a{\u0010#\u001a\u00020!\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u00002\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\u001a2\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00032\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020!0\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"T", "R", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function1;", "Lr5c;", "method", "call", "(Ljava/lang/ref/WeakReference;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "E", "V", "Lcom/mapbox/bindgen/Expected;", "Lkotlin/coroutines/Continuation;", "Lcom/mapbox/common/Cancelable;", "block", "suspendMapboxCancellableCoroutine", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "toDP", "(Ljava/lang/Number;Landroid/content/Context;)Ljava/lang/Number;", "", "timeoutMs", "fallback", "", "logTag", "Lio6;", "dispatcher", "", "operation", "safeSystemCall", "(JLjava/lang/Object;Ljava/lang/String;Lio6;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mainDispatcher", "", "onResult", "safeSystemCallWithCallback", "(JLjava/lang/Object;Ljava/lang/String;Lio6;Lio6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maps-sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @pf8(c = "com.mapbox.maps.UtilsKt", f = "Utils.kt", l = {63}, m = "safeSystemCall")
    public static final class AnonymousClass1<T> extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return UtilsKt.safeSystemCall(0L, null, null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lto6;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @pf8(c = "com.mapbox.maps.UtilsKt$safeSystemCall$2", f = "Utils.kt", l = {64}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends lwx implements Function2<to6, Continuation<? super T>, Object> {
        final /* synthetic */ io6 $dispatcher;
        final /* synthetic */ Function1<Continuation<? super T>, Object> $operation;
        int label;

        /* JADX INFO: renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lto6;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @pf8(c = "com.mapbox.maps.UtilsKt$safeSystemCall$2$1", f = "Utils.kt", l = {65}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super T>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $operation;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$operation = function1;
            }

            @Override // defpackage.x23
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$operation, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(to6 to6Var, Continuation<? super T> continuation) {
                return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // defpackage.x23
            public final Object invokeSuspend(Object obj) {
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$operation;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == vo6Var ? vo6Var : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(io6 io6Var, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dispatcher = io6Var;
            this.$operation = function1;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$dispatcher, this.$operation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            io6 io6Var = this.$dispatcher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$operation, null);
            this.label = 1;
            Object objK0 = ln1.K0(io6Var, anonymousClass1, this);
            return objK0 == vo6Var ? vo6Var : objK0;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @pf8(c = "com.mapbox.maps.UtilsKt", f = "Utils.kt", l = {98, LogPriority.NONE}, m = "safeSystemCallWithCallback")
    public static final class C03121<T> extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C03121(Continuation<? super C03121> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return UtilsKt.safeSystemCallWithCallback(0L, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {1, 7, 1})
    @pf8(c = "com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2", f = "Utils.kt", l = {}, m = "invokeSuspend")
    public static final class C03132 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Unit> $onResult;
        final /* synthetic */ T $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C03132(Function1<? super T, Unit> function1, T t, Continuation<? super C03132> continuation) {
            super(2, continuation);
            this.$onResult = function1;
            this.$result = t;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03132(this.$onResult, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C03132) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            this.$onResult.invoke(this.$result);
            return Unit.a;
        }
    }

    public static final <T, R> R call(WeakReference<T> weakReference, Function1<? super T, ? extends R> function1) {
        weakReference.getClass();
        function1.getClass();
        T t = weakReference.get();
        if (t != null) {
            return (R) function1.invoke(t);
        }
        ea20.q();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final <T> Object safeSystemCall(long j, T t, String str, io6 io6Var, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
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
        Object objZ = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                hzg.W(objZ);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(io6Var, function1, null);
                anonymousClass1.L$0 = t;
                anonymousClass1.L$1 = str;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                objZ = isi.Z(j, anonymousClass2, anonymousClass1);
                if (objZ == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = anonymousClass1.J$0;
                str = (String) anonymousClass1.L$1;
                t = (T) anonymousClass1.L$0;
                hzg.W(objZ);
            }
            if (objZ != null) {
                return objZ;
            }
            MapboxLogger.logW(str, "System call timed out after " + j + "ms, using fallback");
            return t;
        } catch (Exception e) {
            MapboxLogger.logE(str, "System call failed: " + e.getMessage() + ", using fallback");
            return t;
        }
    }

    public static Object safeSystemCall$default(long j, Object obj, String str, io6 io6Var, Function1 function1, Continuation continuation, int i, Object obj2) {
        if ((i & 1) != 0) {
            j = 5000;
        }
        if ((i & 4) != 0) {
            str = "SystemCall";
        }
        if ((i & 8) != 0) {
            io6Var = pi9.b;
        }
        return safeSystemCall(j, obj, str, io6Var, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (defpackage.ln1.K0(r13, r14, r8) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object safeSystemCallWithCallback(long r12, T r14, java.lang.String r15, defpackage.io6 r16, defpackage.io6 r17, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r18, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            r0 = r20
            boolean r1 = r0 instanceof com.mapbox.maps.UtilsKt.C03121
            if (r1 == 0) goto L16
            r1 = r0
            com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$1 r1 = (com.mapbox.maps.UtilsKt.C03121) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r8 = r1
            goto L1c
        L16:
            com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$1 r1 = new com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r8.label
            r9 = 2
            r3 = 1
            r10 = 0
            if (r2 == 0) goto L41
            if (r2 == r3) goto L35
            if (r2 != r9) goto L2f
            defpackage.hzg.W(r0)
            goto L71
        L2f:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r10
        L35:
            java.lang.Object r12 = r8.L$1
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            java.lang.Object r13 = r8.L$0
            io6 r13 = (defpackage.io6) r13
            defpackage.hzg.W(r0)
            goto L5f
        L41:
            defpackage.hzg.W(r0)
            r0 = r17
            r8.L$0 = r0
            r11 = r19
            r8.L$1 = r11
            r8.label = r3
            r2 = r12
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r18
            java.lang.Object r12 = safeSystemCall(r2, r4, r5, r6, r7, r8)
            if (r12 != r1) goto L5c
            goto L70
        L5c:
            r13 = r0
            r0 = r12
            r12 = r11
        L5f:
            com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2 r14 = new com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2
            r14.<init>(r12, r0, r10)
            r8.L$0 = r10
            r8.L$1 = r10
            r8.label = r9
            java.lang.Object r12 = defpackage.ln1.K0(r13, r14, r8)
            if (r12 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mapbox.maps.UtilsKt.safeSystemCallWithCallback(long, java.lang.Object, java.lang.String, io6, io6, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object safeSystemCallWithCallback$default(long j, Object obj, String str, io6 io6Var, io6 io6Var2, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj2) {
        if ((i & 1) != 0) {
            j = 5000;
        }
        if ((i & 4) != 0) {
            str = "SystemCall";
        }
        if ((i & 8) != 0) {
            io6Var = pi9.b;
        }
        if ((i & 16) != 0) {
            pi9 pi9Var = pi9.a;
            io6Var2 = boj.a;
        }
        return safeSystemCallWithCallback(j, obj, str, io6Var, io6Var2, function1, function2, continuation);
    }

    public static final <E, V, T extends Expected<E, V>> Object suspendMapboxCancellableCoroutine(Function1<? super Continuation<? super T>, ? extends Cancelable> function1, Continuation<? super T> continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new UtilsKt$suspendMapboxCancellableCoroutine$2$1((Cancelable) function1.invoke(d74Var)));
        Unit unit = Unit.a;
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final <T extends Number> T toDP(T t, Context context) {
        t.getClass();
        context.getClass();
        return Float.valueOf(TypedValue.applyDimension(1, t.floatValue(), context.getResources().getDisplayMetrics()));
    }
}
