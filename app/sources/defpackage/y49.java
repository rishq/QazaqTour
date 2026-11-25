package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y49 extends p59 implements lfh {
    public final xvh t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y49(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        this.t = myh.a(f2i.PUBLICATION, new e6(this, (byte) 12));
    }

    @Override // defpackage.p59
    /* JADX INFO: renamed from: M */
    public final p59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new y49(cfhVar, I(), behVar);
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (x49) this.t.getValue();
    }

    @Override // defpackage.p59, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new y49(cfhVar, I(), behVar);
    }

    @Override // defpackage.lfh, defpackage.ofh
    public final kfh getSetter() {
        return (x49) this.t.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y49(cfh cfhVar, String str, String str2, Object obj) {
        super(cfhVar, str, str2, obj);
        str.getClass();
        str2.getClass();
        this.t = myh.a(f2i.PUBLICATION, new e6(this, (byte) 12));
    }
}
