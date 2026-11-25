package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.alltrails.greylock.infra.environment.a;
import com.alltrails.infra.auth.alltrails.usecase.AuthRepositoryUseCase$AuthRequestNotSuccessful;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xi2 extends kj2 {
    public final epv a;
    public final n640 b;

    public xi2(epv epvVar, n640 n640Var) {
        this.a = epvVar;
        this.b = n640Var;
    }

    public static si2 c(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        y.a("AuthRefreshUseCase", message);
        return th instanceof AuthRepositoryUseCase$AuthRequestNotSuccessful ? new si2(((AuthRepositoryUseCase$AuthRequestNotSuccessful) th).b, th) : new si2(null, th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(bha.a aVar, yk6 yk6Var) {
        vi2 vi2Var;
        Object fctVar;
        if (yk6Var instanceof vi2) {
            vi2Var = (vi2) yk6Var;
            int i = vi2Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vi2Var.j = i - Level.ALL_INT;
            } else {
                vi2Var = new vi2(this, yk6Var);
            }
        } else {
            vi2Var = new vi2(this, yk6Var);
        }
        Object objK0 = vi2Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vi2Var.j;
        Unit unit = null;
        try {
            if (i2 == 0) {
                hzg.W(objK0);
                ect ectVar = gct.c;
                pi9 pi9Var = pi9.a;
                yn8 yn8Var = yn8.b;
                wi2 wi2Var = new wi2(this, aVar, null);
                vi2Var.j = 1;
                objK0 = ln1.K0(yn8Var, wi2Var, vi2Var);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objK0);
            }
            fctVar = (lbt) objK0;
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
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            return c(thB);
        }
        bha.b bVar = (bha.b) fctVar;
        String strA = bVar.getAccessToken();
        Long lB = bVar.getExpiresIn();
        String strC = bVar.getRefreshToken();
        if (strA != null && lB != null && strC != null) {
            this.b.Q(lB.longValue(), strA, strC);
            unit = Unit.a;
        }
        return unit != null ? ti2.a : c(new gh2());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public final Object b(String str, w92 w92Var) {
        String str2;
        a aVarC = ri1.a.c();
        if (Intrinsics.f(aVarC, NetworkEnvironment$AlphaAlltrails.INSTANCE) || Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
            str2 = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
            str2 = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
        } else if (aVarC instanceof NetworkEnvironment$Other) {
            str2 = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
        } else {
            if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                k530.a();
                return null;
            }
            str2 = "";
        }
        return a(new bha.a(str2, str), w92Var);
    }
}
