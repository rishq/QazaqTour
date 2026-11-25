package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x060 extends AbstractSet {
    public final /* synthetic */ byte b;
    public final /* synthetic */ c160 c;

    public /* synthetic */ x060(c160 c160Var, byte b) {
        this.b = b;
        this.c = c160Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.b;
        c160 c160Var = this.c;
        switch (b) {
            case 0:
                c160Var.clear();
                break;
            default:
                c160Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        c160 c160Var = this.c;
        switch (b) {
            case 0:
                Map mapE = c160Var.e();
                if (mapE != null) {
                    return mapE.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iJ = c160Var.j(entry.getKey());
                    if (iJ != -1 && mz50.k(c160Var.c()[iJ], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return c160Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.b;
        c160 c160Var = this.c;
        switch (b) {
            case 0:
                Map mapE = c160Var.e();
                return mapE != null ? mapE.entrySet().iterator() : new w060(c160Var, (byte) 1);
            default:
                Map mapE2 = c160Var.e();
                return mapE2 != null ? mapE2.keySet().iterator() : new w060(c160Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.b;
        c160 c160Var = this.c;
        switch (b) {
            case 0:
                Map mapE = c160Var.e();
                if (mapE != null) {
                    return mapE.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c160Var.h()) {
                        int i = c160Var.i();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c160Var.b;
                        Objects.requireNonNull(obj2);
                        int iC = d160.c(key, value, i, obj2, c160Var.a(), c160Var.b(), c160Var.c());
                        if (iC != -1) {
                            c160Var.g(iC, i);
                            c160Var.g--;
                            c160Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map mapE2 = c160Var.e();
                if (mapE2 != null) {
                    return mapE2.keySet().remove(obj);
                }
                return c160Var.l(obj) != c160.k;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        c160 c160Var = this.c;
        switch (b) {
            case 0:
                break;
        }
        return c160Var.size();
    }
}
