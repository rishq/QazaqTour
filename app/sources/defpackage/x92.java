package defpackage;

import ch.qos.logback.classic.Level;
import java.net.SocketTimeoutException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x92 {
    public final xi2 a;
    public final k930 b;
    public final ofy c;
    public final oil d;

    public x92(xi2 xi2Var, k930 k930Var, ofy ofyVar) {
        ofyVar.getClass();
        this.a = xi2Var;
        this.b = k930Var;
        this.c = ofyVar;
        this.d = uq50.f();
    }

    public final t92 a(si2 si2Var) {
        Throwable th = si2Var.b;
        Integer num = si2Var.a;
        ofy ofyVar = this.c;
        tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Error refreshing token", th, null, null, 24);
        String message = th.getMessage();
        if (message != null ? StringsKt.L(message, "\"error\":\"invalid_grant\"", false) : false) {
            tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Token revoked by server", null, null, null, 28);
            return new r92(th);
        }
        if (!nv5.C(th)) {
            return new q92(num, th);
        }
        tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Token refresh blocked by DataDome", null, null, null, 28);
        return new o92(num, th);
    }

    public final String b() {
        String strZ;
        ct10 ct10VarI = ((m930) this.b.c).i();
        if (ct10VarI == null || (strZ = ct10VarI.Z()) == null) {
            strZ = null;
        }
        if (strZ == null || StringsKt.T(strZ)) {
            strZ = null;
        }
        dpv dpvVar = strZ != null ? new dpv(strZ) : null;
        String str = dpvVar != null ? dpvVar.a : null;
        tfj.i(this.c.a(), "AttemptAuthTokenRefreshUseCase", "refreshToken: ".concat(str == null ? "null" : dpv.a(str)), null, 12);
        if (dpvVar != null) {
            return dpvVar.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0093 A[Catch: all -> 0x0033, Exception -> 0x0037, SocketTimeoutException -> 0x003d, TryCatch #4 {SocketTimeoutException -> 0x003d, Exception -> 0x0037, all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0089, B:40:0x0093, B:41:0x009f, B:43:0x00a3, B:44:0x00aa, B:45:0x00af), top: B:64:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f A[Catch: all -> 0x0033, Exception -> 0x0037, SocketTimeoutException -> 0x003d, TryCatch #4 {SocketTimeoutException -> 0x003d, Exception -> 0x0037, all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0089, B:40:0x0093, B:41:0x009f, B:43:0x00a3, B:44:0x00aa, B:45:0x00af), top: B:64:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[Catch: all -> 0x0033, Exception -> 0x0037, SocketTimeoutException -> 0x003d, TryCatch #4 {SocketTimeoutException -> 0x003d, Exception -> 0x0037, all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0089, B:40:0x0093, B:41:0x009f, B:43:0x00a3, B:44:0x00aa, B:45:0x00af), top: B:64:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa A[Catch: all -> 0x0033, Exception -> 0x0037, SocketTimeoutException -> 0x003d, TryCatch #4 {SocketTimeoutException -> 0x003d, Exception -> 0x0037, all -> 0x0033, blocks: (B:13:0x002f, B:38:0x0089, B:40:0x0093, B:41:0x009f, B:43:0x00a3, B:44:0x00aa, B:45:0x00af), top: B:64:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:50:0x00b8, B:52:0x00cd, B:53:0x00d3, B:55:0x00da, B:27:0x0060, B:29:0x0066, B:34:0x0071), top: B:61:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[Catch: all -> 0x006c, TryCatch #5 {all -> 0x006c, blocks: (B:50:0x00b8, B:52:0x00cd, B:53:0x00d3, B:55:0x00da, B:27:0x0060, B:29:0x0066, B:34:0x0071), top: B:61:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [mil] */
    public final Object c(yk6 yk6Var) throws Throwable {
        w92 w92Var;
        Throwable th;
        ?? r1;
        mil milVar;
        Exception exc;
        SocketTimeoutException socketTimeoutException;
        mil milVar2;
        mil milVar3;
        Object q92Var;
        mil milVar4;
        mil milVar5;
        mil milVar6;
        ui2 ui2Var;
        if (yk6Var instanceof w92) {
            w92Var = (w92) yk6Var;
            int i = w92Var.k;
            if ((i & Level.ALL_INT) != 0) {
                w92Var.k = i - Level.ALL_INT;
            } else {
                w92Var = new w92(this, yk6Var);
            }
        } else {
            w92Var = new w92(this, yk6Var);
        }
        Object obj = w92Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = w92Var.k;
        ofy ofyVar = this.c;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                oil oilVar = this.d;
                w92Var.h = oilVar;
                w92Var.k = 1;
                Object objA = oilVar.a(w92Var);
                milVar = oilVar;
                if (objA != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mil milVar7 = w92Var.h;
                try {
                    hzg.W(obj);
                    milVar2 = milVar7;
                    ui2Var = (ui2) obj;
                    if (Intrinsics.f(ui2Var, ti2.a)) {
                        tfj.i(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Token refreshed", null, 12);
                        q92Var = u92.a;
                        milVar5 = milVar2;
                    } else {
                        if (ui2Var instanceof si2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        q92Var = a((si2) ui2Var);
                        milVar5 = milVar2;
                    }
                } catch (SocketTimeoutException e) {
                    socketTimeoutException = e;
                    milVar6 = milVar7;
                    tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Auth refresh timeout", socketTimeoutException, null, null, 24);
                    q92Var = s92.a;
                    milVar4 = milVar6;
                    milVar5 = milVar4;
                } catch (Exception e2) {
                    exc = e2;
                    milVar3 = milVar7;
                    tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Error refreshing token", exc, null, null, 24);
                    if (nv5.C(exc)) {
                        q92Var = new o92(null, exc);
                        milVar4 = milVar3;
                    } else {
                        q92Var = new q92(null, exc);
                        milVar4 = milVar3;
                    }
                    milVar5 = milVar4;
                } catch (Throwable th2) {
                    th = th2;
                    r1 = milVar7;
                    r1.c(null);
                    throw th;
                }
                milVar5.c(null);
                return q92Var;
            }
            mil milVar8 = w92Var.h;
            hzg.W(obj);
            milVar = milVar8;
            String strB = b();
            if (strB == null) {
                p92 p92Var = p92.a;
                milVar.c(null);
                return p92Var;
            }
            try {
                tfj.i(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Attempting to refresh token", null, 12);
                xi2 xi2Var = this.a;
                w92Var.h = milVar;
                w92Var.k = 2;
                Object objB = xi2Var.b(strB, w92Var);
                if (objB != vo6Var) {
                    milVar2 = milVar;
                    obj = objB;
                    ui2Var = (ui2) obj;
                    if (Intrinsics.f(ui2Var, ti2.a)) {
                        tfj.i(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Token refreshed", null, 12);
                        q92Var = u92.a;
                        milVar5 = milVar2;
                    } else {
                        if (ui2Var instanceof si2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        q92Var = a((si2) ui2Var);
                        milVar5 = milVar2;
                    }
                    milVar5.c(null);
                    return q92Var;
                }
                return vo6Var;
            } catch (SocketTimeoutException e3) {
                socketTimeoutException = e3;
                milVar6 = milVar;
                tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Auth refresh timeout", socketTimeoutException, null, null, 24);
                q92Var = s92.a;
                milVar4 = milVar6;
                milVar5 = milVar4;
            } catch (Exception e4) {
                exc = e4;
                milVar3 = milVar;
                tfj.k(ofyVar.a(), "AttemptAuthTokenRefreshUseCase", "Error refreshing token", exc, null, null, 24);
                if (nv5.C(exc)) {
                    q92Var = new o92(null, exc);
                    milVar4 = milVar3;
                } else {
                    q92Var = new q92(null, exc);
                    milVar4 = milVar3;
                }
                milVar5 = milVar4;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = obj;
        }
    }
}
