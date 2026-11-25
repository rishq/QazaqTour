package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class y59 extends w59 {
    public final xvh r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y59(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        this.r = myh.a(f2i.PUBLICATION, new e6(this, (byte) 16));
    }

    @Override // defpackage.w59
    public final k59 L() {
        return (x59) this.r.getValue();
    }

    @Override // defpackage.dos
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public y59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new y59(cfhVar, I(), behVar);
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (x59) this.r.getValue();
    }
}
