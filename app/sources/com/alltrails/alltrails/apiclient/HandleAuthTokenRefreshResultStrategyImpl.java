package com.alltrails.alltrails.apiclient;

import android.content.Context;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.bvp;
import defpackage.cvp;
import defpackage.ghf;
import defpackage.hl2;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.m6t;
import defpackage.nj2;
import defpackage.of2;
import defpackage.pf8;
import defpackage.q9w;
import defpackage.rf2;
import defpackage.vo6;
import defpackage.yk6;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 92\u00020\u0001:\u00019BM\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018Jz\u0010$\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d2\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001d2\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010 0\u001dH\u0096@¢\u0006\u0004\b$\u0010%J\u0018\u0010(\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0081@¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u001a\u0010\r\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\r\u0010.\u0012\u0004\b/\u00100R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00102R%\u00105\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010\u00020\u0002038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/alltrails/alltrails/apiclient/HandleAuthTokenRefreshResultStrategyImpl;", "Lghf;", "Landroid/content/Context;", "applicationContext", "Lrf2;", "authBackupRepository", "Lhz0;", "analyticsLogger", "Lnj2;", "authSessionStateManager", "Lcom/alltrails/alltrails/apiclient/HandleAuthTokenRefreshResultLogger$Impl;", "logger", "Lcom/alltrails/alltrails/apiclient/LogoutContractMonolith;", "performForceLogoutViaMonolith", "Lcvp;", "performForceLogoutViaIdentityService", "Lq9w;", "showAuthentication", "<init>", "(Landroid/content/Context;Lrf2;Lhz0;Lnj2;Lcom/alltrails/alltrails/apiclient/HandleAuthTokenRefreshResultLogger$Impl;Lcom/alltrails/alltrails/apiclient/LogoutContractMonolith;Lcvp;Lq9w;)V", "", "errorCode", "", "logsOut", "(Ljava/lang/Integer;)Z", "Lv92;", "result", "Lm6t;", "requestBuilder", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onSuccess", "onAuthFailure", "onOtherFailure", "execute", "(Lv92;Lm6t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performForcedLogout$app", "(Lm6t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performForcedLogout", "Landroid/content/Context;", "Lrf2;", "Lhz0;", "Lnj2;", "Lcom/alltrails/alltrails/apiclient/HandleAuthTokenRefreshResultLogger$Impl;", "Lcom/alltrails/alltrails/apiclient/LogoutContractMonolith;", "getPerformForceLogoutViaMonolith$annotations", "()V", "Lcvp;", "Lq9w;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", CoreConstants.CONTEXT_SCOPE_VALUE, "Ljava/lang/ref/WeakReference;", "getContext", "()Ljava/lang/ref/WeakReference;", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HandleAuthTokenRefreshResultStrategyImpl implements ghf {
    private static final int HTTP_RESPONSE_401 = 401;
    private static final int HTTP_RESPONSE_403 = 403;
    private static final int HTTP_RESPONSE_422 = 422;
    private final hz0 analyticsLogger;
    private final Context applicationContext;
    private final rf2 authBackupRepository;
    private final nj2 authSessionStateManager;
    private final WeakReference<Context> context;
    private final HandleAuthTokenRefreshResultLogger.Impl logger;
    private final cvp performForceLogoutViaIdentityService;
    private final LogoutContractMonolith performForceLogoutViaMonolith;
    private final q9w showAuthentication;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultStrategyImpl$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @pf8(c = "com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultStrategyImpl", f = "HandleAuthTokenRefreshResultStrategyImpl.kt", l = {173, 182, 189, 193, 197, 200, 204, 208, 215, 219, 226}, m = "execute", v = 2)
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HandleAuthTokenRefreshResultStrategyImpl.this.execute(null, null, null, null, null, this);
        }
    }

    public HandleAuthTokenRefreshResultStrategyImpl(Context context, rf2 rf2Var, hz0 hz0Var, nj2 nj2Var, HandleAuthTokenRefreshResultLogger.Impl impl, LogoutContractMonolith logoutContractMonolith, cvp cvpVar, q9w q9wVar) {
        context.getClass();
        rf2Var.getClass();
        hz0Var.getClass();
        nj2Var.getClass();
        impl.getClass();
        logoutContractMonolith.getClass();
        cvpVar.getClass();
        q9wVar.getClass();
        this.applicationContext = context;
        this.authBackupRepository = rf2Var;
        this.analyticsLogger = hz0Var;
        this.authSessionStateManager = nj2Var;
        this.logger = impl;
        this.performForceLogoutViaMonolith = logoutContractMonolith;
        this.performForceLogoutViaIdentityService = cvpVar;
        this.showAuthentication = q9wVar;
        this.context = new WeakReference<>(context);
    }

    private final boolean logsOut(Integer errorCode) {
        if (errorCode != null && errorCode.intValue() == 401) {
            return true;
        }
        if (errorCode != null && errorCode.intValue() == HTTP_RESPONSE_403) {
            return true;
        }
        return errorCode != null && errorCode.intValue() == HTTP_RESPONSE_422;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0243  */
    /* JADX WARN: Code duplicated, block: B:72:0x026b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0299  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c0  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0184, code lost:
    
        if (r4.a(r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01d1, code lost:
    
        if (performForcedLogout$app(r6, r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0215, code lost:
    
        if (performForcedLogout$app(r6, r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0264, code lost:
    
        if (performForcedLogout$app(r6, r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02ba, code lost:
    
        if (performForcedLogout$app(r6, r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02e0, code lost:
    
        if (r9.invoke(r0) == r1) goto L90;
     */
    @Override // defpackage.ghf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(defpackage.v92 r5, defpackage.m6t r6, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultStrategyImpl.execute(v92, m6t, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final WeakReference<Context> getContext() {
        return this.context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object performForcedLogout$app(m6t m6tVar, Continuation<? super Unit> continuation) {
        HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1 handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1;
        if (continuation instanceof HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1) {
            handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1 = (HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1) continuation;
            int i = handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.label;
            if ((i & Level.ALL_INT) != 0) {
                handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.label = i - Level.ALL_INT;
            } else {
                handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1 = new HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1(this, continuation);
            }
        } else {
            handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1 = new HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1(this, continuation);
        }
        Object obj = handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.label;
        Continuation continuation2 = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            this.performForceLogoutViaMonolith.logout(m6tVar.b());
            cvp cvpVar = this.performForceLogoutViaIdentityService;
            ln1.f0(cvpVar.d, null, null, new bvp(cvpVar, continuation2, b), 3);
            rf2 rf2Var = this.authBackupRepository;
            handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.L$0 = null;
            handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1.label = 1;
            if (rf2Var.c(handleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        ((of2) this.showAuthentication).b(this.applicationContext, hl2.INSTANCE);
        return Unit.a;
    }

    private static /* synthetic */ void getPerformForceLogoutViaMonolith$annotations() {
    }
}
