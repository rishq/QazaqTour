package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g6q extends ek20 {
    public static final SparseIntArray C;
    public f6q A;
    public long B;
    public final ImageView s;
    public final ImageView t;
    public final TextView u;
    public final RecyclerView v;
    public final FrameLayout w;
    public u8k x;
    public ftg y;
    public f6q z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.recycler_frame, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6q(View view) {
        super(null, view, 1);
        Object[] objArrL = ek20.l(view, 6, null, C);
        ImageView imageView = (ImageView) objArrL[3];
        ImageView imageView2 = (ImageView) objArrL[1];
        TextView textView = (TextView) objArrL[2];
        RecyclerView recyclerView = (RecyclerView) objArrL[4];
        FrameLayout frameLayout = (FrameLayout) objArrL[5];
        this.s = imageView;
        this.t = imageView2;
        this.u = textView;
        this.v = recyclerView;
        this.w = frameLayout;
        this.B = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        textView.setTag(null);
        recyclerView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        f6q f6qVar;
        f6q f6qVar2;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        u8k u8kVar = this.x;
        ftg ftgVar = this.y;
        long j2 = 10 & j;
        byte b = 0;
        String str = null;
        if (j2 == 0 || u8kVar == null) {
            f6qVar = null;
            f6qVar2 = null;
        } else {
            f6qVar = this.z;
            if (f6qVar == null) {
                f6qVar = new f6q((byte) 1);
                this.z = f6qVar;
            }
            f6qVar.c = u8kVar;
            f6qVar2 = this.A;
            if (f6qVar2 == null) {
                f6qVar2 = new f6q(b);
                this.A = f6qVar2;
            }
            f6qVar2.c = u8kVar;
        }
        long j3 = 13 & j;
        if (j3 != 0) {
            mgl mglVar = ftgVar != null ? (mgl) ftgVar.e : null;
            t(0, mglVar);
            if (mglVar != null) {
                str = (String) mglVar.d();
            }
        }
        if (j2 != 0) {
            this.s.setOnClickListener(f6qVar2);
            this.t.setOnClickListener(f6qVar);
            this.u.setOnClickListener(f6qVar);
        }
        if (j3 != 0) {
            x9j.a0(this.u, str);
        }
        if ((j & 8) != 0) {
            RecyclerView recyclerView = this.v;
            vbh.g(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_8));
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.B = 8L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i != 0) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    public final void u(u8k u8kVar) {
        this.x = u8kVar;
        synchronized (this) {
            this.B |= 2;
        }
        m(16);
        p();
    }

    public final void v(ftg ftgVar) {
        this.y = ftgVar;
        synchronized (this) {
            this.B |= 4;
        }
        m(56);
        p();
    }
}
