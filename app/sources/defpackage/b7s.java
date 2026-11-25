package defpackage;

import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.photo.TrackDetailsPhotoFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditActivity;
import com.qazaqtour.qazaqtour.ui.util.HackyViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b7s implements r96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b7s(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) throws Exception {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((bz0) obj2).invoke(obj);
                break;
            case 1:
                int i = RecordingDetailActivity.B1;
                ((jtr) obj2).invoke(obj);
                break;
            case 2:
                int i2 = RecordingEditActivity.A;
                ((jfs) obj2).invoke(obj);
                break;
            case 3:
                int i3 = RecordingEditActivity.A;
                ((f9s) obj2).invoke(obj);
                break;
            case 4:
                ((jtr) obj2).invoke(obj);
                break;
            case 5:
                ((jhs) obj2).invoke(obj);
                break;
            case 6:
                ((xhs) obj2).invoke(obj);
                break;
            case 7:
                ((xhs) obj2).invoke(obj);
                break;
            case 8:
                ((ais) obj2).invoke(obj);
                break;
            case 9:
                ((xhs) obj2).invoke(obj);
                break;
            case 10:
                ((xhs) obj2).invoke(obj);
                break;
            case 11:
                ((xhs) obj2).invoke(obj);
                break;
            case 12:
                ((ais) obj2).invoke(obj);
                break;
            case 13:
                ((ucr) obj2).invoke(obj);
                break;
            case 14:
                ((jqt) obj2).invoke(obj);
                break;
            case 15:
                ((fmt) obj2).invoke(obj);
                break;
            case 16:
                ((fmt) obj2).invoke(obj);
                break;
            case 17:
                ((qks) obj2).invoke(obj);
                break;
            case 18:
                ((pni) obj2).invoke(obj);
                break;
            case 19:
                ((gru) obj2).invoke(obj);
                break;
            case 20:
                ((gru) obj2).invoke(obj);
                break;
            case 21:
                ((gru) obj2).invoke(obj);
                break;
            case 22:
                ((qhv) obj2).invoke(obj);
                break;
            case 23:
                ((usy) obj2).invoke(obj);
                break;
            case 24:
                ((x5x) obj2).invoke(obj);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((mdw) obj2).invoke(obj);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((usy) obj2).invoke(obj);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((cs) obj2).invoke(obj);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((mbf) obj2).invoke(obj);
                break;
            default:
                TrackDetailsPhotoFragment trackDetailsPhotoFragment = (TrackDetailsPhotoFragment) obj2;
                b40 b40Var = (b40) obj;
                if (trackDetailsPhotoFragment.p != null) {
                    int currentItem = ((HackyViewPager) trackDetailsPhotoFragment.i.c).getCurrentItem();
                    if (currentItem > b40Var.getMapPhotos().size() - 1) {
                        currentItem = b40Var.getMapPhotos().size() - 1;
                    }
                    trackDetailsPhotoFragment.j = currentItem;
                }
                kbz kbzVar = new kbz();
                trackDetailsPhotoFragment.p = kbzVar;
                kbzVar.g = trackDetailsPhotoFragment;
                trackDetailsPhotoFragment.d0(kbzVar);
                if (trackDetailsPhotoFragment.r.k.t()) {
                    kbz kbzVar2 = trackDetailsPhotoFragment.p;
                    trackDetailsPhotoFragment.r.c();
                    kbzVar2.getClass();
                }
                trackDetailsPhotoFragment.l = b40Var;
                trackDetailsPhotoFragment.p.f = b40Var;
                if (b40Var != null) {
                    ncq ncqVar = trackDetailsPhotoFragment.u;
                    ncqVar.getClass();
                    ncqVar.o.k(b40Var);
                }
                if (b40Var == null || b40Var.getMapPhotos() == null || b40Var.getMapPhotos().isEmpty()) {
                    y.h("TrackDetailsPhotoFragment", "onMapLoaderFinishedEvent: map IS NULL!");
                    q activity = trackDetailsPhotoFragment.getActivity();
                    if (activity != null) {
                        try {
                            activity.setResult(-1);
                        } catch (Exception e) {
                            y.b("BaseFragment", "Unable to accept", e);
                        }
                    }
                    q activity2 = trackDetailsPhotoFragment.getActivity();
                    if (activity2 != null) {
                        try {
                            activity2.finish();
                        } catch (Exception e2) {
                            y.b("BaseFragment", "Unable to accept", e2);
                        }
                    }
                } else {
                    ArrayList arrayList = new ArrayList(b40Var.getMapPhotos());
                    trackDetailsPhotoFragment.n = arrayList;
                    Collections.sort(arrayList, new lff((byte) 22));
                    Collections.reverse(trackDetailsPhotoFragment.n);
                    ncq ncqVar2 = trackDetailsPhotoFragment.u;
                    ArrayList arrayList2 = trackDetailsPhotoFragment.n;
                    ncqVar2.getClass();
                    arrayList2.getClass();
                    ncqVar2.p.k(arrayList2);
                    trackDetailsPhotoFragment.h0();
                }
                break;
        }
    }
}
