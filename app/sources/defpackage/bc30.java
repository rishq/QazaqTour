package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.feature.yearinreview.ui.YearInReviewActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bc30 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ YearInReviewActivity c;

    public /* synthetic */ bc30(YearInReviewActivity yearInReviewActivity, byte b) {
        this.b = b;
        this.c = yearInReviewActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = YearInReviewActivity.g;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1923990807, wceVar, new bc30(this.c, b2)), wceVar, 3120, 4);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                int i2 = YearInReviewActivity.g;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    YearInReviewActivity yearInReviewActivity = this.c;
                    mxt mxtVar = yearInReviewActivity.f;
                    if (mxtVar == null) {
                        Intrinsics.l("shareUiEffectHandler");
                        throw null;
                    }
                    boolean zJ = wceVar2.j(yearInReviewActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        js10 js10Var = new js10(0, yearInReviewActivity, YearInReviewActivity.class, "finish", "finish()V", 0, (byte) 26);
                        wceVar2.R0(js10Var);
                        objO0 = js10Var;
                    }
                    pgj.z(mxtVar, (Function0) ((dfh) objO0), null, wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
