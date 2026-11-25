package com.alltrails.alltrails.apiclient;

import ch.qos.logback.classic.Level;
import defpackage.pf8;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@pf8(c = "com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultStrategyImpl", f = "HandleAuthTokenRefreshResultStrategyImpl.kt", l = {240}, m = "performForcedLogout$app", v = 2)
public final class HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1 extends yk6 {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HandleAuthTokenRefreshResultStrategyImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1(HandleAuthTokenRefreshResultStrategyImpl handleAuthTokenRefreshResultStrategyImpl, Continuation<? super HandleAuthTokenRefreshResultStrategyImpl$performForcedLogout$1> continuation) {
        super(continuation);
        this.this$0 = handleAuthTokenRefreshResultStrategyImpl;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Level.ALL_INT;
        return this.this$0.performForcedLogout$app(null, this);
    }
}
