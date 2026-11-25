package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class agz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailAddReviewFragment c;

    public /* synthetic */ agz(TrailAddReviewFragment trailAddReviewFragment, byte b) {
        this.b = b;
        this.c = trailAddReviewFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailAddReviewFragment trailAddReviewFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = trailAddReviewFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 1:
                ll20 viewModelStore2 = trailAddReviewFragment.getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            default:
                ll20 viewModelStore3 = trailAddReviewFragment.getViewModelStore();
                viewModelStore3.getClass();
                return viewModelStore3;
        }
    }
}
