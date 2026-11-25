package defpackage;

import java.util.Iterator;
import java.util.Map;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p4k extends y1 {
    public final egh a;
    public final egh b;

    public p4k(egh eghVar, egh eghVar2) {
        this.a = eghVar;
        this.b = eghVar2;
    }

    @Override // defpackage.y1
    public final void f(zk5 zk5Var, Object obj, int i, int i2) {
        Map map = (Map) obj;
        map.getClass();
        if (i2 < 0) {
            k530.l("Size must be known in advance when using READ_ALL");
            return;
        }
        a aVarK = ixr.k(2, ixr.l(0, i2 * 2));
        int i3 = aVarK.b;
        int i4 = aVarK.c;
        int i5 = aVarK.d;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return;
        }
        while (true) {
            i(zk5Var, i + i3, map, false);
            if (i3 == i4) {
                return;
            } else {
                i3 += i5;
            }
        }
    }

    @Override // defpackage.y1
    public final /* bridge */ /* synthetic */ void g(zk5 zk5Var, int i, Object obj) {
        i(zk5Var, i, (Map) obj, true);
    }

    public final void i(zk5 zk5Var, int i, Map map, boolean z) {
        int iY;
        map.getClass();
        Object objA = zk5Var.A(getDescriptor(), i, this.a, null);
        if (z) {
            iY = zk5Var.y(getDescriptor());
            if (iY != i + 1) {
                wg3.l(d6e.l("Value must follow key in a map, index for key: ", i, iY, ", returned index for value: "));
                return;
            }
        } else {
            iY = i + 1;
        }
        boolean zContainsKey = map.containsKey(objA);
        egh eghVar = this.b;
        map.put(objA, (!zContainsKey || (eghVar.getDescriptor().b() instanceof e5r)) ? zk5Var.A(getDescriptor(), iY, eghVar, null) : zk5Var.A(getDescriptor(), iY, eghVar, sjk.c(objA, map)));
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        int iD = d(obj);
        emv descriptor = getDescriptor();
        bl5 bl5VarT = taaVar.t(descriptor, iD);
        Iterator itC = c(obj);
        int i = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            bl5VarT.k(getDescriptor(), i, this.a, key);
            i += 2;
            bl5VarT.k(getDescriptor(), i2, this.b, value);
        }
        bl5VarT.a(descriptor);
    }
}
