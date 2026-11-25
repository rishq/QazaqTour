package com.alltrails.alltrails.apiclient;

import defpackage.ene;
import defpackage.k530;
import defpackage.kbt;
import defpackage.mvg;
import defpackage.nvg;
import defpackage.ua20;
import defpackage.w1s;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/alltrails/alltrails/apiclient/NetworkConstraintAwareTimeoutInterceptor;", "Lnvg;", "Lene;", "constraintTierUseCase", "<init>", "(Lene;)V", "Lmvg;", "chain", "Lkbt;", "intercept", "(Lmvg;)Lkbt;", "Lene;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NetworkConstraintAwareTimeoutInterceptor implements nvg {
    public static final int $stable = 8;
    private final ene constraintTierUseCase;

    public NetworkConstraintAwareTimeoutInterceptor(ene eneVar) {
        eneVar.getClass();
        this.constraintTierUseCase = eneVar;
    }

    @Override // defpackage.nvg
    public kbt intercept(mvg chain) {
        mvg mvgVarA;
        chain.getClass();
        if (this.constraintTierUseCase.a().a()) {
            w1s w1sVar = (w1s) chain;
            TimeUnit timeUnit = TimeUnit.MINUTES;
            timeUnit.getClass();
            if (w1sVar.d != null) {
                k530.f("Timeouts can't be adjusted in a network interceptor");
                return null;
            }
            w1s w1sVarA = w1s.a(w1sVar, 0, null, null, 0, ua20.c("readTimeout", 2L, timeUnit), 0, 47);
            if (w1sVarA.d != null) {
                k530.f("Timeouts can't be adjusted in a network interceptor");
                return null;
            }
            w1s w1sVarA2 = w1s.a(w1sVarA, 0, null, null, 0, 0, ua20.c("writeTimeout", 2L, timeUnit), 31);
            if (w1sVarA2.d != null) {
                k530.f("Timeouts can't be adjusted in a network interceptor");
                return null;
            }
            mvgVarA = w1s.a(w1sVarA2, 0, null, null, ua20.c("connectTimeout", 1L, timeUnit), 0, 0, 55);
        } else {
            mvgVarA = chain;
        }
        w1s w1sVar2 = (w1s) mvgVarA;
        return w1sVar2.b(w1sVar2.e);
    }
}
