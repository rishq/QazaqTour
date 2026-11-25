package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ayv extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ShareActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ayv(ShareActivity shareActivity, ShareActivity shareActivity2, byte b) {
        super(shareActivity, null);
        this.d = b;
        this.e = shareActivity2;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        ShareActivity shareActivity = this.e;
        switch (b) {
            case 0:
                h28 h28Var = shareActivity.B;
                if (h28Var == null) {
                    Intrinsics.l("trailShareViewModelFactory");
                    throw null;
                }
                long j = shareActivity.r;
                boolean booleanExtra = shareActivity.getIntent().getBooleanExtra("TRAIL_SHAREABLE_ASSETS_FROM_SCREENSHOT", false);
                k28 k28Var = h28Var.a;
                d28 d28Var = (d28) k28Var.d;
                p28 p28Var = d28Var.c;
                p28 p28Var2 = d28Var.c;
                return new ok00(j, booleanExtra, new dl(p28Var.c.b, (p5w) p28Var.O9.get(), (ti00) p28Var.r5.get(), (ze00) p28Var.f8.get(), p28Var.L(), new vua(), (e89) d28Var.u.get(), new qf4((hgc) p28Var2.r3.get(), (byte) 1), new lbd((hz0) p28Var2.T2.get(), (byte) 2), (io6) p28Var.M2.get()), new lbd((hz0) d28Var.c.T2.get(), (byte) 2), (tfj) k28Var.b.D2.get());
            case 1:
                i28 i28Var = shareActivity.D;
                if (i28Var == null) {
                    Intrinsics.l("stampShareViewModelFactory");
                    throw null;
                }
                Long l = shareActivity.s;
                d28 d28Var2 = (d28) i28Var.a.d;
                e89 e89Var = (e89) d28Var2.u.get();
                p28 p28Var3 = d28Var2.c;
                p28 p28Var4 = d28Var2.c;
                return new t1x(e89Var, new qf4((hgc) p28Var3.r3.get(), (byte) 1), new skd(p28Var4.F1(), p28Var4.m1(), (s9) p28Var4.V2.get(), new l9y((ozq) p28Var4.u3.get(), (byte) 1)), new xib((hz0) p28Var4.T2.get(), (byte) 3), l);
            default:
                j28 j28Var = shareActivity.E;
                if (j28Var == null) {
                    Intrinsics.l("challengeShareViewModelFactory");
                    throw null;
                }
                String str2 = shareActivity.u;
                d28 d28Var3 = (d28) j28Var.a.d;
                return new mf4((e89) d28Var3.u.get(), new qd4((hz0) d28Var3.c.T2.get(), (byte) 0), str2);
        }
    }
}
