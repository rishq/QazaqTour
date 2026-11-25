package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class no3 implements hg1 {
    public final zkh a;
    public final evd b;
    public final Map c;
    public final xvh d;

    public no3(zkh zkhVar, evd evdVar, Map map) {
        zkhVar.getClass();
        evdVar.getClass();
        map.getClass();
        this.a = zkhVar;
        this.b = evdVar;
        this.c = map;
        this.d = myh.a(f2i.PUBLICATION, new e6(this, (byte) 4));
    }

    @Override // defpackage.hg1
    public final ysw c() {
        return ysw.P0;
    }

    @Override // defpackage.hg1
    public final Map d() {
        return this.c;
    }

    @Override // defpackage.hg1
    public final evd e() {
        return this.b;
    }

    @Override // defpackage.hg1
    public final vmh getType() {
        Object value = this.d.getValue();
        value.getClass();
        return (vmh) value;
    }
}
