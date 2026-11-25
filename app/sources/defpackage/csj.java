package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.magicimagepager.MagicImagePager;
import com.google.android.material.card.MaterialCardView;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class csj extends bsj {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.imageCardView, 11);
        sparseIntArray.put(R.id.magicImagePager, 12);
        sparseIntArray.put(R.id.miniCardStaticMap, 13);
        sparseIntArray.put(R.id.imageViewMiniStaticMap, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public csj(View view) {
        Object[] objArrL = ek20.l(view, 15, null, J);
        View view2 = (View) objArrL[1];
        MapDownloadIndicatorView mapDownloadIndicatorView = (MapDownloadIndicatorView) objArrL[8];
        super(null, view, view2, mapDownloadIndicatorView, (ImageView) objArrL[14], (TextView) objArrL[10], (TextView) objArrL[9], (MagicImagePager) objArrL[12], (ConstraintLayout) objArrL[0], (ImageView) objArrL[5], (MaterialCardView) objArrL[13], (ImageView) objArrL[6], (View) objArrL[2], (ImageView) objArrL[4], (TextView) objArrL[7], (ComposeView) objArrL[3]);
        this.I = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3;
        String str2;
        String str3;
        synchronized (this) {
            j = this.I;
            this.I = 0L;
        }
        ksj ksjVar = this.G;
        long j2 = j & 3;
        if (j2 == 0 || ksjVar == null) {
            str = null;
            i = 0;
            b = 0;
            i2 = 0;
            b2 = 0;
            b3 = 0;
            str2 = null;
            str3 = null;
        } else {
            i = ksjVar.s;
            str = ksjVar.d;
            str2 = ksjVar.e;
            i2 = ksjVar.o;
            b2 = ksjVar.n;
            str3 = ksjVar.f;
            b3 = ksjVar.k;
            b = ksjVar.l;
        }
        if (j2 != 0) {
            this.s.setVisibility(b2);
            this.t.setVisibility(b3);
            TextView textView = this.v;
            textView.getClass();
            textView.setText(str3);
            textView.setVisibility((str3 == null || StringsKt.T(str3)) ? 8 : 0);
            TextView textView2 = this.w;
            textView2.getClass();
            textView2.setText(str2);
            textView2.setVisibility((str2 == null || StringsKt.T(str2)) ? 8 : 0);
            this.z.setVisibility(b2);
            this.B.setVisibility(i2);
            this.C.setVisibility(i2);
            this.D.setVisibility(b);
            x9j.a0(this.E, str);
            this.F.setVisibility(i);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.I = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.bsj
    public final void u(ksj ksjVar) {
        this.G = ksjVar;
        synchronized (this) {
            this.I |= 1;
        }
        m(54);
        p();
    }
}
