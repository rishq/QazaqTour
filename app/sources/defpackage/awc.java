package defpackage;

import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.model.filter.conversion.FilterToExploreFiltersKt;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.gauges.GaugeManager;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.forms.FormBuildersKt;
import io.ktor.http.FileContentTypeKt;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class awc implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ awc(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 2;
        switch (this.b) {
            case 0:
                return FileContentTypeKt.extensionsByContentType_delegate$lambda$3$lambda$2((Pair) obj);
            case 1:
                File file = (File) obj;
                file.getClass();
                boolean zExists = file.exists();
                whn whnVar = whn.b;
                return zExists ? new iin(new ve(file, b)).y(whnVar) : whnVar;
            case 2:
                File file2 = (File) obj;
                file2.getClass();
                String absolutePath = file2.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new rfw(absolutePath);
            case 3:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                kiv.a(mivVar);
                return Unit.a;
            case 4:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                kiv.a(mivVar2);
                return Unit.a;
            case 5:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 0, uq50.o0(400, 0, null, 6));
            case 6:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.g(qc1Var2, 1, uq50.o0(400, 0, null, 6));
            case 7:
                return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$5((List) obj);
            case 8:
                return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$8((List) obj);
            case 9:
                return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$9((List) obj);
            case 10:
                return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$10((List) obj);
            case 11:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.n());
            case 12:
                eaz eazVar = (eaz) obj;
                eazVar.getClass();
                z3d.a().getClass();
                return new Trace(eazVar.getId(), ar00.t, new jy9((byte) 29), kp1.a(), GaugeManager.getInstance());
            case 13:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                return Boolean.valueOf(!((Boolean) function0.invoke()).booleanValue());
            case 14:
                shv shvVar = (shv) obj;
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                shvVar.getClass();
                return shvVar.a;
            case 15:
                shv shvVar2 = (shv) obj;
                dgh[] dghVarArr2 = FirstPartyReviewsFragment.o;
                shvVar2.getClass();
                return shvVar2.b;
            case 16:
                y.a("loadDebug", "trigger activated");
                return Unit.a;
            case 17:
                ((d9d) obj).getClass();
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                znd zndVar = (znd) obj;
                zndVar.getClass();
                return zndVar.a;
            case 21:
                znd zndVar2 = (znd) obj;
                zndVar2.getClass();
                return zndVar2.c;
            case 22:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 23:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 24:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "screen"), new cj8("for-you"));
                zi8Var.d(new cj8("for-you"));
                zi8Var.d(gj8.a, new cj8("for-you"));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((String) obj).getClass();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return FormBuildersKt.prepareForm$lambda$6((HttpRequestBuilder) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return FormBuildersKt.submitForm$lambda$1((HttpRequestBuilder) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Pair pair = (Pair) obj;
                pair.getClass();
                return (String) pair.b;
            default:
                ((hw6) obj).getClass();
                return new fxd.a();
        }
    }
}
