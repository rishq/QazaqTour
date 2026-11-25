package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cup implements m1r {
    public static final cup a = new cup();

    @Override // defpackage.m1r
    public final void a(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1336553279);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            oo3.h(cn3.o0(R.drawable.peak_icon, wceVar, 0), uq50.d0(wceVar, R.string.peak_badge_a11y_content_description), o7lVar2, null, null, 0.0f, null, wceVar, 8 | ((i2 << 6) & 896), SyslogConstants.LOG_CLOCK);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(this, o7lVar2, i, b);
        }
    }

    @Override // defpackage.m1r
    public final void b(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1784958219);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            oo3.h(cn3.o0(R.drawable.peak_icon_border, wceVar, 0), uq50.d0(wceVar, R.string.peak_badge_a11y_content_description), o7lVar2, null, null, 0.0f, null, wceVar, 8 | ((i2 << 6) & 896), SyslogConstants.LOG_CLOCK);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) this, (Object) o7lVar2, i, (byte) 14);
        }
    }

    @Override // defpackage.m1r
    public final void c(j1r j1rVar, rk5 rk5Var, int i) {
        int i2;
        j1r j1rVar2;
        j1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1926581479);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(j1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 16;
        int i3 = i2 | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j1rVar2 = j1rVar;
            cd2.j(cn3.o0(((Boolean) wceVar.n(b39.g)).booleanValue() ? R.drawable.peak_logo_badge_dark : R.drawable.peak_logo_badge_light, wceVar, 0), j1rVar2, thj.I(this, wceVar), uq50.d0(wceVar, R.string.peak_badge_a11y_content_description), wceVar, 8 | ((i3 << 3) & SyslogConstants.LOG_ALERT));
        } else {
            j1rVar2 = j1rVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(this, j1rVar2, i, b);
        }
    }

    @Override // defpackage.m1r
    public final void d(l1r l1rVar, rk5 rk5Var, int i) {
        int i2;
        l1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1397546436);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(l1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            cd2.q(l1rVar, l7l.b, szr.K(-505557061, wceVar, new bup(l1rVar, b)), wceVar, (i2 & 14) | 432);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(this, l1rVar, i);
        }
    }

    @Override // defpackage.m1r
    public final void e(k1r k1rVar, rk5 rk5Var, int i) {
        int i2;
        k1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1811561401);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(k1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            oo3.h(cn3.o0(((Boolean) wceVar.n(b39.g)).booleanValue() ? R.drawable.peak_logo_badge_dark : R.drawable.peak_logo_badge_light, wceVar, 0), uq50.d0(wceVar, R.string.peak_badge_a11y_content_description), phw.g(l7l.b, k1rVar.m558getHeightD9Ej5fM()), null, null, 0.0f, null, wceVar, 8, SyslogConstants.LOG_CLOCK);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(this, k1rVar, i, (byte) 3);
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof cup);
    }

    public final int hashCode() {
        return 159140541;
    }

    public final String toString() {
        return "PeakComponent";
    }
}
