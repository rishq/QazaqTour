package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ylc extends ek20 {
    public static final /* synthetic */ int y = 0;
    public final ImageView s;
    public final ConstraintLayout t;
    public final ImageView u;
    public final ImageView v;
    public zoc w;
    public long x;

    public ylc(y68 y68Var, View view, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, ImageView imageView3) {
        super(y68Var, view, 0);
        this.s = imageView;
        this.t = constraintLayout;
        this.u = imageView2;
        this.v = imageView3;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        zoc zocVar = this.w;
        long j2 = 3 & j;
        if (j2 == 0 || zocVar == null) {
            str = null;
            str2 = null;
        } else {
            yoc yocVar = (yoc) CollectionsKt.W(2, zocVar.c);
            if (yocVar == null || (str2 = yocVar.b) == null) {
                str2 = "";
            }
            yoc yocVar2 = (yoc) CollectionsKt.W(1, zocVar.c);
            if (yocVar2 == null || (str = yocVar2.b) == null) {
                str = "";
            }
        }
        if ((j & 2) != 0) {
            ImageView imageView = this.s;
            imageView.setOutlineProvider(new uwt(Float.valueOf(imageView.getResources().getDimension(R.dimen.space_16)), null, Float.valueOf(this.s.getResources().getDimension(R.dimen.space_16)), null));
            imageView.setClipToOutline(true);
            ImageView imageView2 = this.u;
            imageView2.setOutlineProvider(new uwt(null, null, null, Float.valueOf(imageView2.getResources().getDimension(R.dimen.space_16))));
            imageView2.setClipToOutline(true);
            ImageView imageView3 = this.v;
            imageView3.setOutlineProvider(new uwt(null, Float.valueOf(imageView3.getResources().getDimension(R.dimen.space_16)), null, null));
            imageView3.setClipToOutline(true);
        }
        if (j2 == 0 || ek20.n < 4) {
            return;
        }
        this.u.setContentDescription(str2);
        this.v.setContentDescription(str);
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
