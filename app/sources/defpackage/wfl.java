package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wfl extends u4 implements Serializable {
    public transient Map e;
    public transient int f;
    public transient zrx g;

    public wfl(Map map) {
        ln1.w(map.isEmpty());
        this.e = map;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.g = (zrx) object;
        Object object2 = objectInputStream.readObject();
        Objects.requireNonNull(object2);
        Map map = (Map) object2;
        this.e = map;
        this.f = 0;
        for (Collection collection : map.values()) {
            ln1.w(!collection.isEmpty());
            this.f = collection.size() + this.f;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.g);
        objectOutputStream.writeObject(this.e);
    }

    @Override // defpackage.u4
    public final Map b() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new h4(this, (NavigableMap) this.e);
        }
        return map instanceof SortedMap ? new k4(this, (SortedMap) this.e) : new f4(this, this.e, (byte) 0);
    }

    @Override // defpackage.u4
    public final Set c() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new i4(this, (NavigableMap) this.e);
        }
        return map instanceof SortedMap ? new l4(this, (SortedMap) this.e) : new g4(this, this.e);
    }

    public final void d() {
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.e.clear();
        this.f = 0;
    }

    public final Collection e() {
        return (List) this.g.get();
    }
}
