package defpackage;

import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uop extends yop {
    public final Properties e;

    public uop(Properties properties, lp3 lp3Var) {
        this.e = properties;
        j(lp3Var);
    }

    @Override // defpackage.yop
    public final et5 d() {
        return et5.PROPERTIES;
    }

    @Override // defpackage.yop
    public final i2 k(ns5 ns5Var, lp3 lp3Var) {
        boolean zF = qr5.f();
        Properties properties = this.e;
        if (zF) {
            yop.q("Loading config from properties " + properties);
        }
        return zjr.a(ns5Var, properties.entrySet());
    }

    @Override // defpackage.yop
    public final String toString() {
        return uop.class.getSimpleName() + "(" + this.e.size() + " props)";
    }
}
