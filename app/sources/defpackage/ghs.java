package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ghs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingReviewEditBottomSheet c;

    public /* synthetic */ ghs(RecordingReviewEditBottomSheet recordingReviewEditBottomSheet, byte b) {
        this.b = b;
        this.c = recordingReviewEditBottomSheet;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = this.c;
        switch (b) {
            case 0:
                z9w z9wVar = (z9w) obj;
                z9wVar.getClass();
                z9wVar.a(recordingReviewEditBottomSheet);
                return Unit.a;
            case 1:
                b40 b40Var = (b40) obj;
                b40Var.getClass();
                Float f = (Float) recordingReviewEditBottomSheet.c0().f.d();
                b40Var.setRating(f != null ? (int) f.floatValue() : 0);
                String str = (String) recordingReviewEditBottomSheet.c0().g.d();
                if (str == null) {
                    str = "";
                }
                b40Var.setReviewComment(str);
                return b40Var;
            default:
                recordingReviewEditBottomSheet.c0().f.k(Float.valueOf(((Integer) obj).intValue()));
                return Unit.a;
        }
    }
}
