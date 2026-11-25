package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import androidx.compose.foundation.lazy.layout.b;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rzo implements jzh {
    public final h0p a;
    public final a b;
    public final b c;

    public rzo(h0p h0pVar, qzo qzoVar, b bVar) {
        this.a = h0pVar;
        this.b = qzoVar;
        this.c = bVar;
    }

    @Override // defpackage.jzh
    public final int a() {
        return this.b.b().b;
    }

    @Override // defpackage.jzh
    public final void b(int i, Object obj, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1201380429);
        byte b = 2;
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.j(obj) ? 32 : 16) | (wceVar.h(this) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            al6.M(obj, i, this.a.z, szr.K(1142237095, wceVar, new pj3(this, i, b)), wceVar, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(this, i, obj, i2, (byte) 6);
        }
    }

    @Override // defpackage.jzh
    public final int d(Object obj) {
        return this.c.a(obj);
    }

    @Override // defpackage.jzh
    public final Object e(int i) {
        Object objB = this.c.b(i);
        return objB == null ? this.b.c(i) : objB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rzo)) {
            return false;
        }
        return Intrinsics.f(this.b, ((rzo) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
