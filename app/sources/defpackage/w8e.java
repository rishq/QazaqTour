package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8e extends v8e {
    public static final c9j y;
    public long x;

    static {
        c9j c9jVar = new c9j(3);
        y = c9jVar;
        c9jVar.w(0, new int[]{2}, new int[]{R.layout.photo_bottom_details_view}, new String[]{"photo_bottom_details_view"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w8e(View view) {
        Object[] objArrL = ek20.l(view, 3, y, null);
        super(null, view, (ConstraintLayout) objArrL[0], (PhotoView) objArrL[1], (z5q) objArrL[2]);
        this.x = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        z5q z5qVar = this.u;
        if (z5qVar != null) {
            z5qVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        y8e y8eVar = this.v;
        if ((27 & j) != 0) {
            if ((j & 25) == 0) {
                str2 = null;
            } else {
                mgl mglVar = y8eVar != null ? y8eVar.f : null;
                t(0, mglVar);
                if (mglVar != null) {
                    str2 = (String) mglVar.d();
                } else {
                    str2 = null;
                }
            }
            if ((j & 26) == 0) {
                str = null;
            } else {
                mgl mglVar2 = y8eVar != null ? y8eVar.g : null;
                t(1, mglVar2);
                if (mglVar2 != null) {
                    str = (String) mglVar2.d();
                } else {
                    str = null;
                }
            }
        } else {
            str = null;
            str2 = null;
        }
        if ((25 & j) != 0) {
            PhotoView photoView = this.t;
            photoView.getClass();
            if (str2 != null && str2.length() != 0) {
                Uri uri = Uri.parse(str2);
                uri.getClass();
                oy2.Q(photoView, uri, null);
            }
        }
        if ((j & 26) != 0) {
            keh.v(this.t, str);
        }
        this.u.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.u.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 16L;
        }
        this.u.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 4;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.u.s(l8iVar);
    }
}
