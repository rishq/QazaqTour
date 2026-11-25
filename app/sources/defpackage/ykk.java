package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ykk extends v3 {
    public final /* synthetic */ byte c = 0;
    public final Object d;

    public ykk(List list) {
        list.getClass();
        this.d = list;
    }

    @Override // defpackage.x1, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.c) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.x1
    public final int d() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((alk) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                String strGroup = ((alk) obj).a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(pz4.E(i, this));
        }
    }

    @Override // defpackage.v3, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.c) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.v3, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.c) {
            case 1:
                return new eet(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.v3, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.c) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.v3, java.util.List
    public ListIterator listIterator() {
        switch (this.c) {
            case 1:
                return new eet(this, 0);
            default:
                return super.listIterator();
        }
    }

    public ykk(alk alkVar) {
        this.d = alkVar;
    }

    @Override // defpackage.v3, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.c) {
            case 1:
                return new eet(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
