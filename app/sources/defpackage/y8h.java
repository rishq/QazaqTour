package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y8h implements egh {
    public static final y8h a = new y8h();
    public static final x8h b = x8h.b;

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        oo3.p(xh8Var);
        return new w8h((List) new a52(o9h.a, (byte) 0).e(xh8Var));
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        w8h w8hVar = (w8h) obj;
        w8hVar.getClass();
        oo3.q(taaVar);
        o9h o9hVar = o9h.a;
        emv descriptor = o9hVar.getDescriptor();
        descriptor.getClass();
        z42 z42Var = new z42(descriptor, (byte) 0);
        int size = w8hVar.size();
        bl5 bl5VarT = taaVar.t(z42Var, size);
        Iterator<k9h> it = w8hVar.iterator();
        for (int i = 0; i < size; i++) {
            bl5VarT.k(z42Var, i, o9hVar, it.next());
        }
        bl5VarT.a(z42Var);
    }
}
