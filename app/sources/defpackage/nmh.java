package defpackage;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class nmh extends omh implements bgh {
    public final xvh n;
    public final xvh o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nmh(cfh cfhVar, String str, Object obj, lkh lkhVar, beh behVar) {
        super(cfhVar, str, obj, lkhVar, behVar);
        cfhVar.getClass();
        str.getClass();
        lkhVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.n = myh.a(f2iVar, new lmh(this, (byte) 0));
        this.o = myh.a(f2iVar, new lmh(this, (byte) 1));
    }

    @Override // defpackage.omh
    public final fmh H() {
        return (mmh) this.n.getValue();
    }

    @Override // defpackage.bgh
    public final Object get(Object obj) {
        return ((mmh) this.n.getValue()).call(obj);
    }

    @Override // defpackage.bgh
    public final Object getDelegate(Object obj) {
        return vzd.s(this, (Member) this.o.getValue(), obj);
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (mmh) this.n.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // defpackage.dos
    public dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new nmh(cfhVar, this.e, hw3.NO_RECEIVER, this.g, behVar);
    }

    @Override // defpackage.dgh
    public final agh getGetter() {
        return (mmh) this.n.getValue();
    }
}
