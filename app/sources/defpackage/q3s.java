package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q3s implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecentReviewsDialogFragment c;

    public /* synthetic */ q3s(RecentReviewsDialogFragment recentReviewsDialogFragment, byte b) {
        this.b = b;
        this.c = recentReviewsDialogFragment;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        RecentReviewsDialogFragment recentReviewsDialogFragment = this.c;
        switch (b) {
            case 0:
                List list = (List) obj;
                x3s x3sVar = (x3s) recentReviewsDialogFragment.u.getValue();
                Context contextRequireContext = recentReviewsDialogFragment.requireContext();
                contextRequireContext.getClass();
                list.getClass();
                y.e("RecentReviewsDialogViewModel", "Submitting reviewList: " + list);
                mr4 mr4VarG = a930.G(x3sVar);
                pi9 pi9Var = pi9.a;
                ln1.f0(mr4VarG, yn8.b, null, new n4l(x3sVar, list, contextRequireContext, null, (byte) 16), 2);
                return Unit.a;
            default:
                List list2 = (List) obj;
                if (!list2.isEmpty()) {
                    List list3 = list2;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new pmt((emt) it.next()));
                    }
                    br20 br20Var = recentReviewsDialogFragment.t;
                    if (br20Var == null) {
                        Intrinsics.l("reviewAdapter");
                        throw null;
                    }
                    br20Var.a(arrayList);
                }
                return Unit.a;
        }
    }
}
