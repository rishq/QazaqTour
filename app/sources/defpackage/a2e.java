package defpackage;

import android.view.View;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.alltrails.alltrails.R;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a2e extends ek20 {
    public static final /* synthetic */ int z = 0;
    public final ImageButton s;
    public final ImageButton t;
    public final PhotoView u;
    public skd v;
    public o55 w;
    public o55 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2e(View view) {
        super(null, view, 4);
        Object[] objArrL = ek20.l(view, 4, null, null);
        ImageButton imageButton = (ImageButton) objArrL[1];
        ImageButton imageButton2 = (ImageButton) objArrL[2];
        PhotoView photoView = (PhotoView) objArrL[3];
        this.s = imageButton;
        this.t = imageButton2;
        this.u = photoView;
        this.y = -1L;
        this.s.setTag(null);
        ((CoordinatorLayout) objArrL[0]).setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        b6j b6jVar;
        o55 o55Var;
        o55 o55Var2;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        skd skdVar = this.v;
        int iQ = 0;
        b6j b6jVar2 = null;
        if ((63 & j) != 0) {
            j2 = 0;
            if ((j & 49) == 0) {
                o55Var = null;
            } else {
                g1s g1sVar = skdVar != null ? (g1s) skdVar.c : null;
                bb20.N0(this, 0, g1sVar);
                x73 x73Var = g1sVar != null ? (x73) g1sVar.b.getValue() : null;
                if (x73Var != null) {
                    o55Var = this.x;
                    if (o55Var == null) {
                        o55Var = new o55((byte) 2);
                        this.x = o55Var;
                    }
                    o55Var.c = x73Var;
                } else {
                    o55Var = null;
                }
            }
            j3 = 56;
            if ((j & 50) == 0) {
                o55Var2 = null;
            } else {
                g1s g1sVar2 = skdVar != null ? (g1s) skdVar.d : null;
                bb20.N0(this, 1, g1sVar2);
                x73 x73Var2 = g1sVar2 != null ? (x73) g1sVar2.b.getValue() : null;
                if (x73Var2 != null) {
                    o55Var2 = this.w;
                    if (o55Var2 == null) {
                        o55Var2 = new o55((byte) 3);
                        this.w = o55Var2;
                    }
                    o55Var2.c = x73Var2;
                } else {
                    o55Var2 = null;
                }
            }
            if ((j & 52) != 0) {
                g1s g1sVar3 = skdVar != null ? (g1s) skdVar.e : null;
                bb20.N0(this, 2, g1sVar3);
                iQ = ek20.q(g1sVar3 != null ? (Integer) g1sVar3.b.getValue() : null);
            }
            if ((j & 56) != 0) {
                g1s g1sVar4 = skdVar != null ? (g1s) skdVar.b : null;
                bb20.N0(this, 3, g1sVar4);
                if (g1sVar4 != null) {
                    b6jVar2 = (b6j) g1sVar4.b.getValue();
                }
            }
            b6jVar = b6jVar2;
        } else {
            j2 = 0;
            j3 = 56;
            b6jVar = null;
            o55Var = null;
            o55Var2 = null;
        }
        if ((j & 49) != j2) {
            this.s.setOnClickListener(o55Var);
        }
        if ((j & 50) != j2) {
            this.t.setOnClickListener(o55Var2);
        }
        if ((j & 52) != j2) {
            this.t.setVisibility(iQ);
        }
        if ((j & j3) != j2) {
            PhotoView photoView = this.u;
            photoView.getClass();
            keh.u(photoView, b6jVar, lv3.a);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 32L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 8;
        }
        return true;
    }
}
