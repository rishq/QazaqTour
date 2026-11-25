package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
import com.alltrails.alltrails.ui.util.HackyViewPager;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f420 implements nzn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserPhotoFragment c;

    public /* synthetic */ f420(UserPhotoFragment userPhotoFragment, byte b) {
        this.b = b;
        this.c = userPhotoFragment;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        ud00 ud00Var;
        byte b = this.b;
        UserPhotoFragment userPhotoFragment = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str != null && userPhotoFragment.Y() != null) {
                    userPhotoFragment.Y().setTitle(str);
                    break;
                }
                break;
            case 1:
                if (userPhotoFragment.getActivity() != null) {
                    userPhotoFragment.getActivity().invalidateOptionsMenu();
                }
                break;
            default:
                lcq lcqVar = (lcq) obj;
                if (!(lcqVar instanceof gcq) && !(lcqVar instanceof kcq)) {
                    if (lcqVar instanceof dcq) {
                        long j = ((dcq) lcqVar).a;
                        q activity = userPhotoFragment.getActivity();
                        int i = TrailPhotoEditActivity.q;
                        Intent intent = new Intent(activity, (Class<?>) TrailPhotoEditActivity.class);
                        intent.putExtra("TRAIL_PHOTO_LOCAL_ID", j);
                        userPhotoFragment.startActivityForResult(intent, 23423);
                        break;
                    } else {
                        byte b2 = 0;
                        byte b3 = 5;
                        if (lcqVar instanceof jcq) {
                            Resources resources = userPhotoFragment.getResources();
                            j3h j3hVar = new j3h(this, (byte) 22);
                            resources.getClass();
                            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                            sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 501, confirmationDialogFragment);
                            confirmationDialogFragment.g0(resources.getString(R.string.photo_delete_title));
                            confirmationDialogFragment.c0(resources.getString(R.string.photo_delete_confirmation));
                            confirmationDialogFragment.f0(resources.getString(R.string.photo_delete_delete_button));
                            String string = resources.getString(R.string.photo_delete_keep_button);
                            string.getClass();
                            confirmationDialogFragment.d0(string);
                            confirmationDialogFragment.u = new pv8(j3hVar, b2);
                            confirmationDialogFragment.b0(userPhotoFragment.getChildFragmentManager(), "UserPhotoFragment");
                            break;
                        } else if (lcqVar instanceof fcq) {
                            userPhotoFragment.b0();
                            break;
                        } else if (!(lcqVar instanceof ecq)) {
                            if (!(lcqVar instanceof hcq)) {
                                if (lcqVar instanceof icq) {
                                    icq icqVar = (icq) lcqVar;
                                    userPhotoFragment.y.b(new xh6(String.valueOf(icqVar.a), ar0.Photo, String.valueOf(icqVar.b), cr0.ThirdPartyProfile));
                                    new ReportAndBlockPostConfirmationDialogFragment().e0(userPhotoFragment.getParentFragmentManager(), new w1(userPhotoFragment, (byte) 21));
                                }
                                break;
                            } else if (userPhotoFragment.r != null && (ud00Var = userPhotoFragment.s) != null) {
                                int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                                ArrayList arrayList = ud00Var.c;
                                pd00 pd00Var = (arrayList == null || arrayList.size() <= 0) ? null : (pd00) arrayList.get(currentItem % arrayList.size());
                                if (pd00Var != null) {
                                    userPhotoFragment.y.b(new vdr(pd00Var.getRemoteId()));
                                    Context contextRequireContext = userPhotoFragment.requireContext();
                                    String slug = userPhotoFragment.r.getSlug();
                                    String referralCode = userPhotoFragment.r.getReferralCode();
                                    contextRequireContext.getClass();
                                    slug.getClass();
                                    Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(contextRequireContext.getString(R.string.base_sharing_url)).appendPath("members").appendPath(slug).appendQueryParameter("utm_campaign", "mobile-android").appendQueryParameter("sh", referralCode);
                                    builderAppendQueryParameter.getClass();
                                    String string2 = builderAppendQueryParameter.build().toString();
                                    string2.getClass();
                                    String string3 = userPhotoFragment.getString(R.string.share_profile_text);
                                    q qVarRequireActivity = userPhotoFragment.requireActivity();
                                    String string4 = userPhotoFragment.getString(R.string.share_photo_via);
                                    tc00 tc00Var = new tc00(userPhotoFragment, (byte) 20);
                                    gc10 gc10Var = new gc10(userPhotoFragment, b3);
                                    qVarRequireActivity.getClass();
                                    d0f.V0(qVarRequireActivity, string4, string3, string2, null, tc00Var, gc10Var, 16);
                                } else {
                                    gow.n(userPhotoFragment.getView(), R.string.message_cannot_share_photo, 0).k();
                                }
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
