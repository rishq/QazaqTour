package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class hgu implements Iterable {
    public egu b;
    public egu c;
    public final WeakHashMap d = new WeakHashMap();
    public int e = 0;

    public egu d(Object obj) {
        egu eguVar = this.b;
        while (eguVar != null && !eguVar.b.equals(obj)) {
            eguVar = eguVar.d;
        }
        return eguVar;
    }

    public final boolean equals(Object obj) {
        dgu dguVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hgu)) {
            return false;
        }
        hgu hguVar = (hgu) obj;
        if (this.e != hguVar.e) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = hguVar.iterator();
        while (true) {
            dguVar = (dgu) it;
            if (!dguVar.hasNext()) {
                break;
            }
            dgu dguVar2 = (dgu) it2;
            if (!dguVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) dguVar.next();
            Object next = dguVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (dguVar.hasNext() || ((dgu) it2).hasNext()) ? false : true;
    }

    public Object f(Object obj) {
        egu eguVarD = d(obj);
        if (eguVarD == null) {
            return null;
        }
        this.e--;
        WeakHashMap weakHashMap = this.d;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ggu) it.next()).a(eguVarD);
            }
        }
        egu eguVar = eguVarD.e;
        egu eguVar2 = eguVarD.d;
        if (eguVar != null) {
            eguVar.d = eguVar2;
        } else {
            this.b = eguVar2;
        }
        egu eguVar3 = eguVarD.d;
        if (eguVar3 != null) {
            eguVar3.e = eguVar;
        } else {
            this.c = eguVar;
        }
        eguVarD.d = null;
        eguVarD.e = null;
        return eguVarD.c;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            dgu dguVar = (dgu) it;
            if (!dguVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) dguVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        dgu dguVar = new dgu(this.b, this.c, (byte) 0);
        this.d.put(dguVar, Boolean.FALSE);
        return dguVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            dgu dguVar = (dgu) it;
            if (!dguVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) dguVar.next()).toString());
            if (dguVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
