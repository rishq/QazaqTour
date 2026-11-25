package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class p59 extends w59 implements zfh {
    public final xvh r;
    public final xvh s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p59(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.r = myh.a(f2iVar, new n59(this, (byte) 0));
        this.s = myh.a(f2iVar, new n59(this, (byte) 1));
    }

    @Override // defpackage.w59
    public final k59 L() {
        return (o59) this.r.getValue();
    }

    @Override // defpackage.dos
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public p59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new p59(cfhVar, I(), behVar);
    }

    @Override // defpackage.zfh
    public final Object get() {
        return ((o59) this.r.getValue()).call(new Object[0]);
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return this.s.getValue();
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (o59) this.r.getValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    @Override // defpackage.dgh
    public final yfh getGetter() {
        return (o59) this.r.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p59(cfh cfhVar, String str, String str2, Object obj) {
        super(cfhVar, str, str2, obj);
        str.getClass();
        str2.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.r = myh.a(f2iVar, new n59(this, (byte) 0));
        this.s = myh.a(f2iVar, new n59(this, (byte) 1));
    }
}
