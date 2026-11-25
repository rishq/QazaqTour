package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x2q extends u5 implements dgg {
    public final r2q c;

    public x2q(r2q r2qVar) {
        this.c = r2qVar;
    }

    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!(entry instanceof Map.Entry)) {
            return false;
        }
        Object key = entry.getKey();
        r2q r2qVar = this.c;
        Object obj2 = r2qVar.get(key);
        if (obj2 != null) {
            return obj2.equals(entry.getValue());
        }
        return entry.getValue() == null && r2qVar.containsKey(entry.getKey());
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.f;
    }

    @Override // defpackage.u5, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zr00 zr00Var = this.c.e;
        as00[] as00VarArr = new as00[8];
        for (int i = 0; i < 8; i++) {
            as00VarArr[i] = new bs00();
        }
        return new y2q(zr00Var, as00VarArr);
    }
}
