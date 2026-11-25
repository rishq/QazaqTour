package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hwh implements jzh {
    public final ywh a;
    public final gwh b;
    public final b c;

    public hwh(ywh ywhVar, gwh gwhVar, b bVar) {
        this.a = ywhVar;
        this.b = gwhVar;
        this.c = bVar;
    }

    @Override // defpackage.jzh
    public final int a() {
        return this.b.b().b;
    }

    @Override // defpackage.jzh
    public final void b(int i, Object obj, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1493551140);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.j(obj) ? 32 : 16) | (wceVar.h(this) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            al6.M(obj, i, this.a.q, szr.K(726189336, wceVar, new jr(this, i, (byte) 17)), wceVar, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f((byte) 9, i, i2, this, obj);
        }
    }

    @Override // defpackage.jzh
    public final Object c(int i) {
        return this.b.a(i);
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
        if (!(obj instanceof hwh)) {
            return false;
        }
        return Intrinsics.f(this.b, ((hwh) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
