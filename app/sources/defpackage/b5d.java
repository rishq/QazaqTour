package defpackage;

import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b5d extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ FirstPartyReviewsFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b5d(FirstPartyReviewsFragment firstPartyReviewsFragment, byte b) {
        super(0);
        this.h = b;
        this.i = firstPartyReviewsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        return this.i;
    }
}
