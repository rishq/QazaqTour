package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w5o implements hd6 {
    public final long a;
    public final boolean b;

    public w5o(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        Context context = contentListFragment.getContext();
        if (context != null) {
            if (contentListFragment.C == null) {
                Intrinsics.l("activityUtilWrapper");
                throw null;
            }
            v2y v2yVar = gn.a;
            gn.e(context, bi6.ChallengeUi, String.valueOf(this.a), bpg.ChallengeActivityCard, this.b);
        }
    }
}
