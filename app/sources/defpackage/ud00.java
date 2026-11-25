package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment;
import com.github.chrisbanes.photoview.PhotoView;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ud00 extends wyo implements c63 {
    public ArrayList c;
    public BasePhotoFragment d;
    public boolean e;
    public v93 f;

    @Override // defpackage.c63
    public final void a(BasePhotoFragment basePhotoFragment) {
        this.d = basePhotoFragment;
    }

    @Override // defpackage.wyo
    public final void b(lm20 lm20Var, int i, Object obj) {
        lm20Var.removeView((View) obj);
    }

    @Override // defpackage.wyo
    public final int d() {
        return this.c.size() * 100;
    }

    @Override // defpackage.wyo
    public final int e() {
        return -2;
    }

    @Override // defpackage.wyo
    public final Object f(lm20 lm20Var, int i) {
        td00 td00Var;
        View viewInflate = LayoutInflater.from(lm20Var.getContext()).inflate(R.layout.pager_photo_detail_large, (ViewGroup) lm20Var, false);
        this.f.g(Integer.valueOf(i));
        if (viewInflate.getTag() != null) {
            td00Var = (td00) viewInflate.getTag();
        } else {
            td00Var = new td00(this, viewInflate, this.d);
            viewInflate.setTag(td00Var);
        }
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.pager_photo_detail_large_progress);
        ArrayList arrayList = this.c;
        pd00 pd00Var = (arrayList == null || arrayList.size() <= 0) ? null : (pd00) arrayList.get(i % arrayList.size());
        if (pd00Var != null) {
            if (pd00Var.getLocalPath() != null) {
                File file = new File(pd00Var.getLocalPath());
                if (file.exists() && file.canRead()) {
                    oy2.O(td00Var.c, file, null, null, progressBar, null);
                } else {
                    PhotoView photoView = td00Var.c;
                    oy2.R(photoView, new String[]{obq.a(pd00Var, photoView.getContext())}, null, progressBar, null, null, null, null, null, null, null, 3840);
                }
            } else if (pd00Var.getRemoteId() > 0) {
                PhotoView photoView2 = td00Var.c;
                oy2.R(photoView2, new String[]{obq.a(pd00Var, photoView2.getContext())}, null, progressBar, null, null, null, null, null, null, null, 3840);
            } else {
                y.a("TrailPhotoDetailLargePagerAdapter", "PhotoDetailPagerAdapter skipping image, localPath not present and remoteId invalid:" + pd00Var.getRemoteId());
            }
        }
        td00Var.getClass();
        unm unmVar = td00Var.d;
        pd00Var.getLocalId();
        l6q l6qVarP = bti.P(pd00Var, viewInflate.getContext());
        unmVar.P0(new vaz(this, pd00Var));
        b6q b6qVar = (b6q) unmVar.d;
        z5q z5qVar = (z5q) unmVar.c;
        z5qVar.u(l6qVarP);
        ConstraintLayout constraintLayout = z5qVar.s;
        constraintLayout.removeOnLayoutChangeListener(b6qVar);
        constraintLayout.addOnLayoutChangeListener(b6qVar);
        td00Var.a(this.e);
        lm20Var.addView(viewInflate);
        return viewInflate;
    }

    @Override // defpackage.wyo
    public final boolean g(View view, Object obj) {
        return view == obj;
    }

    @Override // defpackage.wyo
    public final void h(Object obj) {
        td00 td00Var;
        if (obj instanceof View) {
            View view = (View) obj;
            if (view.getTag() != null) {
                td00Var = (td00) view.getTag();
            } else {
                td00 td00Var2 = new td00(this, view, this.d);
                view.setTag(td00Var2);
                td00Var = td00Var2;
            }
            td00Var.a(this.e);
        }
    }
}
