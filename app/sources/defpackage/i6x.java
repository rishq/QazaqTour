package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i6x implements Map.Entry, hfh {
    public final Object b;
    public Object c;
    public final /* synthetic */ j6x d;

    public i6x(j6x j6xVar) {
        this.d = j6xVar;
        Map.Entry entry = j6xVar.e;
        entry.getClass();
        this.b = entry.getKey();
        Map.Entry entry2 = j6xVar.e;
        entry2.getClass();
        this.c = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        j6x j6xVar = this.d;
        sqw sqwVar = j6xVar.b;
        if (sqwVar.b().d != j6xVar.d) {
            b31.c();
            return null;
        }
        Object obj2 = this.c;
        sqwVar.put(this.b, obj);
        this.c = obj;
        return obj2;
    }
}
