package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailReviewEditBottomSheet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bj00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailReviewEditBottomSheet c;

    public /* synthetic */ bj00(TrailReviewEditBottomSheet trailReviewEditBottomSheet, byte b) {
        this.b = b;
        this.c = trailReviewEditBottomSheet;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        TrailReviewEditBottomSheet trailReviewEditBottomSheet = this.c;
        switch (b) {
            case 0:
                z9w z9wVar = (z9w) obj;
                z9wVar.getClass();
                z9wVar.a(trailReviewEditBottomSheet);
                break;
            case 1:
                fet fetVar = (fet) obj;
                mgl mglVar = trailReviewEditBottomSheet.c0().g;
                String commentOriginal = fetVar.getCommentOriginal();
                String comment = (commentOriginal == null || commentOriginal.length() == 0) ? fetVar.getComment() : fetVar.getCommentOriginal();
                mglVar.k(comment != null ? comment : "");
                trailReviewEditBottomSheet.c0().e = Long.valueOf(fetVar.getTrailId());
                trailReviewEditBottomSheet.c0().f.k(Float.valueOf(fetVar.getRating()));
                break;
            default:
                fet fetVar2 = (fet) obj;
                fetVar2.getClass();
                trailReviewEditBottomSheet.c0().C6(qr0.TrailDetails);
                Float f = (Float) trailReviewEditBottomSheet.c0().f.d();
                fetVar2.setRating(f != null ? (int) f.floatValue() : 0);
                fetVar2.setComment((String) trailReviewEditBottomSheet.c0().g.d());
                fetVar2.setCommentOriginal("");
                if (!hzg.J(Long.valueOf(fetVar2.getAssociatedRecordingRemoteId()))) {
                    fetVar2.setMarkedForSync(true);
                    String strA = hyg.a();
                    i2l metadata = fetVar2.getMetadata();
                    if (metadata != null) {
                        metadata.setUpdatedAt(strA);
                    }
                }
                ijf parentFragment = trailReviewEditBottomSheet.getParentFragment();
                kj00 kj00Var = parentFragment instanceof kj00 ? (kj00) parentFragment : null;
                if (kj00Var != null) {
                    ((TrailDetailsFragment) kj00Var).W0(fetVar2);
                }
                break;
        }
        return Unit.a;
    }
}
