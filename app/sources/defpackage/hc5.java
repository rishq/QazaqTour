package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hc5 extends AbstractSet {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kc5 c;

    public /* synthetic */ hc5(kc5 kc5Var, byte b) {
        this.b = b;
        this.c = kc5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.b;
        kc5 kc5Var = this.c;
        switch (b) {
            case 0:
                kc5Var.clear();
                break;
            default:
                kc5Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        kc5 kc5Var = this.c;
        switch (b) {
            case 0:
                Map mapB = kc5Var.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = kc5Var.e(entry.getKey());
                    if (iE != -1 && z7j.C(kc5Var.m()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return kc5Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.b;
        kc5 kc5Var = this.c;
        switch (b) {
            case 0:
                Map mapB = kc5Var.b();
                return mapB != null ? mapB.entrySet().iterator() : new gc5(kc5Var, (byte) 1);
            default:
                Map mapB2 = kc5Var.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new gc5(kc5Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.b;
        kc5 kc5Var = this.c;
        switch (b) {
            case 0:
                Map mapB = kc5Var.b();
                if (mapB != null) {
                    return mapB.entrySet().remove(obj);
                }
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (kc5Var.i()) {
                    return false;
                }
                int iC = kc5Var.c();
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = kc5Var.b;
                Objects.requireNonNull(obj2);
                int iS = gn1.S(key, value, iC, obj2, kc5Var.k(), kc5Var.l(), kc5Var.m());
                if (iS == -1) {
                    return false;
                }
                kc5Var.h(iS, iC);
                kc5Var.g--;
                kc5Var.f += 32;
                return true;
            default:
                Map mapB2 = kc5Var.b();
                if (mapB2 != null) {
                    return mapB2.keySet().remove(obj);
                }
                return kc5Var.j(obj) != kc5.k;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        kc5 kc5Var = this.c;
        switch (b) {
            case 0:
                break;
        }
        return kc5Var.size();
    }
}
