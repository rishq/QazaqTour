package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c6h extends l6h implements lfh {
    public final xvh k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6h(cfh cfhVar, Field field, Object obj, beh behVar) {
        super(cfhVar, field, obj, behVar);
        cfhVar.getClass();
        behVar.getClass();
        this.k = myh.a(f2i.PUBLICATION, new a6h(this, (byte) 0));
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (b6h) this.k.getValue();
    }

    @Override // defpackage.l6h, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new c6h(cfhVar, H(), this.f, behVar);
    }

    @Override // defpackage.lfh, defpackage.ofh
    public final kfh getSetter() {
        return (b6h) this.k.getValue();
    }
}
