package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t760 {
    public static final ug10 a;

    static {
        try {
            g620 g620Var = new g620((byte) 28);
            g620Var.B(x760.b);
            g620Var.u(new lb60(y760.class, s660.class, new q760((byte) 0)));
            g620Var.u(new lb60(k860.class, s660.class, new kdw((byte) 29)));
            g620Var.u(new lb60(o860.class, s660.class, new r760((byte) 0)));
            g620Var.u(new lb60(g860.class, s660.class, new s760((byte) 0)));
            g620Var.u(new lb60(v860.class, s660.class, new bz50((byte) 1)));
            g620Var.u(new lb60(q960.class, s660.class, new fz50((byte) 1)));
            g620Var.u(new lb60(m960.class, s660.class, new sz50((byte) 1)));
            a = new ug10(new ob60(g620Var), (byte) 20);
        } catch (GeneralSecurityException e) {
            bwm.r(e);
        }
    }

    public static ug10 a() throws GeneralSecurityException {
        if (!ma60.a()) {
            return a;
        }
        vf30.h("Cannot use non-FIPS-compliant AeadConfigurationV0 in FIPS mode");
        return null;
    }
}
