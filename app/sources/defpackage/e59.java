package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e59 extends y59 implements ofh {
    public final xvh s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e59(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        this.s = myh.a(f2i.PUBLICATION, new e6(this, (byte) 15));
    }

    @Override // defpackage.y59
    /* JADX INFO: renamed from: M */
    public final y59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new e59(cfhVar, I(), behVar);
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (d59) this.s.getValue();
    }

    @Override // defpackage.y59, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new e59(cfhVar, I(), behVar);
    }
}
