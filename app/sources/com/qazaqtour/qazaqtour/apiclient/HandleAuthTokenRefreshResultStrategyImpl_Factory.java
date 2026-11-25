package com.qazaqtour.qazaqtour.apiclient;

import android.content.Context;
import defpackage.cvp;
import defpackage.dor;
import defpackage.hz0;
import defpackage.nj2;
import defpackage.q9w;
import defpackage.rf2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleAuthTokenRefreshResultStrategyImpl_Factory implements dor {
    private final dor analyticsLoggerProvider;
    private final dor applicationContextProvider;
    private final dor authBackupRepositoryProvider;
    private final dor authSessionStateManagerProvider;
    private final dor loggerProvider;
    private final dor performForceLogoutViaIdentityServiceProvider;
    private final dor performForceLogoutViaMonolithProvider;
    private final dor showAuthenticationProvider;

    private HandleAuthTokenRefreshResultStrategyImpl_Factory(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4, dor dorVar5, dor dorVar6, dor dorVar7, dor dorVar8) {
        this.applicationContextProvider = dorVar;
        this.authBackupRepositoryProvider = dorVar2;
        this.analyticsLoggerProvider = dorVar3;
        this.authSessionStateManagerProvider = dorVar4;
        this.loggerProvider = dorVar5;
        this.performForceLogoutViaMonolithProvider = dorVar6;
        this.performForceLogoutViaIdentityServiceProvider = dorVar7;
        this.showAuthenticationProvider = dorVar8;
    }

    public static HandleAuthTokenRefreshResultStrategyImpl_Factory create(dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4, dor dorVar5, dor dorVar6, dor dorVar7, dor dorVar8) {
        return new HandleAuthTokenRefreshResultStrategyImpl_Factory(dorVar, dorVar2, dorVar3, dorVar4, dorVar5, dorVar6, dorVar7, dorVar8);
    }

    public static HandleAuthTokenRefreshResultStrategyImpl newInstance(Context context, rf2 rf2Var, hz0 hz0Var, nj2 nj2Var, HandleAuthTokenRefreshResultLogger.Impl impl, LogoutContractMonolith logoutContractMonolith, cvp cvpVar, q9w q9wVar) {
        return new HandleAuthTokenRefreshResultStrategyImpl(context, rf2Var, hz0Var, nj2Var, impl, logoutContractMonolith, cvpVar, q9wVar);
    }

    @Override // defpackage.eor
    public HandleAuthTokenRefreshResultStrategyImpl get() {
        return newInstance((Context) this.applicationContextProvider.get(), (rf2) this.authBackupRepositoryProvider.get(), (hz0) this.analyticsLoggerProvider.get(), (nj2) this.authSessionStateManagerProvider.get(), (HandleAuthTokenRefreshResultLogger.Impl) this.loggerProvider.get(), (LogoutContractMonolith) this.performForceLogoutViaMonolithProvider.get(), (cvp) this.performForceLogoutViaIdentityServiceProvider.get(), (q9w) this.showAuthenticationProvider.get());
    }
}
