package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n0i implements jzh {
    public final e1i a;
    public final m0i b;
    public final exh c;
    public final b d;

    public n0i(e1i e1iVar, m0i m0iVar, exh exhVar, b bVar) {
        this.a = e1iVar;
        this.b = m0iVar;
        this.c = exhVar;
        this.d = bVar;
    }

    @Override // defpackage.jzh
    public final int a() {
        return this.b.b().b;
    }

    @Override // defpackage.jzh
    public final void b(int i, Object obj, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-462424778);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.j(obj) ? 32 : 16) | (wceVar.h(this) ? 256 : 128);
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            al6.M(obj, i, this.a.s, szr.K(-824725566, wceVar, new pj3(this, i, b)), wceVar, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o74(this, i, obj, i2, (byte) 5);
        }
    }

    @Override // defpackage.jzh
    public final Object c(int i) {
        return this.b.a(i);
    }

    @Override // defpackage.jzh
    public final int d(Object obj) {
        return this.d.a(obj);
    }

    @Override // defpackage.jzh
    public final Object e(int i) {
        Object objB = this.d.b(i);
        return objB == null ? this.b.c(i) : objB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0i)) {
            return false;
        }
        return Intrinsics.f(this.b, ((n0i) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
