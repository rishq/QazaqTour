package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$AlphaQazaqTour;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Other;
import com.qazaqtour.greylock.infra.environment.NetworkEnvironment$Production;
import com.qazaqtour.greylock.infra.environment.a;
import io.ktor.sse.ServerSentEventKt;
import java.time.Instant;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ir1 {
    public final io6 a;
    public final i2h b;
    public final wvh c;
    public final s9 d;
    public final g4y e;
    public final s0o f;
    public final ofy g;
    public final wvh h;
    public final oil i;

    public ir1(io6 io6Var, i2h i2hVar, wvh wvhVar, s9 s9Var, g4y g4yVar, s0o s0oVar, ofy ofyVar, wvh wvhVar2) {
        io6Var.getClass();
        i2hVar.getClass();
        wvhVar.getClass();
        s9Var.getClass();
        g4yVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        wvhVar2.getClass();
        this.a = io6Var;
        this.b = i2hVar;
        this.c = wvhVar;
        this.d = s9Var;
        this.e = g4yVar;
        this.f = s0oVar;
        this.g = ofyVar;
        this.h = wvhVar2;
        this.i = uq50.f();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [mil] */
    /* JADX WARN: Type inference failed for: r1v7, types: [mil] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [mil] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object a(String str, m6t m6tVar, yk6 yk6Var) throws Throwable {
        er1 er1Var;
        mil milVar;
        m6t m6tVar2;
        String str2;
        ?? r4;
        ?? r1;
        apv apvVar;
        ?? r2;
        ?? r9;
        Continuation continuation;
        if (yk6Var instanceof er1) {
            er1Var = (er1) yk6Var;
            int i = er1Var.m;
            if ((i & Level.ALL_INT) != 0) {
                er1Var.m = i - Level.ALL_INT;
            } else {
                er1Var = new er1(this, yk6Var);
            }
        } else {
            er1Var = new er1(this, yk6Var);
        }
        er1 er1Var2 = er1Var;
        Object obj = er1Var2.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = er1Var2.m;
        try {
            try {
                try {
                    if (i2 == 0) {
                        hzg.W(obj);
                        er1Var2.h = str;
                        er1Var2.i = m6tVar;
                        oil oilVar = this.i;
                        er1Var2.j = oilVar;
                        er1Var2.m = 1;
                        if (oilVar.a(er1Var2) != obj2) {
                            milVar = oilVar;
                            m6tVar2 = m6tVar;
                            str2 = str;
                        }
                        return obj2;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        r1 = er1Var2.j;
                        try {
                            hzg.W(obj);
                            continuation = null;
                            r2 = r1;
                            r9 = r2;
                            r4 = continuation;
                            r1 = r9;
                            Unit unit = Unit.a;
                            r1.c(r4);
                            return unit;
                        } catch (Throwable th) {
                            th = th;
                            r4 = 0;
                            r1.c(r4);
                            throw th;
                        }
                    }
                    mil milVar2 = er1Var2.j;
                    m6tVar2 = er1Var2.i;
                    String str3 = er1Var2.h;
                    hzg.W(obj);
                    milVar = milVar2;
                    str2 = str3;
                    Unit unit2 = Unit.a;
                    r1.c(r4);
                    return unit2;
                } catch (Throwable th2) {
                    th = th2;
                    r1.c(r4);
                    throw th;
                }
                ws10 ws10Var = this.d.a.k;
                ws10Var.getClass();
                String strD = ws10Var.d();
                if (strD != null) {
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(ws10Var.e());
                    instantOfEpochSecond.getClass();
                    apvVar = new apv(strD, instantOfEpochSecond);
                    if (StringsKt.T(strD)) {
                        apvVar = null;
                    }
                } else {
                    apvVar = null;
                }
                ofy ofyVar = this.g;
                if (apvVar == null) {
                    tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " No identity service token present - not attempting refresh", null, 12);
                    r4 = 0;
                    r9 = milVar;
                } else {
                    try {
                        Instant instant = apvVar.c;
                        tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " Time to token refresh: " + (instant != null ? Long.valueOf(instant.getEpochSecond() - Instant.now().getEpochSecond()) : null) + "s", null, 12);
                        boolean zIsBefore = instant != null ? instant.isBefore(Instant.ofEpochMilli(wu9.f(((duy) this.e).a()))) : true;
                        try {
                            if (zIsBefore) {
                                tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " Qualifies for refresh", null, 12);
                                if (this.f.isConnected()) {
                                    tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " Proceeding with refresh", null, 12);
                                    er1Var2.h = null;
                                    er1Var2.i = null;
                                    er1Var2.j = milVar;
                                    er1Var2.m = 2;
                                    Continuation continuation2 = null;
                                    Object objK0 = ln1.K0(this.a, new ia(this, str2, m6tVar2, continuation2, (byte) 1), er1Var2);
                                    if (objK0 != obj2) {
                                        objK0 = Unit.a;
                                    }
                                    if (objK0 != obj2) {
                                        r2 = milVar;
                                        continuation = continuation2;
                                        r9 = r2;
                                        r4 = continuation;
                                    }
                                    return obj2;
                                }
                                r4 = 0;
                                tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " Currently offline - no refresh action taken", null, 12);
                                r9 = milVar;
                            } else {
                                r4 = 0;
                                tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", str2 + " Token doesn't require refresh", null, 12);
                                r9 = milVar;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r4 = zIsBefore;
                            r1 = milVar;
                            r1.c(r4);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = 0;
                        r1 = milVar;
                        r1.c(r4);
                        throw th;
                    }
                }
                r1 = r9;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(m6t m6tVar, yk6 yk6Var) {
        fr1 fr1Var;
        String str;
        if (yk6Var instanceof fr1) {
            fr1Var = (fr1) yk6Var;
            int i = fr1Var.k;
            if ((i & Level.ALL_INT) != 0) {
                fr1Var.k = i - Level.ALL_INT;
            } else {
                fr1Var = new fr1(this, yk6Var);
            }
        } else {
            fr1Var = new fr1(this, yk6Var);
        }
        Object obj = fr1Var.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = fr1Var.k;
        s9 s9Var = this.d;
        if (i2 == 0) {
            hzg.W(obj);
            if (!this.b.e) {
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                String strA = ws10Var.a();
                return strA == null ? "" : strA;
            }
            String strJ = d6e.j(wu9.f(((duy) this.e).a()), "ID-", ServerSentEventKt.COLON);
            fr1Var.h = strJ;
            fr1Var.k = 1;
            if (a(strJ, m6tVar, fr1Var) == obj2) {
                return obj2;
            }
            str = strJ;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = fr1Var.h;
            hzg.W(obj);
        }
        return (String) new o1(this, str, (byte) 14).invoke(s9Var.a.k);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(m6t m6tVar, yk6 yk6Var) {
        gr1 gr1Var;
        String str;
        m6t m6tVar2;
        String str2;
        if (yk6Var instanceof gr1) {
            gr1Var = (gr1) yk6Var;
            int i = gr1Var.m;
            if ((i & Level.ALL_INT) != 0) {
                gr1Var.m = i - Level.ALL_INT;
            } else {
                gr1Var = new gr1(this, yk6Var);
            }
        } else {
            gr1Var = new gr1(this, yk6Var);
        }
        Object objB = gr1Var.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = gr1Var.m;
        if (i2 == 0) {
            hzg.W(objB);
            s9 s9Var = this.d;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            if (!ws10Var.t()) {
                return m6tVar;
            }
            a aVarC = ri1.a.c();
            if (Intrinsics.f(aVarC, NetworkEnvironment$AlphaQazaqTour.INSTANCE) || Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
                str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
            } else if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
                str = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
            } else if (aVarC instanceof NetworkEnvironment$Other) {
                str = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
            } else {
                if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                    k530.a();
                    return null;
                }
                str = "";
            }
            m6tVar.a("X-AT-CLIENT-ID", str);
            m6tVar.c.o("X-AT-AUTH-TOKEN");
            gr1Var.h = m6tVar;
            gr1Var.i = "X-AT-AUTH-TOKEN";
            gr1Var.j = m6tVar;
            gr1Var.m = 1;
            objB = b(m6tVar, gr1Var);
            if (objB == obj) {
                return obj;
            }
            m6tVar2 = m6tVar;
            str2 = "X-AT-AUTH-TOKEN";
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m6tVar = gr1Var.j;
            str2 = gr1Var.i;
            m6tVar2 = gr1Var.h;
            hzg.W(objB);
        }
        m6tVar.a(str2, (String) objB);
        return m6tVar2;
    }
}
