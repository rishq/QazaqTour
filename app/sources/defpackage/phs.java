package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import com.alltrails.alltrails.R;
import com.google.android.material.textfield.TextInputEditText;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class phs extends ek20 implements d5o {
    public art s;
    public final TextInputEditText t;
    public final yuf u;
    public final yo4 v;
    public final j3h w;
    public long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public phs(View view) {
        super(null, view, 1);
        Object[] objArrL = ek20.l(view, 2, null, null);
        this.w = new j3h(this, HttpConstants.CR);
        this.x = -1L;
        ((LinearLayout) objArrL[0]).setTag(null);
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[1];
        this.t = textInputEditText;
        textInputEditText.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.u = new yuf(this, (byte) 10);
        this.v = new yo4(this, 2);
        j();
    }

    @Override // defpackage.d5o
    public final void b(boolean z) {
        art artVar = this.s;
        if (artVar == null || !z) {
            return;
        }
        artVar.c.b(new wit(artVar.f));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        art artVar = this.s;
        long j2 = 7 & j;
        if (j2 == 0) {
            str = null;
        } else {
            mgl mglVar = artVar != null ? artVar.g : null;
            t(0, mglVar);
            if (mglVar != null) {
                str = (String) mglVar.d();
            } else {
                str = null;
            }
        }
        if ((j & 4) != 0) {
            TextInputEditText textInputEditText = this.t;
            yuf yufVar = this.u;
            textInputEditText.getClass();
            if (yufVar == null) {
                textInputEditText.setOnEditorActionListener(null);
            } else {
                textInputEditText.setOnEditorActionListener(new emy(yufVar, (byte) 0));
            }
            TextInputEditText textInputEditText2 = this.t;
            yo4 yo4Var = this.v;
            textInputEditText2.getClass();
            yo4Var.getClass();
            textInputEditText2.setOnFocusChangeListener(yo4Var);
            x9j.b0(this.t, this.w);
        }
        if (j2 != 0) {
            x9j.a0(this.t, str);
        }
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
            this.x = 4L;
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
            this.x |= 1;
        }
        return true;
    }
}
