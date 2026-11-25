package defpackage;

import com.qazaqtour.qazaqtour.R;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u6f implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u6f(boolean z, byte b) {
        this.b = b;
        this.c = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ufx ufxVar;
        byte b = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(z ? R.string.delete : R.string.condition_report_sheet_report_issue);
                    if (z) {
                        mx8 mx8Var = zfx.a;
                        ufxVar = d29.d;
                    } else {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar = l29.d;
                    }
                    vlfVar.I(bpyVar, null, null, ufxVar, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                return Boolean.valueOf(HttpRequestRetryConfig.retryOnException$lambda$3(z, (HttpRetryShouldRetryContext) obj, (HttpRequestBuilder) obj2, (Throwable) obj3));
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    wceVar2.w0();
                } else if (z) {
                    wceVar2.F0(-1230954135);
                    ofj ofjVar = ofj.p;
                    bx8 bx8Var = bx8.F;
                    mx8 mx8Var3 = zfx.a;
                    ofjVar.h(bx8Var, "", null, null, f29.d, wceVar2, 54, 12);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-1230716768);
                    wceVar2.w(false);
                }
                return Unit.a;
        }
    }
}
