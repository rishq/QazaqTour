package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bgz extends r5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ TrailAddReviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bgz(TrailAddReviewFragment trailAddReviewFragment, TrailAddReviewFragment trailAddReviewFragment2, byte b) {
        super(trailAddReviewFragment, null);
        this.d = b;
        this.e = trailAddReviewFragment2;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        byte b = this.d;
        TrailAddReviewFragment trailAddReviewFragment = this.e;
        switch (b) {
            case 0:
                z18 z18Var = trailAddReviewFragment.i;
                if (z18Var != null) {
                    return z18Var.a(Long.valueOf(trailAddReviewFragment.a0().a));
                }
                Intrinsics.l("reviewRatingViewModelFactory");
                throw null;
            case 1:
                t18 t18Var = trailAddReviewFragment.l;
                if (t18Var != null) {
                    return t18Var.a(Long.valueOf(trailAddReviewFragment.a0().a));
                }
                Intrinsics.l("reviewCommentViewModelFactory");
                throw null;
            default:
                v28 v28Var = trailAddReviewFragment.g;
                if (v28Var == null) {
                    Intrinsics.l("trailReviewFlowViewModelFactory");
                    throw null;
                }
                long j = trailAddReviewFragment.a0().b;
                long j2 = trailAddReviewFragment.a0().c;
                njt njtVar = pjt.Companion;
                String str2 = trailAddReviewFragment.a0().d;
                njtVar.getClass();
                pjt pjtVarA = njt.a(str2);
                pjtVarA.getClass();
                yy3 yy3Var = new yy3();
                yy3Var.b = j;
                yy3Var.c = j2;
                yy3Var.d = pjtVarA;
                aot aotVar = (aot) trailAddReviewFragment.k.getValue();
                kgt kgtVar = (kgt) trailAddReviewFragment.m.getValue();
                iet ietVar = (iet) trailAddReviewFragment.o.getValue();
                mgt mgtVar = (mgt) trailAddReviewFragment.p.getValue();
                long j3 = trailAddReviewFragment.a0().a;
                k28 k28Var = v28Var.a;
                hy7 hy7Var = (hy7) k28Var.d;
                p28 p28Var = k28Var.b;
                eit eitVar = (eit) hy7Var.l.get();
                hm2 hm2Var = (hm2) p28Var.U2.get();
                ast astVar = (ast) p28Var.n6.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                jht jhtVar = (jht) hy7Var.t.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new jj00(yy3Var, aotVar, kgtVar, ietVar, mgtVar, j3, eitVar, hm2Var, astVar, sfkVar, jhtVar, q0bVar, gifVar, (shs) hy7Var.m.get(), (xst) p28Var.tb.get());
        }
    }
}
