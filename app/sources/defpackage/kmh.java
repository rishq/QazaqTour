package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class kmh extends omh implements zfh {
    public final xvh n;
    public final xvh o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(cfhVar, str, obj, lkhVar, behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.n = myh.a(f2iVar, new imh(this, (byte) 0));
        this.o = myh.a(f2iVar, new imh(this, (byte) 1));
    }

    @Override // defpackage.omh
    public final fmh H() {
        return (jmh) this.n.getValue();
    }

    @Override // defpackage.zfh
    public final Object get() {
        return ((jmh) this.n.getValue()).call(new Object[0]);
    }

    @Override // defpackage.zfh
    public final Object getDelegate() {
        return this.o.getValue();
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (jmh) this.n.getValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    @Override // defpackage.dos
    public dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new kmh(cfhVar, this.e, hw3.NO_RECEIVER, this.g, behVar);
    }

    @Override // defpackage.dgh
    public final yfh getGetter() {
        return (jmh) this.n.getValue();
    }
}
