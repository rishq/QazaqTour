package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fz4 extends y1 {
    public final egh a;

    public fz4(egh eghVar) {
        this.a = eghVar;
    }

    @Override // defpackage.y1
    public final void f(zk5 zk5Var, Object obj, int i, int i2) {
        if (i2 < 0) {
            k530.l("Size must be known in advance when using READ_ALL");
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            g(zk5Var, i + i3, obj);
        }
    }

    @Override // defpackage.y1
    public void g(zk5 zk5Var, int i, Object obj) {
        i(i, obj, zk5Var.A(getDescriptor(), i, this.a, null));
    }

    public void i(int i, Object obj, Object obj2) {
        HashSet hashSet = (HashSet) obj;
        hashSet.getClass();
        hashSet.add(obj2);
    }

    @Override // defpackage.egh
    public void serialize(taa taaVar, Object obj) {
        int iD = d(obj);
        emv descriptor = getDescriptor();
        bl5 bl5VarT = taaVar.t(descriptor, iD);
        Iterator itC = c(obj);
        for (int i = 0; i < iD; i++) {
            bl5VarT.k(getDescriptor(), i, this.a, itC.next());
        }
        bl5VarT.a(descriptor);
    }
}
