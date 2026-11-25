package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kka implements egh {
    public static final kka b = new kka();
    public final /* synthetic */ a52 a = new a52(lka.a, (byte) 0);

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        return (List) this.a.deserialize(xh8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return (z42) this.a.c;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        List list = (List) obj;
        list.getClass();
        this.a.serialize(taaVar, list);
    }
}
