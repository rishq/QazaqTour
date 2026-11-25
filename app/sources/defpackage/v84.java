package defpackage;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class v84 extends vcw implements c94 {
    public final c410 c;
    public final y84 d;
    public final boolean e;
    public final t210 f;

    public v84(c410 c410Var, y84 y84Var, boolean z, t210 t210Var) {
        c410Var.getClass();
        y84Var.getClass();
        t210Var.getClass();
        this.c = c410Var;
        this.d = y84Var;
        this.e = z;
        this.f = t210Var;
    }

    @Override // defpackage.vmh
    public final t210 a0() {
        return this.f;
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return this.d;
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return this.e;
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        return new v84(this.c.d(bnhVar), this.d, this.e, this.f);
    }

    @Override // defpackage.vcw, defpackage.od10
    public final od10 h0(boolean z) {
        if (z == this.e) {
            return this;
        }
        return new v84(this.c, this.d, z, this.f);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: i0 */
    public final od10 f0(bnh bnhVar) {
        return new v84(this.c.d(bnhVar), this.d, this.e, this.f);
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        if (z == this.e) {
            return this;
        }
        return new v84(this.c, this.d, z, this.f);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return new v84(this.c, this.d, this.e, t210Var);
    }

    @Override // defpackage.vcw
    public final String toString() {
        StringBuilder sb = new StringBuilder("Captured(");
        sb.append(this.c);
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        sb.append(this.e ? CallerData.NA : "");
        return sb.toString();
    }

    public v84(c410 c410Var) {
        z84 z84Var = new z84(c410Var);
        t210.c.getClass();
        this(c410Var, z84Var, false, t210.d);
    }
}
