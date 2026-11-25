package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i9h extends ut3 {
    public final m3 c;
    public final xzo d;

    public i9h(m3 m3Var, u8h u8hVar) {
        u8hVar.getClass();
        this.c = m3Var;
        this.d = u8hVar.b;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final byte F() {
        m3 m3Var = this.c;
        String strL = m3Var.l();
        try {
            return h.c(strL);
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.d;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int k() {
        m3 m3Var = this.c;
        String strL = m3Var.l();
        try {
            return h.d(strL);
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final long o() {
        m3 m3Var = this.c;
        String strL = m3Var.l();
        try {
            return h.f(strL);
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final short p() {
        m3 m3Var = this.c;
        String strL = m3Var.l();
        try {
            return h.h(strL);
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        throw new IllegalStateException("unsupported");
    }
}
