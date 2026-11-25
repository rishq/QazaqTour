package defpackage;

import com.google.gson.Gson;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zz5 {
    public final hm2 a;
    public final hz0 b;
    public final b01 c;
    public final Gson d;

    public zz5(hz0 hz0Var, b01 b01Var, hm2 hm2Var, Gson gson) {
        hz0Var.getClass();
        b01Var.getClass();
        gson.getClass();
        this.a = hm2Var;
        this.b = hz0Var;
        this.c = b01Var;
        this.d = gson;
    }

    public final void a(xz5 xz5Var) {
        ue0 ue0Var;
        jpx.a primaryReason;
        jpx.a primaryReason2;
        jpx.a primaryReason3;
        Integer num = xz5Var.d;
        jpx jpxVar = xz5Var.f;
        Long lValueOf = num != null ? Long.valueOf(num.intValue()) : null;
        oe0 oe0Var = xz5Var.b;
        Integer num2 = xz5Var.c;
        Long lValueOf2 = num2 != null ? Long.valueOf(num2.intValue()) : null;
        wdi wdiVar = xz5Var.a;
        wdiVar.getClass();
        switch (q55.a[wdiVar.ordinal()]) {
            case 1:
                ue0Var = ue0.AcceptRequest;
                break;
            case 2:
                ue0Var = ue0.Block;
                break;
            case 3:
                ue0Var = ue0.DenyRequest;
                break;
            case 4:
                ue0Var = ue0.Dismiss;
                break;
            case 5:
                ue0Var = ue0.RetractRequest;
                break;
            case 6:
                ue0Var = ue0.RequestFollow;
                break;
            case 7:
                ue0Var = ue0.FollowBack;
                break;
            case 8:
                ue0Var = ue0.Unfollow;
                break;
            case 9:
                ue0Var = ue0.Unblock;
                break;
            case 10:
                ue0Var = ue0.RemoveFollower;
                break;
            default:
                k530.a();
                return;
        }
        ue0 ue0Var2 = ue0Var;
        String strValueOf = String.valueOf(this.a.k.p());
        String strValueOf2 = String.valueOf(xz5Var.e);
        this.b.b(new g55("", lValueOf, jpxVar != null ? kpx.toExtraReasonsJsonStrings(jpxVar, this.d) : null, oe0Var, lValueOf2, (jpxVar == null || (primaryReason = jpxVar.getPrimaryReason()) == null) ? null : primaryReason.getLabel(), (jpxVar == null || (primaryReason3 = jpxVar.getPrimaryReason()) == null) ? null : Double.valueOf(primaryReason3.getScore()), (jpxVar == null || (primaryReason2 = jpxVar.getPrimaryReason()) == null) ? null : primaryReason2.getType(), ue0Var2, strValueOf, strValueOf2));
    }
}
