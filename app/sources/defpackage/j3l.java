package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j3l implements mq10 {
    public final zgl b;

    public j3l() {
        zgl zglVarJ = zgl.j();
        zglVarJ.n(mq10.Y0, new g04());
        zglVarJ.n(tbg.y0, 34);
        zglVarJ.n(bey.U0, k3l.class);
        zglVarJ.n(bey.T0, k3l.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.b = zglVarJ;
    }

    @Override // defpackage.mq10
    public final oq10 S() {
        return oq10.METERING_REPEATING;
    }

    @Override // defpackage.z0s
    public final lq5 getConfig() {
        return this.b;
    }
}
