package defpackage;

import android.util.SparseIntArray;
import ch.qos.logback.core.util.FileSize;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import io.netty.handler.codec.http.multipart.DefaultHttpDataFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xc9 extends vc9 {
    public static final SparseIntArray F;
    public wc9 B;
    public wc9 C;
    public wc9 D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.confirmationButtonFlexbox, 7);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        wc9 wc9Var;
        wc9 wc9Var2;
        wc9 wc9Var3;
        long j3;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j4;
        int i6;
        String str5;
        synchronized (this) {
            j = this.E;
            j2 = 0;
            this.E = 0L;
        }
        ConfirmationDialogFragment confirmationDialogFragment = this.z;
        ConfirmationDialogFragment.a aVar = this.A;
        long j5 = 5;
        String str6 = null;
        int i7 = 0;
        if ((j & 5) == 0 || confirmationDialogFragment == null) {
            wc9Var = null;
            wc9Var2 = null;
            wc9Var3 = null;
        } else {
            wc9Var = this.B;
            if (wc9Var == null) {
                wc9Var = new wc9((byte) 2);
                this.B = wc9Var;
            }
            wc9Var.c = confirmationDialogFragment;
            wc9Var2 = this.C;
            if (wc9Var2 == null) {
                wc9Var2 = new wc9((byte) 0);
                this.C = wc9Var2;
            }
            wc9Var2.c = confirmationDialogFragment;
            wc9Var3 = this.D;
            if (wc9Var3 == null) {
                wc9Var3 = new wc9((byte) 1);
                this.D = wc9Var3;
            }
            wc9Var3.c = confirmationDialogFragment;
        }
        long j6 = j & 6;
        if (j6 != 0) {
            if (aVar != null) {
                str6 = aVar.e;
                str5 = aVar.g;
                str2 = aVar.h;
                i4 = aVar.c;
                str4 = aVar.d;
                str3 = aVar.f;
            } else {
                str5 = null;
                str2 = null;
                str3 = null;
                str4 = null;
                i4 = 0;
            }
            boolean z = str6 != null;
            boolean z2 = str5 != null;
            boolean z3 = str2 != null;
            boolean z4 = i4 > 0;
            boolean z5 = str4 != null;
            boolean z6 = str3 != null;
            if (j6 != 0) {
                j |= z ? 16L : 8L;
            }
            if ((j & 6) != j2) {
                j |= z2 ? 64L : 32L;
            }
            if ((j & 6) != j2) {
                j |= z3 ? 256L : 128L;
            }
            if ((j & 6) != j2) {
                j |= z4 ? FileSize.KB_COEFFICIENT : 512L;
            }
            if ((j & 6) != j2) {
                j |= z5 ? 4096L : 2048L;
            }
            if ((j & 6) != j2) {
                j |= z6 ? DefaultHttpDataFactory.MINSIZE : 8192L;
            }
            int i8 = z ? 0 : 8;
            int i9 = z2 ? 0 : 8;
            int i10 = z3 ? 0 : 8;
            int i11 = z4 ? 0 : 8;
            int i12 = z5 ? 0 : 8;
            i7 = z6 ? 0 : 8;
            str = str6;
            i5 = i10;
            str6 = str5;
            i3 = i9;
            i6 = i7;
            i7 = i11;
            j3 = j;
            i = i8;
            i2 = i12;
            j4 = 6;
        } else {
            j2 = 0;
            j5 = 5;
            j3 = j;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            j4 = 6;
            i6 = 0;
        }
        if ((j3 & j4) != j2) {
            this.s.setVisibility(i7);
            this.s.setImageResource(i4);
            x9j.a0(this.u, str6);
            this.u.setVisibility(i3);
            x9j.a0(this.v, str2);
            this.v.setVisibility(i5);
            x9j.a0(this.w, str3);
            this.w.setVisibility(i6);
            x9j.a0(this.x, str);
            this.x.setVisibility(i);
            x9j.a0(this.y, str4);
            this.y.setVisibility(i2);
        }
        if ((j3 & j5) != j2) {
            this.u.setOnClickListener(wc9Var);
            this.v.setOnClickListener(wc9Var3);
            this.w.setOnClickListener(wc9Var2);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.E = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    @Override // defpackage.vc9
    public final void u(ConfirmationDialogFragment confirmationDialogFragment) {
        this.z = confirmationDialogFragment;
        synchronized (this) {
            this.E |= 1;
        }
        m(17);
        p();
    }

    @Override // defpackage.vc9
    public final void v(ConfirmationDialogFragment.a aVar) {
        this.A = aVar;
        synchronized (this) {
            this.E |= 2;
        }
        m(56);
        p();
    }
}
