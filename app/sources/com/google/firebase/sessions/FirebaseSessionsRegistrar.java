package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.Cfor;
import defpackage.a3d;
import defpackage.esv;
import defpackage.fsv;
import defpackage.ftr;
import defpackage.gy2;
import defpackage.hzg;
import defpackage.io6;
import defpackage.iz4;
import defpackage.jrv;
import defpackage.ltv;
import defpackage.n030;
import defpackage.n3d;
import defpackage.n4d;
import defpackage.ng5;
import defpackage.orv;
import defpackage.p39;
import defpackage.rbc;
import defpackage.s4d;
import defpackage.sq00;
import defpackage.urv;
import defpackage.wrv;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.yrv;
import defpackage.ze3;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lyf5;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "s4d", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-sessions";
    private static final s4d Companion = new s4d();
    private static final ftr firebaseApp = ftr.a(a3d.class);
    private static final ftr firebaseInstallationsApi = ftr.a(n3d.class);
    private static final ftr backgroundDispatcher = new ftr(gy2.class, io6.class);
    private static final ftr blockingDispatcher = new ftr(ze3.class, io6.class);
    private static final ftr transportFactory = ftr.a(sq00.class);
    private static final ftr sessionsSettings = ftr.a(ltv.class);
    private static final ftr sessionLifecycleServiceBinder = ftr.a(esv.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final n4d getComponents$lambda$0(ng5 ng5Var) {
        Object objC = ng5Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ng5Var.c(sessionsSettings);
        objC2.getClass();
        Object objC3 = ng5Var.c(backgroundDispatcher);
        objC3.getClass();
        Object objC4 = ng5Var.c(sessionLifecycleServiceBinder);
        objC4.getClass();
        return new n4d((a3d) objC, (ltv) objC2, (CoroutineContext) objC3, (esv) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yrv getComponents$lambda$1(ng5 ng5Var) {
        return new yrv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final urv getComponents$lambda$2(ng5 ng5Var) {
        Object objC = ng5Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ng5Var.c(firebaseInstallationsApi);
        objC2.getClass();
        Object objC3 = ng5Var.c(sessionsSettings);
        objC3.getClass();
        Cfor cforB = ng5Var.b(transportFactory);
        cforB.getClass();
        n030 n030Var = new n030(cforB);
        Object objC4 = ng5Var.c(backgroundDispatcher);
        objC4.getClass();
        return new wrv((a3d) objC, (n3d) objC2, (ltv) objC3, n030Var, (CoroutineContext) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ltv getComponents$lambda$3(ng5 ng5Var) {
        Object objC = ng5Var.c(firebaseApp);
        objC.getClass();
        Object objC2 = ng5Var.c(blockingDispatcher);
        objC2.getClass();
        Object objC3 = ng5Var.c(backgroundDispatcher);
        objC3.getClass();
        Object objC4 = ng5Var.c(firebaseInstallationsApi);
        objC4.getClass();
        return new ltv((a3d) objC, (CoroutineContext) objC2, (CoroutineContext) objC3, (n3d) objC4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jrv getComponents$lambda$4(ng5 ng5Var) {
        a3d a3dVar = (a3d) ng5Var.c(firebaseApp);
        a3dVar.a();
        Context context = a3dVar.a;
        context.getClass();
        Object objC = ng5Var.c(backgroundDispatcher);
        objC.getClass();
        return new orv(context, (CoroutineContext) objC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final esv getComponents$lambda$5(ng5 ng5Var) {
        Object objC = ng5Var.c(firebaseApp);
        objC.getClass();
        return new fsv((a3d) objC);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yf5> getComponents() {
        xf5 xf5VarB = yf5.b(n4d.class);
        xf5VarB.a = LIBRARY_NAME;
        ftr ftrVar = firebaseApp;
        xf5VarB.a(p39.b(ftrVar));
        ftr ftrVar2 = sessionsSettings;
        xf5VarB.a(p39.b(ftrVar2));
        ftr ftrVar3 = backgroundDispatcher;
        xf5VarB.a(p39.b(ftrVar3));
        xf5VarB.a(p39.b(sessionLifecycleServiceBinder));
        xf5VarB.f = new rbc((byte) 14);
        xf5VarB.c(2);
        yf5 yf5VarB = xf5VarB.b();
        xf5 xf5VarB2 = yf5.b(yrv.class);
        xf5VarB2.a = "session-generator";
        xf5VarB2.f = new rbc((byte) 15);
        yf5 yf5VarB2 = xf5VarB2.b();
        xf5 xf5VarB3 = yf5.b(urv.class);
        xf5VarB3.a = "session-publisher";
        xf5VarB3.a(new p39(ftrVar, 1, 0));
        ftr ftrVar4 = firebaseInstallationsApi;
        xf5VarB3.a(p39.b(ftrVar4));
        xf5VarB3.a(new p39(ftrVar2, 1, 0));
        xf5VarB3.a(new p39(transportFactory, 1, 1));
        xf5VarB3.a(new p39(ftrVar3, 1, 0));
        xf5VarB3.f = new rbc((byte) 16);
        yf5 yf5VarB3 = xf5VarB3.b();
        xf5 xf5VarB4 = yf5.b(ltv.class);
        xf5VarB4.a = "sessions-settings";
        xf5VarB4.a(new p39(ftrVar, 1, 0));
        xf5VarB4.a(p39.b(blockingDispatcher));
        xf5VarB4.a(new p39(ftrVar3, 1, 0));
        xf5VarB4.a(new p39(ftrVar4, 1, 0));
        xf5VarB4.f = new rbc((byte) 17);
        yf5 yf5VarB4 = xf5VarB4.b();
        xf5 xf5VarB5 = yf5.b(jrv.class);
        xf5VarB5.a = "sessions-datastore";
        xf5VarB5.a(new p39(ftrVar, 1, 0));
        xf5VarB5.a(new p39(ftrVar3, 1, 0));
        xf5VarB5.f = new rbc((byte) 18);
        yf5 yf5VarB5 = xf5VarB5.b();
        xf5 xf5VarB6 = yf5.b(esv.class);
        xf5VarB6.a = "sessions-service-binder";
        xf5VarB6.a(new p39(ftrVar, 1, 0));
        xf5VarB6.f = new rbc((byte) 19);
        return iz4.j(yf5VarB, yf5VarB2, yf5VarB3, yf5VarB4, yf5VarB5, xf5VarB6.b(), hzg.m(LIBRARY_NAME, "2.0.6"));
    }
}
