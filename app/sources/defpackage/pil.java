package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pil {
    public final cdo a;
    public final phm b = new phm((byte) 10);

    public pil(cdo cdoVar) {
        this.a = cdoVar;
    }

    public final bfw a(long j, boolean z) {
        Long lValueOf = Long.valueOf(j);
        cdo cdoVar = this.a;
        byte b = 0;
        return new bfw(new rew(new ifk(this.b, z, lValueOf, cdoVar.a.getMutualConnections(j).l(cdoVar.f)), (byte) 1), new ziq(new jtr(b), (byte) 16), b);
    }
}
