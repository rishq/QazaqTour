package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.reviews.RecentReviewsDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9w {
    public final Long a;
    public final hz0 b;

    public z9w(hz0 hz0Var, Long l) {
        hz0Var.getClass();
        this.a = l;
        this.b = hz0Var;
    }

    public final void a(Fragment fragment) {
        this.b.b(new uln((byte) 21));
        q qVarRequireActivity = fragment.requireActivity();
        qVarRequireActivity.getClass();
        y supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || supportFragmentManager.F("ReviewRecentReviewsDialogFragment") != null) {
            return;
        }
        a aVar = new a(supportFragmentManager);
        Long l = this.a;
        long jLongValue = l != null ? l.longValue() : 0L;
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_TRAIL_REMOTE_ID", jLongValue);
        RecentReviewsDialogFragment recentReviewsDialogFragment = new RecentReviewsDialogFragment();
        recentReviewsDialogFragment.setArguments(bundle);
        aVar.j(0, recentReviewsDialogFragment, "ReviewRecentReviewsDialogFragment", 1);
        aVar.h(true, true);
    }
}
