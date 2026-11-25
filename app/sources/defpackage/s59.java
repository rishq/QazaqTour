package defpackage;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class s59 extends w59 implements bgh {
    public final xvh r;
    public final xvh s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s59(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.r = myh.a(f2iVar, new q59(this, (byte) 0));
        this.s = myh.a(f2iVar, new q59(this, (byte) 1));
    }

    @Override // defpackage.w59
    public final k59 L() {
        return (r59) this.r.getValue();
    }

    @Override // defpackage.dos
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public s59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new s59(cfhVar, I(), behVar);
    }

    @Override // defpackage.bgh
    public final Object get(Object obj) {
        return ((r59) this.r.getValue()).call(obj);
    }

    @Override // defpackage.bgh
    public final Object getDelegate(Object obj) {
        return vzd.s(this, (Member) this.s.getValue(), obj);
    }

    @Override // defpackage.dgh
    public final xfh getGetter() {
        return (r59) this.r.getValue();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // defpackage.dgh
    public final agh getGetter() {
        return (r59) this.r.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s59(cfh cfhVar, String str, String str2, Object obj) {
        super(cfhVar, str, str2, obj);
        str.getClass();
        str2.getClass();
        f2i f2iVar = f2i.PUBLICATION;
        this.r = myh.a(f2iVar, new q59(this, (byte) 0));
        this.s = myh.a(f2iVar, new q59(this, (byte) 1));
    }
}
