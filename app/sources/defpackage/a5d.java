package defpackage;

import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a5d implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b8v c;

    public /* synthetic */ a5d(b8v b8vVar, byte b) {
        this.b = b;
        this.c = b8vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        b8v b8vVar = this.c;
        pyr pyrVar = (pyr) obj;
        switch (b) {
            case 0:
                dgh[] dghVarArr = FirstPartyReviewsFragment.o;
                if (Intrinsics.f(pyrVar.f, new oyr(0, 0, 0, 0, 0, 31, null))) {
                    b8vVar.v();
                } else {
                    b8vVar.w(pyrVar);
                }
                break;
            default:
                if (Intrinsics.f(pyrVar.f, new oyr(0, 0, 0, 0, 0, 31, null))) {
                    b8vVar.v();
                } else {
                    b8vVar.w(pyrVar);
                }
                break;
        }
        return Unit.a;
    }
}
