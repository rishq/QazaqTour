package defpackage;

import java.util.AbstractMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k0s extends n0s {
    public final /* synthetic */ o0s c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0s(o0s o0sVar) {
        super(o0sVar);
        this.c = o0sVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry.getKey() == null) {
            return false;
        }
        Object key = entry.getKey();
        o0s o0sVar = this.c;
        int iA = o0sVar.a(key);
        if (iA == -1) {
            return false;
        }
        return o0sVar.b.get(iA + 1).equals(entry.getValue());
    }

    @Override // defpackage.n0s
    public final Object d(int i) {
        List list = this.c.b;
        return new AbstractMap.SimpleImmutableEntry(list.get(i), list.get(i + 1));
    }
}
