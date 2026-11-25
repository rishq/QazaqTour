package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.review.AddOrEditReviewBottomSheet;
import com.qazaqtour.invalid.localmunity.localfeed.search.ui.LocalFeedSearchFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.qazaqtour.ui.photo.PhotoGalleryActivity;
import com.qazaqtour.qazaqtour.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.qazaqtour.qazaqtour.ui.sharing.BaseShareFragment;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.FlyoverFragment;
import com.qazaqtour.qazaqtour.ui.util.LocationPromptFragment;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageModalViewFactory;
import com.braze.ui.inappmessage.views.InAppMessageModalView;
import com.facebook.login.DeviceAuthDialog;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class go implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ go(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y supportFragmentManager;
        byte b = this.b;
        byte b2 = 0;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((fo) obj).invoke();
                break;
            case 1:
                ((rt) obj).a.I();
                break;
            case 2:
                yt ytVar = (yt) obj;
                pic picVar = ytVar.f.c;
                woc wocVar = ytVar.e;
                String str = wocVar.c;
                long j = wocVar.d;
                Long l = wocVar.e;
                b55 b55Var = (b55) picVar.a;
                b55Var.getClass();
                z13 z13Var = b55Var.a;
                y supportFragmentManager2 = z13Var.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                if (!z13Var.isFinishing() && !z13Var.isDestroyed() && supportFragmentManager2.F("AddReviewBottomSheet") == null) {
                    a aVar = new a(supportFragmentManager2);
                    qr0 qr0Var = qr0.ActivityDetails;
                    qr0Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("AddReviewBottomSheet.feed_post_remote_id_key", str);
                    bundle.putLong("AddReviewBottomSheet.activity_remote_id_key", j);
                    bundle.putBoolean("AddReviewBottomSheet.activity_owned_by_self_user_key", true);
                    if (l != null) {
                        bundle.putLong("AddReviewBottomSheet.trail_remote_id_key", l.longValue());
                    }
                    bundle.putInt("AddReviewBottomSheet.review_source_key", qr0Var.ordinal());
                    AddOrEditReviewBottomSheet addOrEditReviewBottomSheet = new AddOrEditReviewBottomSheet();
                    addOrEditReviewBottomSheet.setArguments(bundle);
                    aVar.j(0, addOrEditReviewBottomSheet, "AddReviewBottomSheet", 1);
                    aVar.h(true, true);
                    break;
                }
                break;
            case 3:
                BaseShareFragment baseShareFragment = (BaseShareFragment) obj;
                dgh[] dghVarArr = BaseShareFragment.r;
                if (!baseShareFragment.k0()) {
                    baseShareFragment.o0();
                    baseShareFragment.e0().b(new y1w(baseShareFragment.g0()));
                }
                break;
            case 4:
                ((g35) obj).e.invoke();
                break;
            case 5:
                ((lc6) obj).e.c.invoke();
                break;
            case 6:
                ((qc6) obj).e.invoke();
                break;
            case 7:
                pw5 pw5Var = ContentListFragment.i1;
                ((ContentListFragment) obj).g0().G6(fu6.ListName);
                break;
            case 8:
                DefaultInAppMessageModalViewFactory.m82createInAppMessageView$lambda1((DefaultInAppMessageModalViewFactory) obj, view);
                break;
            case 9:
                ((yb8) obj).invoke(view);
                break;
            case 10:
                ((DeviceAuthDialog) obj).e0();
                break;
            case 11:
                ((tw9) obj).d.invoke();
                break;
            case 12:
                ((ErrorDialog) obj).V(false, false);
                break;
            case 13:
                FacebookConnectionFragment facebookConnectionFragment = ((m7c) obj).f.b.a;
                facebookConnectionFragment.b0(R.string.facebook_unlink_confirmation_message, new u7c(facebookConnectionFragment, b2));
                break;
            case 14:
                FacebookConnectionFragment facebookConnectionFragment2 = ((n7c) obj).f.b.a;
                n8c n8cVarA0 = facebookConnectionFragment2.a0();
                zz5 zz5Var = n8cVarA0.e;
                gi0 gi0Var = gi0.DisconnectLoginWithFacebook;
                zz5Var.getClass();
                gi0Var.getClass();
                zz5Var.b.b(new fvv(gi0Var));
                r7c r7cVar = n8cVarA0.i;
                Set set = r7c.a;
                r7cVar.getClass();
                r7c.b(facebookConnectionFragment2, n8cVarA0, r7c.b, r7c.a, null);
                break;
            case 15:
                FacebookConnectionFragment facebookConnectionFragment3 = ((s8c) obj).f.b.a;
                zz5 zz5Var2 = facebookConnectionFragment3.a0().e;
                ye0 ye0Var = ye0.Facebook;
                we0 we0Var = we0.FacebookSettings;
                ye0Var.getClass();
                we0Var.getClass();
                zz5Var2.getClass();
                zz5Var2.b.b(new w55(ye0Var, we0Var));
                facebookConnectionFragment3.a0().C6(facebookConnectionFragment3);
                break;
            case 16:
                zlc zlcVar = (zlc) obj;
                sb60 sb60Var = zlcVar.g;
                zoc zocVar = zlcVar.e;
                long j2 = zocVar.d;
                long j3 = zocVar.e;
                tb60 tb60Var = (tb60) sb60Var.h;
                Fragment fragment = (Fragment) sb60Var.c;
                boolean zR = ((hm2) sb60Var.g).k.r(j3);
                fragment.getClass();
                l8i viewLifecycleOwner = fragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new fd6(j3, zR, 0L, j2, tb60Var, fragment, null), 3);
                zlcVar.j.b(new pc0(Long.valueOf(zocVar.d), zlcVar.i, zlcVar.h, zlcVar.k, of0.List, true));
                break;
            case 17:
                view.getClass();
                evg.U(view, 0, (zpc) obj);
                break;
            case 18:
                ((t0d) obj).f.d.invoke();
                break;
            case 19:
                ((FlyoverFragment) obj).e0(ulz.OnUpPressed);
                break;
            case 20:
                ((jpd) obj).i.invoke();
                break;
            case 21:
                ((bkf) obj).e.f.invoke();
                break;
            case 22:
                InAppMessageModalView.m87resetMessageMargins$lambda0((InAppMessageModalView) obj, view);
                break;
            case 23:
                ((p4j) obj).g.invoke();
                break;
            case 24:
                fv5 fv5Var = LocalFeedSearchFragment.k;
                q activity = ((LocalFeedSearchFragment) obj).getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.X();
                    break;
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                LocationPromptFragment locationPromptFragment = (LocationPromptFragment) obj;
                Context context = locationPromptFragment.getContext();
                Object systemService = context != null ? context.getSystemService("input_method") : null;
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(locationPromptFragment.c0().getWindowToken(), 0);
                }
                locationPromptFragment.U();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                MapDownloadIndicatorView mapDownloadIndicatorView = (MapDownloadIndicatorView) obj;
                pyj pyjVar = mapDownloadIndicatorView.e;
                if (pyjVar != null) {
                    pyjVar.d(mapDownloadIndicatorView.k);
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ouk) obj).f.invoke();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                tcn tcnVar = ((t8n) obj).f;
                tcnVar.c.a.b(new w((byte) 3));
                ((b55) ((lnc) tcnVar.b.c)).e();
                break;
            default:
                v8q v8qVar = (v8q) obj;
                x5q x5qVar = ((w9q) v8qVar.g).a;
                lbq lbqVar = (lbq) v8qVar.f;
                long j4 = lbqVar.d;
                long j5 = lbqVar.a;
                long j6 = lbqVar.b;
                b55 b55Var2 = x5qVar.a;
                String str2 = x5qVar.c.b0().d;
                z13 z13Var2 = b55Var2.a;
                int i = PhotoGalleryActivity.q;
                Intent intent = new Intent(z13Var2, (Class<?>) PhotoGalleryActivity.class);
                intent.putExtra("USER_REMOTE_ID", j4);
                intent.putExtra("USER_UUID", str2);
                intent.putExtra("PHOTO_LOCAL_ID", j5);
                intent.putExtra("PHOTO_REMOTE_ID", j6);
                z13Var2.startActivity(intent);
                break;
        }
    }
}
