package defpackage;

import android.content.Intent;
import android.content.res.Resources;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.photo.TrackDetailsPhotoFragment;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareActivity;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.alltrails.ui.util.HackyViewPager;
import com.alltrails.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dbz implements nzn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrackDetailsPhotoFragment c;

    public /* synthetic */ dbz(TrackDetailsPhotoFragment trackDetailsPhotoFragment, byte b) {
        this.b = b;
        this.c = trackDetailsPhotoFragment;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        byte b = this.b;
        TrackDetailsPhotoFragment trackDetailsPhotoFragment = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str != null && trackDetailsPhotoFragment.Y() != null) {
                    trackDetailsPhotoFragment.Y().setTitle(str);
                }
                if (trackDetailsPhotoFragment.Y() != null) {
                    trackDetailsPhotoFragment.Y().setOnClickListener(new edq(this, (byte) 19));
                }
                break;
            case 1:
                if (trackDetailsPhotoFragment.getActivity() != null) {
                    trackDetailsPhotoFragment.getActivity().invalidateOptionsMenu();
                }
                break;
            default:
                lcq lcqVar = (lcq) obj;
                byte b2 = 0;
                if (lcqVar instanceof gcq) {
                    a8k a8kVarI = trackDetailsPhotoFragment.p.i(((HackyViewPager) trackDetailsPhotoFragment.i.c).getCurrentItem());
                    if (a8kVarI == null || a8kVarI.getTrailPhoto() == null) {
                        gow.n(trackDetailsPhotoFragment.getView(), R.string.message_cannot_share_photo, 0).k();
                    } else {
                        final PhotoGalleryActivity photoGalleryActivity = trackDetailsPhotoFragment.v;
                        final long remoteId = trackDetailsPhotoFragment.l.getRemoteId();
                        final long localId = a8kVarI.getLocalId();
                        final boolean booleanExtra = photoGalleryActivity.getIntent().getBooleanExtra("is recording key", false);
                        final long longExtra = photoGalleryActivity.getIntent().getLongExtra("MAP_LOCAL_ID", 0L);
                        photoGalleryActivity.A(new r96() { // from class: s6q
                            @Override // defpackage.r96
                            public final void accept(Object obj2) {
                                Intent intentH;
                                int i = PhotoGalleryActivity.q;
                                PhotoGalleryActivity photoGalleryActivity2 = photoGalleryActivity;
                                photoGalleryActivity2.getClass();
                                boolean z = booleanExtra;
                                long j = remoteId;
                                long j2 = localId;
                                if (z) {
                                    int i2 = RecordingShareActivity.u;
                                    intentH = t2j.U(photoGalleryActivity2, j, longExtra, j2);
                                } else {
                                    int i3 = ShareActivity.I;
                                    intentH = wku.h(photoGalleryActivity2, j, j2);
                                }
                                photoGalleryActivity2.startActivity(intentH);
                            }
                        });
                    }
                    break;
                } else if (!(lcqVar instanceof kcq)) {
                    if (lcqVar instanceof dcq) {
                        long j = ((dcq) lcqVar).a;
                        q activity = trackDetailsPhotoFragment.getActivity();
                        int i = TrailPhotoEditActivity.q;
                        Intent intent = new Intent(activity, (Class<?>) TrailPhotoEditActivity.class);
                        intent.putExtra("MAP_PHOTO_LOCAL_ID", j);
                        trackDetailsPhotoFragment.startActivityForResult(intent, 23423);
                    } else if (lcqVar instanceof jcq) {
                        Resources resources = trackDetailsPhotoFragment.getResources();
                        yuf yufVar = new yuf(this, (byte) 24);
                        resources.getClass();
                        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 501, confirmationDialogFragment);
                        confirmationDialogFragment.g0(resources.getString(R.string.photo_delete_title));
                        confirmationDialogFragment.c0(resources.getString(R.string.photo_delete_confirmation));
                        confirmationDialogFragment.f0(resources.getString(R.string.photo_delete_delete_button));
                        String string = resources.getString(R.string.photo_delete_keep_button);
                        string.getClass();
                        confirmationDialogFragment.d0(string);
                        confirmationDialogFragment.u = new pv8(yufVar, b2);
                        confirmationDialogFragment.b0(trackDetailsPhotoFragment.getChildFragmentManager(), "TrackDetailsPhotoFragment");
                    } else if (lcqVar instanceof fcq) {
                        trackDetailsPhotoFragment.b0();
                    } else if (!(lcqVar instanceof ecq) && (lcqVar instanceof icq)) {
                        icq icqVar = (icq) lcqVar;
                        trackDetailsPhotoFragment.t.b(new xh6(String.valueOf(icqVar.a), ar0.Photo, String.valueOf(icqVar.b), cr0.ThirdPartyProfile));
                        new ReportAndBlockPostConfirmationDialogFragment().e0(trackDetailsPhotoFragment.getParentFragmentManager(), new w1(trackDetailsPhotoFragment, (byte) 21));
                    }
                    break;
                }
                break;
        }
    }
}
