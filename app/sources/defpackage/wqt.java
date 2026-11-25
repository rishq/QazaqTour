package defpackage;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.trail.reviews.TrailAddReviewActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wqt extends p2e {
    public final long a;
    public final long b;
    public final long c;
    public final pjt d;

    public wqt(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = pjtVar;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        fragment.getClass();
        q qVarRequireActivity = fragment.requireActivity();
        qVarRequireActivity.getClass();
        int i = TrailAddReviewActivity.r;
        pjt pjtVar = this.d;
        pjtVar.getClass();
        Intent intent = new Intent(qVarRequireActivity, (Class<?>) TrailAddReviewActivity.class);
        intent.putExtra("TRAIL_ID", this.a);
        intent.putExtra("TRAIL_REVIEW_LOCAL_ID", this.b);
        intent.putExtra("TRAIL_REVIEW_REMOTE_ID", this.c);
        intent.putExtra("TRAIL_REVIEW_SOURCE_NAME", pjtVar.name());
        qVarRequireActivity.startActivity(intent);
    }
}
