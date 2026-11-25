package defpackage;

import android.view.View;
import android.widget.TextView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y8r extends ek20 {
    public static final /* synthetic */ int x = 0;
    public n8r s;
    public zqi t;
    public final TextView u;
    public di3 v;
    public long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8r(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 1, null, null);
        this.w = -1L;
        TextView textView = (TextView) objArrL[0];
        this.u = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        n8r n8rVar = this.s;
        zqi zqiVar = this.t;
        long j2 = 5 & j;
        di3 di3Var = null;
        String str = (j2 == 0 || n8rVar == null) ? null : n8rVar.b;
        long j3 = j & 6;
        if (j3 != 0 && zqiVar != null) {
            di3 di3Var2 = this.v;
            if (di3Var2 == null) {
                di3Var2 = new di3((byte) 23);
                this.v = di3Var2;
            }
            di3Var = di3Var2;
            di3Var.c = zqiVar;
        }
        if (j2 != 0) {
            x9j.a0(this.u, str);
        }
        if (j3 != 0) {
            this.u.setOnClickListener(di3Var);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.w = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
