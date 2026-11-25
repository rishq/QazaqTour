package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class e4 implements Iterator {
    public final /* synthetic */ byte b;
    public final Iterator c;
    public Object d;
    public final /* synthetic */ Object e;

    public e4(n4 n4Var, byte b) {
        this.b = (byte) 5;
        this.e = n4Var;
        Collection collection = n4Var.d;
        this.d = collection;
        this.c = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        n4 n4Var = (n4) this.e;
        n4Var.f();
        if (n4Var.d == ((Collection) this.d)) {
            return;
        }
        b31.c();
    }

    public void b() {
        n4 n4Var = (n4) this.e;
        n4Var.l();
        if (n4Var.d == ((Collection) this.d)) {
            return;
        }
        b31.c();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                a();
                break;
            case 3:
                break;
            case 4:
                break;
            default:
                b();
                break;
        }
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        Object obj = this.e;
        Iterator it = this.c;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.d = (Collection) entry.getValue();
                return ((f4) obj).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.d = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            case 3:
                Map.Entry entry3 = (Map.Entry) it.next();
                this.d = (Collection) entry3.getValue();
                return ((f4) obj).b(entry3);
            case 4:
                Map.Entry entry4 = (Map.Entry) it.next();
                this.d = entry4;
                return entry4.getKey();
            default:
                b();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.b;
        Object obj = this.e;
        Iterator it = this.c;
        switch (b) {
            case 0:
                ln1.E("no calls to next() since the last call to remove()", ((Collection) this.d) != null);
                it.remove();
                ((wfl) ((f4) obj).f).f -= ((Collection) this.d).size();
                ((Collection) this.d).clear();
                this.d = null;
                break;
            case 1:
                ln1.E("no calls to next() since the last call to remove()", ((Map.Entry) this.d) != null);
                Collection collection = (Collection) ((Map.Entry) this.d).getValue();
                it.remove();
                ((g4) obj).d.f -= collection.size();
                collection.clear();
                this.d = null;
                break;
            case 2:
                it.remove();
                n4 n4Var = (n4) obj;
                ((wfl) n4Var.g).f--;
                n4Var.k();
                break;
            case 3:
                oz50.o("no calls to next() since the last call to remove()", ((Collection) this.d) != null);
                it.remove();
                ((c260) ((f4) obj).f).f -= ((Collection) this.d).size();
                ((Collection) this.d).clear();
                this.d = null;
                break;
            case 4:
                oz50.o("no calls to next() since the last call to remove()", ((Map.Entry) this.d) != null);
                Collection collection2 = (Collection) ((Map.Entry) this.d).getValue();
                it.remove();
                ((n060) obj).d.f -= collection2.size();
                collection2.clear();
                this.d = null;
                break;
            default:
                it.remove();
                n4 n4Var2 = (n4) obj;
                ((c260) n4Var2.g).f--;
                n4Var2.n();
                break;
        }
    }

    public /* synthetic */ e4(AbstractSet abstractSet, Iterator it, byte b) {
        this.b = b;
        this.c = it;
        this.e = abstractSet;
    }

    public e4(f4 f4Var, byte b) {
        this.b = (byte) 3;
        this.e = f4Var;
        this.c = f4Var.c.entrySet().iterator();
    }

    public e4(n4 n4Var, ListIterator listIterator, byte b) {
        this.b = (byte) 5;
        this.e = n4Var;
        this.d = n4Var.d;
        this.c = listIterator;
    }

    public e4(n4 n4Var) {
        Iterator it;
        this.b = (byte) 2;
        this.e = n4Var;
        Collection collection = n4Var.d;
        this.d = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.c = it;
    }

    public e4(n4 n4Var, ListIterator listIterator) {
        this.b = (byte) 2;
        this.e = n4Var;
        this.d = n4Var.d;
        this.c = listIterator;
    }

    public e4(f4 f4Var) {
        this.b = (byte) 0;
        this.e = f4Var;
        this.c = f4Var.c.entrySet().iterator();
    }
}
