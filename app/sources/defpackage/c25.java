package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c25 extends b25 implements p4o {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout x;
    public final q4o y;
    public final q4o z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.commentText, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c25(View view) {
        Object[] objArrL = ek20.l(view, 4, null, B);
        super(null, view, (ImageView) objArrL[1], (TextView) objArrL[3], (TextView) objArrL[2]);
        this.A = -1L;
        this.s.setTag(null);
        this.u.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.x = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.y = new q4o(this, 2, (byte) 1);
        this.z = new q4o(this, 1, (byte) 1);
        j();
    }

    @Override // defpackage.p4o
    public final void a(int i) {
        d25 d25Var;
        if (i == 1) {
            d25 d25Var2 = this.v;
            if (d25Var2 != null) {
                d25Var2.c.invoke(Long.valueOf(d25Var2.a.getAuthor().getRemoteId()));
                return;
            }
            return;
        }
        if (i == 2 && (d25Var = this.v) != null) {
            q15 q15Var = d25Var.a;
            if (q15Var.getCanDelete()) {
                d25Var.d.invoke(q15Var);
            }
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        boolean zIsFocused;
        q15 q15Var;
        int i;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        d25 d25Var = this.v;
        long j2 = 3 & j;
        int i2 = 0;
        if (j2 != 0) {
            if (d25Var != null) {
                q15Var = d25Var.a;
                i = d25Var.e;
            } else {
                q15Var = null;
                i = 0;
            }
            i2 = i;
            zIsFocused = q15Var != null ? q15Var.isFocused() : false;
        } else {
            zIsFocused = false;
        }
        if ((j & 2) != 0) {
            this.s.setOnClickListener(this.z);
            this.u.setOnClickListener(this.y);
        }
        if (j2 != 0) {
            this.u.setVisibility(i2);
            ConstraintLayout constraintLayout = this.x;
            constraintLayout.getClass();
            if (!zIsFocused) {
                Context context = constraintLayout.getContext();
                context.getClass();
                constraintLayout.setBackground(new ColorDrawable(j740.y(R.attr.denaliColorTransparent, context)));
                return;
            }
            Context context2 = constraintLayout.getContext();
            context2.getClass();
            ColorDrawable colorDrawable = new ColorDrawable(j740.y(R.attr.denaliColorBackgroundTertiary, context2));
            Context context3 = constraintLayout.getContext();
            context3.getClass();
            TransitionDrawable transitionDrawable = new TransitionDrawable(new ColorDrawable[]{colorDrawable, new ColorDrawable(j740.y(R.attr.denaliColorTransparent, context3))});
            constraintLayout.setBackground(transitionDrawable);
            transitionDrawable.setCrossFadeEnabled(true);
            transitionDrawable.startTransition(constraintLayout.getContext().getResources().getInteger(R.integer.comment_focus_fade_animation_duration_millis));
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
