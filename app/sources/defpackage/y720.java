package defpackage;

import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y720 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ UserStatsV2Fragment c;

    public /* synthetic */ y720(UserStatsV2Fragment userStatsV2Fragment) {
        this.c = userStatsV2Fragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        UserStatsV2Fragment userStatsV2Fragment = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfj.C((v820) userStatsV2Fragment.e.getValue(), wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                userStatsV2Fragment.Content(rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ y720(UserStatsV2Fragment userStatsV2Fragment, int i) {
        this.c = userStatsV2Fragment;
    }
}
