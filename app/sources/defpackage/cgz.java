package defpackage;

import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cgz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailAddReviewFragment c;
    public final /* synthetic */ TrailAddReviewFragment d;

    public /* synthetic */ cgz(TrailAddReviewFragment trailAddReviewFragment, TrailAddReviewFragment trailAddReviewFragment2, byte b) {
        this.b = b;
        this.c = trailAddReviewFragment;
        this.d = trailAddReviewFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailAddReviewFragment trailAddReviewFragment = this.d;
        TrailAddReviewFragment trailAddReviewFragment2 = this.c;
        switch (b) {
            case 0:
                return new bgz(trailAddReviewFragment2, trailAddReviewFragment, (byte) 0);
            case 1:
                return new bgz(trailAddReviewFragment2, trailAddReviewFragment, (byte) 1);
            default:
                return new bgz(trailAddReviewFragment2, trailAddReviewFragment, (byte) 2);
        }
    }
}
