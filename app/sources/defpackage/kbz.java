package defpackage;

import android.content.Context;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment;
import com.qazaqtour.qazaqtour.ui.photo.TrackDetailsPhotoFragment;
import com.github.chrisbanes.photoview.PhotoView;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kbz extends wyo implements c63 {
    public BasePhotoFragment d;
    public b40 f;
    public boolean e = false;
    public TrackDetailsPhotoFragment g = null;
    public final ArrayList c = new ArrayList();

    @Override // defpackage.c63
    public final void a(BasePhotoFragment basePhotoFragment) {
        this.d = basePhotoFragment;
    }

    @Override // defpackage.wyo
    public final void c(lm20 lm20Var, Object obj) {
        lm20Var.removeView((View) obj);
    }

    @Override // defpackage.wyo
    public final int d() {
        return this.c.size() * 100;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wyo
    public final Object f(lm20 lm20Var, int i) {
        byte b;
        String str;
        i2l metadata;
        String string;
        String description;
        View viewInflate = LayoutInflater.from(lm20Var.getContext()).inflate(R.layout.pager_photo_detail_large, (ViewGroup) lm20Var, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i2 = R.id.pager_photo_detail_large_photo;
        PhotoView photoView = (PhotoView) h7z.a(viewInflate, R.id.pager_photo_detail_large_photo);
        if (photoView != null) {
            i2 = R.id.pager_photo_detail_large_progress;
            ProgressBar progressBar = (ProgressBar) h7z.a(viewInflate, R.id.pager_photo_detail_large_progress);
            if (progressBar != null) {
                i2 = R.id.photoBottomDetailsView;
                View viewA = h7z.a(viewInflate, R.id.photoBottomDetailsView);
                if (viewA != null) {
                    int i3 = z5q.A;
                    DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                    z5q z5qVar = (z5q) ek20.c(null, viewA, R.layout.photo_bottom_details_view);
                    euw euwVar = new euw(this, new i94(constraintLayout, photoView, progressBar, z5qVar), this.d);
                    a8k a8kVarI = i(i);
                    if (a8kVarI != null) {
                        pd00 trailPhoto = a8kVarI.getTrailPhoto();
                        a8kVarI.getLocalId();
                        if (trailPhoto != null) {
                            if (trailPhoto.getLocalPath() != null) {
                                File file = new File(trailPhoto.getLocalPath());
                                String strA = obq.a(trailPhoto, lm20Var.getContext());
                                if (file.exists() && file.canRead()) {
                                    oy2.O(photoView, file, null, strA, progressBar, null);
                                    b = 1;
                                } else {
                                    b = 1;
                                    oy2.R(photoView, new String[]{strA}, null, progressBar, null, null, null, null, null, null, null, 3840);
                                }
                            } else {
                                b = 1;
                                if (a8kVarI.getRemoteId() > 0) {
                                    oy2.R(photoView, new String[]{obq.a(trailPhoto, lm20Var.getContext())}, null, progressBar, null, null, null, null, null, null, null, 3840);
                                } else {
                                    y.a("TrackPhotoDetailLargePagerAdapter", "TrackPhotoDetailPagerAdapter skipping image, localPath not present and remoteId invalid:" + a8kVarI.getRemoteId());
                                }
                            }
                            b40 b40Var = this.f;
                            if (b40Var != null && b40Var.getUser() != null) {
                                ((unm) euwVar.e).P0(new qvy(this, b));
                            }
                            euwVar.u(this.e);
                        } else {
                            b = 1;
                            y.h("TrackPhotoDetailLargePagerAdapter", "TrackPhotoDetailPagerAdapter inner photo (MapPhoto.trailPhoto) is null, cannot process");
                        }
                    } else {
                        b = 1;
                    }
                    b40 b40Var2 = this.f;
                    Context context = constraintLayout.getContext();
                    b40Var2.getClass();
                    a8kVarI.getClass();
                    context.getClass();
                    pd00 trailPhoto2 = a8kVarI.getTrailPhoto();
                    if (trailPhoto2 != null) {
                        boolean zR = q6c.r(trailPhoto2.getTitle());
                        boolean zR2 = q6c.r(trailPhoto2.getDescription());
                        if (zR) {
                            description = trailPhoto2.getTitle();
                        } else {
                            description = zR2 ? trailPhoto2.getDescription() : "";
                        }
                        if (description == null) {
                            description = "";
                        }
                        str = description;
                    } else {
                        str = "";
                    }
                    String strL = bti.L(b40Var2.getUser(), context);
                    String strM = bti.M(b40Var2.getUser(), context);
                    pd00 trailPhoto3 = a8kVarI.getTrailPhoto();
                    String str2 = (trailPhoto3 == null || (metadata = trailPhoto3.getMetadata()) == null || (string = DateUtils.getRelativeTimeSpanString(hyg.c(metadata.getCreatedAt()), System.currentTimeMillis(), CoreConstants.MILLIS_IN_ONE_DAY, 786432).toString()) == null) ? "" : string;
                    wq10 user = b40Var2.getUser();
                    z5qVar.u(new l6q(strL, strM, str2, (user == null || user.isPro() != b) ? 0 : b, str, q6c.r(str)));
                    lm20Var.addView(constraintLayout);
                    return constraintLayout;
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    public final a8k i(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            return (a8k) arrayList.get(i % arrayList.size());
        }
        return null;
    }
}
