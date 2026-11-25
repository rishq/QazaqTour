package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class chl implements Iterator, efh {
    public final /* synthetic */ byte b;
    public int c;
    public Object d;
    public final Object e;

    public chl(qhl qhlVar) {
        this.b = (byte) 1;
        this.e = qhlVar;
        this.c = -1;
        this.d = slv.a(new phl(qhlVar, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((olv) this.d).hasNext();
            case 1:
                return ((olv) this.d).hasNext();
            case 2:
                return this.c < ((Map) obj).size();
            case 3:
                ugx ugxVar = (ugx) obj;
                Iterator it = (Iterator) this.d;
                while (this.c < ugxVar.b && it.hasNext()) {
                    it.next();
                    this.c++;
                }
                return this.c < ugxVar.c && it.hasNext();
            default:
                return ((Iterator) this.d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        byte b = this.b;
        Object obj = null;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((olv) this.d).next();
            case 1:
                return ((olv) this.d).next();
            case 2:
                if (hasNext()) {
                    obj = this.d;
                    this.c++;
                    Object obj3 = ((Map) obj2).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException(d6e.n("Hash code of an element (", ") has changed after it was added to the persistent set.", obj));
                    }
                    this.d = ((fei) obj3).b;
                } else {
                    ea20.f();
                }
                return obj;
            case 3:
                ugx ugxVar = (ugx) obj2;
                Iterator it = (Iterator) this.d;
                while (this.c < ugxVar.b && it.hasNext()) {
                    it.next();
                    this.c++;
                }
                int i = this.c;
                if (i < ugxVar.c) {
                    this.c = i + 1;
                    return it.next();
                }
                ea20.f();
                return null;
            default:
                nl6 nl6Var = (nl6) ((qay) obj2).c;
                int i2 = this.c;
                this.c = i2 + 1;
                if (i2 >= 0) {
                    return nl6Var.invoke(Integer.valueOf(i2), ((Iterator) this.d).next());
                }
                iz4.p();
                throw null;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        byte b = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                int i = this.c;
                if (i != -1) {
                    ((dhl) obj).c.k(i);
                    this.c = -1;
                    return;
                }
                return;
            case 1:
                int i2 = this.c;
                if (i2 != -1) {
                    ((qhl) obj).c.m(i2);
                    this.c = -1;
                    return;
                }
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public chl(qay qayVar) {
        this.b = (byte) 4;
        this.e = qayVar;
        this.d = new r6d((s6d) qayVar.b);
    }

    public chl(ugx ugxVar) {
        this.b = (byte) 3;
        this.e = ugxVar;
        this.d = ugxVar.a.iterator();
    }

    public chl(Object obj, Map map) {
        this.b = (byte) 2;
        this.d = obj;
        this.e = map;
    }

    public chl(dhl dhlVar) {
        this.b = (byte) 0;
        this.e = dhlVar;
        this.c = -1;
        this.d = slv.a(new bhl(dhlVar, this, null));
    }
}
