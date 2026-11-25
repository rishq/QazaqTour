package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jkw extends AbstractMap {
    public static final /* synthetic */ int h = 0;
    public final byte b;
    public List c = Collections.EMPTY_LIST;
    public Map d;
    public boolean e;
    public volatile wkw f;
    public Map g;

    /* JADX WARN: Multi-variable type inference failed */
    public jkw(int i) {
        this.b = i;
        Map map = Collections.EMPTY_MAP;
        this.d = map;
        this.g = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.c.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((qkw) this.c.get(i3)).b);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((qkw) this.c.get(i4)).b);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((qkw) this.c.get(i3)).b);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.e) {
            lr6.p();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.c.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.c.isEmpty()) {
            this.c.clear();
        }
        if (this.d.isEmpty()) {
            return;
        }
        this.d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.d.containsKey(comparable);
    }

    public final Iterable e() {
        return this.d.isEmpty() ? khg.j : this.d.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f == null) {
            this.f = new wkw((AbstractMap) this, (byte) 0);
        }
        return this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jkw)) {
            return super.equals(obj);
        }
        jkw jkwVar = (jkw) obj;
        int size = size();
        if (size == jkwVar.size()) {
            int size2 = this.c.size();
            if (size2 != jkwVar.c.size()) {
                return ((AbstractSet) entrySet()).equals(jkwVar.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(jkwVar.c(i))) {
                }
            }
            if (size2 != size) {
                return this.d.equals(jkwVar.d);
            }
            return true;
        }
        return false;
    }

    public final SortedMap g() {
        b();
        if (this.d.isEmpty() && !(this.d instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.d = treeMap;
            this.g = treeMap.descendingMap();
        }
        return (SortedMap) this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((qkw) this.c.get(iA)).c : this.d.get(comparable);
    }

    public final Object h(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((qkw) this.c.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.c.isEmpty();
        byte b = this.b;
        if (zIsEmpty && !(this.c instanceof ArrayList)) {
            this.c = new ArrayList(b);
        }
        int i = -(iA + 1);
        if (i >= b) {
            return g().put(comparable, obj);
        }
        if (this.c.size() == b) {
            qkw qkwVar = (qkw) this.c.remove(b - 1);
            g().put(qkwVar.b, qkwVar.c);
        }
        this.c.add(i, new qkw(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.c.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((qkw) this.c.get(i)).hashCode();
        }
        return this.d.size() > 0 ? this.d.hashCode() + iHashCode : iHashCode;
    }

    public final Object i(int i) {
        b();
        Object obj = ((qkw) this.c.remove(i)).c;
        if (!this.d.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            List list = this.c;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new qkw(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object put(Object obj, Object obj2) {
        if (obj == null) {
            return h(null, obj2);
        }
        rbc.f();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return i(iA);
        }
        if (this.d.isEmpty()) {
            return null;
        }
        return this.d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d.size() + this.c.size();
    }
}
