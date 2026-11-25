package defpackage;

import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j6x implements Iterator, efh {
    public final sqw b;
    public final Iterator c;
    public int d;
    public Map.Entry e;
    public Map.Entry f;
    public final /* synthetic */ byte g;

    public j6x(sqw sqwVar, Iterator it, byte b) {
        this.g = b;
        this.b = sqwVar;
        this.c = it;
        this.d = sqwVar.b().d;
        a();
    }

    public final void a() {
        this.e = this.f;
        Iterator it = this.c;
        this.f = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.g) {
            case 0:
                a();
                if (this.e != null) {
                    return new i6x(this);
                }
                ea20.q();
                return null;
            case 1:
                Map.Entry entry = this.f;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                ea20.q();
                return null;
            default:
                Map.Entry entry2 = this.f;
                if (entry2 != null) {
                    a();
                    return entry2.getValue();
                }
                ea20.q();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        sqw sqwVar = this.b;
        if (sqwVar.b().d != this.d) {
            b31.c();
            return;
        }
        Map.Entry entry = this.e;
        if (entry == null) {
            ea20.q();
            return;
        }
        sqwVar.remove(entry.getKey());
        this.e = null;
        Unit unit = Unit.a;
        this.d = sqwVar.b().d;
    }
}
