package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IsUnauthorizedQazaqTourRequestUseCase;
import com.qazaqtour.qazaqtour.apiclient.LogInvalidAuthSessionAnalyticsToEmbraceUseCase;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a40 implements nvg {
    public final nj2 a;
    public final ofy b;
    public final LogInvalidAuthSessionAnalyticsToEmbraceUseCase c;
    public final IsUnauthorizedQazaqTourRequestUseCase d;
    public final far e;

    public a40(nj2 nj2Var, ofy ofyVar, LogInvalidAuthSessionAnalyticsToEmbraceUseCase logInvalidAuthSessionAnalyticsToEmbraceUseCase, IsUnauthorizedQazaqTourRequestUseCase isUnauthorizedQazaqTourRequestUseCase, far farVar) {
        nj2Var.getClass();
        ofyVar.getClass();
        this.a = nj2Var;
        this.b = ofyVar;
        this.c = logInvalidAuthSessionAnalyticsToEmbraceUseCase;
        this.d = isUnauthorizedQazaqTourRequestUseCase;
        this.e = farVar;
    }

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        mvgVar.getClass();
        n6t n6tVar = ((w1s) mvgVar).e;
        kbt kbtVarA = far.a(this.e, mvgVar, n6tVar);
        if (!Intrinsics.f(CollectionsKt.f0(n6tVar.a.c()), "me")) {
            String strF = kbtVarA.g.f("x-at-token-invalid");
            if (strF == null) {
                strF = null;
            }
            nj2 nj2Var = this.a;
            LogInvalidAuthSessionAnalyticsToEmbraceUseCase logInvalidAuthSessionAnalyticsToEmbraceUseCase = this.c;
            ofy ofyVar = this.b;
            if (strF != null) {
                tfj.i(ofyVar.a(), "QazaqTourInvalidAuthSessionCheckInterceptor", "Received x-at-token-invalid header, signaling invalid session state", null, 12);
                logInvalidAuthSessionAnalyticsToEmbraceUseCase.invoke();
                nj2Var.b(mj2.Invalid);
                return kbtVarA;
            }
            if (this.d.invoke(n6tVar, kbtVarA)) {
                tfj.i(ofyVar.a(), "QazaqTourInvalidAuthSessionCheckInterceptor", "Received unauthorized QazaqTour response, signaling invalid session state", null, 12);
                logInvalidAuthSessionAnalyticsToEmbraceUseCase.invoke();
                nj2Var.b(mj2.Invalid);
            }
        }
        return kbtVarA;
    }
}
