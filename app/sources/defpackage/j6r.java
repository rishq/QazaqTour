package defpackage;

import android.view.View;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j6r extends ek20 {
    public static final /* synthetic */ int v = 0;
    public final DenaliButtonPrimaryMedium s;
    public k6r t;
    public long u;

    public j6r(y68 y68Var, View view, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium) {
        super(y68Var, view, 0);
        this.s = denaliButtonPrimaryMedium;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        k6r k6rVar = this.t;
        long j2 = j & 3;
        String str = (j2 == 0 || k6rVar == null) ? null : k6rVar.a;
        if (j2 != 0) {
            x9j.a0(this.s, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.u = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
