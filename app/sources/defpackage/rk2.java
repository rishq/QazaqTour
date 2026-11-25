package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$AlphaQazaqTour;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Other;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Production;
import com.qazaqtour.greylock.infra.environment.a;
import com.qazaqtour.infra.auth.qazaqtour.usecase.AuthRepositoryUseCase$AuthRequestNotSuccessful;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rk2 extends kj2 {
    public final xga a;
    public final n640 b;

    public rk2(xga xgaVar, n640 n640Var) {
        this.a = xgaVar;
        this.b = n640Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        qk2 qk2Var;
        Object fctVar;
        if (yk6Var instanceof qk2) {
            qk2Var = (qk2) yk6Var;
            int i = qk2Var.k;
            if ((i & Level.ALL_INT) != 0) {
                qk2Var.k = i - Level.ALL_INT;
            } else {
                qk2Var = new qk2(this, yk6Var);
            }
        } else {
            qk2Var = new qk2(this, yk6Var);
        }
        Object objA = qk2Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qk2Var.k;
        Unit unit = null;
        try {
            try {
                if (i2 == 0) {
                    hzg.W(objA);
                    ect ectVar = gct.c;
                    xga xgaVar = this.a;
                    String str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
                    a aVarC = ri1.a.c();
                    if (!Intrinsics.f(aVarC, NetworkEnvironment$AlphaQazaqTour.INSTANCE) && !Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
                        if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
                            str = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
                        } else if (!(aVarC instanceof NetworkEnvironment$Other)) {
                            if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            str = "";
                        }
                    }
                    qk2Var.h = this;
                    qk2Var.k = 1;
                    objA = xgaVar.a(str, qk2Var);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = qk2Var.h;
                    hzg.W(objA);
                }
                fctVar = (lbt) objA;
                ect ectVar2 = gct.c;
            } catch (Throwable th) {
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
            if (!(fctVar instanceof fct)) {
                try {
                    lbt lbtVar = (lbt) fctVar;
                    if (!lbtVar.a.b()) {
                        throw nv5.l(lbtVar);
                    }
                    fctVar = lbtVar.b;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar = new fct(th2);
                }
            }
            if (!(fctVar instanceof fct) && fctVar == null) {
                try {
                    throw new AuthRepositoryUseCase$AuthRequestNotSuccessful();
                } catch (Throwable th3) {
                    ect ectVar5 = gct.c;
                    fctVar = new fct(th3);
                }
            }
            hzg.W(fctVar);
            xga.a aVar = (xga.a) fctVar;
            String accessToken = aVar.getAccessToken();
            Long expiresIn = aVar.getExpiresIn();
            String refreshToken = aVar.getRefreshToken();
            if (accessToken != null && expiresIn != null && refreshToken != null) {
                long jLongValue = expiresIn.longValue();
                this.getClass();
                this.b.Q(jLongValue, accessToken, refreshToken);
                unit = Unit.a;
            }
            if (unit != null) {
                return Unit.a;
            }
            throw new Exception() { // from class: com.qazaqtour.infra.auth.qazaqtour.usecase.AuthTokenExchangeUseCase$ExchangeNotSuccessful
            };
        } catch (Throwable th4) {
            ect ectVar6 = gct.c;
            return new fct(th4);
        }
    }
}
