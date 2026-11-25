package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rjq implements m1r {
    public static final rjq a = new rjq();

    @Override // defpackage.m1r
    public final void a(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-295714948);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            oo3.h(cn3.o0(R.drawable.plus_icon, wceVar, 0), uq50.d0(wceVar, R.string.plus_badge_a11y_content_description), o7lVar2, null, null, 0.0f, null, wceVar, 8 | ((i2 << 6) & 896), SyslogConstants.LOG_CLOCK);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(this, o7lVar2, i, (byte) 9);
        }
    }

    @Override // defpackage.m1r
    public final void b(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-744119888);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            oo3.h(cn3.o0(R.drawable.plus_icon_border, wceVar, 0), uq50.d0(wceVar, R.string.plus_badge_a11y_content_description), o7lVar2, null, null, 0.0f, null, wceVar, 8 | ((i2 << 6) & 896), SyslogConstants.LOG_CLOCK);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) this, (Object) o7lVar2, i, (byte) 17);
        }
    }

    @Override // defpackage.m1r
    public final void c(j1r j1rVar, rk5 rk5Var, int i) {
        int i2;
        j1r j1rVar2;
        j1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-885743148);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(j1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j1rVar2 = j1rVar;
            cd2.j(cn3.o0(((Boolean) wceVar.n(b39.g)).booleanValue() ? R.drawable.plus_logo_badge_dark : R.drawable.plus_logo_badge_light, wceVar, 0), j1rVar2, thj.I(this, wceVar), uq50.d0(wceVar, R.string.plus_badge_a11y_content_description), wceVar, 8 | ((i3 << 3) & SyslogConstants.LOG_ALERT));
        } else {
            j1rVar2 = j1rVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) this, (Object) j1rVar2, i, (byte) 19);
        }
    }

    @Override // defpackage.m1r
    public final void d(l1r l1rVar, rk5 rk5Var, int i) {
        int i2;
        l1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-356708105);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(l1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            cd2.q(l1rVar, l7l.b, szr.K(535281270, wceVar, new bup(l1rVar, b)), wceVar, (i2 & 14) | 432);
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
        wceVar.H0(-1442567564);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(k1rVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            oo3.h(cn3.o0(((Boolean) wceVar.n(b39.g)).booleanValue() ? R.drawable.plus_logo_badge_dark : R.drawable.plus_logo_badge_light, wceVar, 0), uq50.d0(wceVar, R.string.plus_badge_a11y_content_description), phw.g(l7l.b, k1rVar.m558getHeightD9Ej5fM()), null, null, 0.0f, null, wceVar, 8, SyslogConstants.LOG_CLOCK);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(this, k1rVar, i, (byte) 8);
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof rjq);
    }

    public final int hashCode() {
        return -2088677278;
    }

    public final String toString() {
        return "PlusComponent";
    }
}
