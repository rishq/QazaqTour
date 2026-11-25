package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.feature.yearinreview.ui.YearInReviewActivity;
import com.qazaqtour.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v4o implements hd6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ v4o(byte b) {
        this.a = b;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        switch (this.a) {
            case 0:
                q qVarRequireActivity = contentListFragment.requireActivity();
                qVarRequireActivity.getClass();
                gn.j(qVarRequireActivity, null);
                return;
            case 1:
                contentListFragment.k0("");
                contentListFragment.Q = new tu4(contentListFragment, (byte) 17);
                return;
            case 2:
                tu4 tu4Var = contentListFragment.Q;
                if (tu4Var != null) {
                    tu4Var.invoke();
                    return;
                } else {
                    contentListFragment.requireActivity().getOnBackPressedDispatcher().c();
                    return;
                }
            case 3:
                Context context = contentListFragment.getContext();
                if (context != null) {
                    if (contentListFragment.C == null) {
                        Intrinsics.l("activityUtilWrapper");
                        throw null;
                    }
                    int i = StampBookActivity.s;
                    context.startActivity(new Intent(context, (Class<?>) StampBookActivity.class));
                    return;
                }
                return;
            case 4:
                Context context2 = contentListFragment.getContext();
                if (context2 != null) {
                    int i2 = YearInReviewActivity.g;
                    contentListFragment.startActivity(new Intent(context2, (Class<?>) YearInReviewActivity.class));
                    return;
                }
                return;
            case 5:
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/gpx+xml", "application/xml", "text/xml", HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE});
                contentListFragment.Y.a(intent, null);
                return;
            case 6:
                q qVarRequireActivity2 = contentListFragment.requireActivity();
                qVarRequireActivity2.getClass();
                y supportFragmentManager = qVarRequireActivity2.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.K() > 0) {
                    supportFragmentManager.X();
                    return;
                } else {
                    qVarRequireActivity2.finish();
                    return;
                }
            case 7:
                contentListFragment.b();
                return;
            case 8:
                ReportAndBlockPostConfirmationDialogFragment reportAndBlockPostConfirmationDialogFragment = new ReportAndBlockPostConfirmationDialogFragment();
                y parentFragmentManager = contentListFragment.getParentFragmentManager();
                parentFragmentManager.getClass();
                reportAndBlockPostConfirmationDialogFragment.e0(parentFragmentManager, new rc6(contentListFragment, (byte) 5));
                return;
            case 9:
                Uri uri = Uri.parse(contentListFragment.getString(R.string.create_map_support_url));
                o0n o0nVar = new o0n();
                o0nVar.e(true);
                o0nVar.f();
                o0nVar.d(1);
                o0nVar.a().w(contentListFragment.requireContext(), uri);
                return;
            case 10:
                contentListFragment.U(null, contentListFragment.getString(R.string.network_connection_required_title), null);
                return;
            default:
                q activity = contentListFragment.getActivity();
                if (activity != null) {
                    gn.d(activity);
                    return;
                }
                return;
        }
    }
}
