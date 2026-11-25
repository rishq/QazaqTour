package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.seemoreview.SeeMoreView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xnc extends wnc implements p4o {
    public static final SparseIntArray G;
    public final q4o E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.textContainer, 7);
        sparseIntArray.put(R.id.seeMoreButton, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public xnc(View view) {
        Object[] objArrL = ek20.l(view, 9, null, G);
        super(null, view, (TextView) objArrL[3], (ConstraintLayout) objArrL[0], (TextView) objArrL[8], (SeeMoreView) objArrL[2], (RecyclerView) objArrL[1], (FrameLayout) objArrL[7], (ConstraintLayout) objArrL[4], (ImageView) objArrL[5], (TextView) objArrL[6]);
        this.F = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new q4o(this, 1, (byte) 1);
        j();
    }

    @Override // defpackage.p4o
    public final void a(int i) {
        pqt pqtVar = this.C;
        if (pqtVar != null) {
            pqtVar.f.a.b(pqtVar.e);
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int i;
        ppy ppyVar;
        int i2;
        int i3;
        boolean z;
        int i4;
        CharSequence charSequenceJ;
        synchronized (this) {
            j = this.F;
            this.F = 0L;
        }
        npc npcVar = this.B;
        long j2 = 5 & j;
        if (j2 == 0 || npcVar == null) {
            i = 0;
            ppyVar = null;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
        } else {
            i = npcVar.k;
            ppyVar = npcVar.n;
            i3 = npcVar.m;
            z = npcVar.g;
            i4 = npcVar.j;
            i2 = npcVar.l;
        }
        if (j2 != 0) {
            this.s.setVisibility(i4);
            this.v.setVisibility(i4);
            this.v.setExpandedOverride(z);
            this.w.setVisibility(i);
            this.y.setVisibility(i2);
            ImageView imageView = this.z;
            imageView.getClass();
            imageView.setImageResource(i3);
            TextView textView = this.A;
            textView.getClass();
            if (ppyVar != null) {
                Context context = textView.getContext();
                context.getClass();
                charSequenceJ = ppyVar.j(context);
            } else {
                charSequenceJ = "";
            }
            textView.setText(charSequenceJ);
        }
        if ((j & 4) != 0) {
            this.y.setOnClickListener(this.E);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.F = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
