package defpackage;

import android.view.View;
import com.alltrails.privacylineitem.PrivacyLineItem;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h9r extends ek20 {
    public static final /* synthetic */ int v = 0;
    public final PrivacyLineItem s;
    public r8r t;
    public long u;

    public h9r(y68 y68Var, View view, PrivacyLineItem privacyLineItem) {
        super(y68Var, view, 0);
        this.s = privacyLineItem;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        r8r r8rVar = this.t;
        long j2 = j & 3;
        if (j2 == 0 || r8rVar == null) {
            str = null;
            str2 = null;
        } else {
            str = r8rVar.b;
            str2 = r8rVar.d;
        }
        if (j2 != 0) {
            PrivacyLineItem privacyLineItem = this.s;
            privacyLineItem.getClass();
            privacyLineItem.setLabel(str);
            PrivacyLineItem privacyLineItem2 = this.s;
            privacyLineItem2.getClass();
            privacyLineItem2.setValue(str2);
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
