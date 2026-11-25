package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ukw implements Iterator {
    public final /* synthetic */ byte b;
    public int c = -1;
    public boolean d;
    public Iterator e;
    public final /* synthetic */ AbstractMap f;

    public /* synthetic */ ukw(AbstractMap abstractMap, byte b) {
        this.b = b;
        this.f = abstractMap;
    }

    public final Iterator a() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        switch (b) {
            case 0:
                Iterator it = this.e;
                if (it != null) {
                    return it;
                }
                Iterator it2 = ((jkw) abstractMap).d.entrySet().iterator();
                this.e = it2;
                return it2;
            case 1:
                Iterator it3 = this.e;
                if (it3 != null) {
                    return it3;
                }
                Iterator it4 = ((kkw) abstractMap).d.entrySet().iterator();
                this.e = it4;
                return it4;
            default:
                Iterator it5 = this.e;
                if (it5 != null) {
                    return it5;
                }
                Iterator it6 = ((xkw) abstractMap).c.entrySet().iterator();
                this.e = it6;
                return it6;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        switch (b) {
            case 0:
                jkw jkwVar = (jkw) abstractMap;
                return this.c + 1 < jkwVar.c.size() || (!jkwVar.d.isEmpty() && a().hasNext());
            case 1:
                kkw kkwVar = (kkw) abstractMap;
                return this.c + 1 < kkwVar.c.size() || (!kkwVar.d.isEmpty() && a().hasNext());
            default:
                xkw xkwVar = (xkw) abstractMap;
                return this.c + 1 < xkwVar.b.size() || (!xkwVar.c.isEmpty() && a().hasNext());
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        switch (b) {
            case 0:
                this.d = true;
                int i = this.c + 1;
                this.c = i;
                jkw jkwVar = (jkw) abstractMap;
                return i < jkwVar.c.size() ? (Map.Entry) jkwVar.c.get(this.c) : (Map.Entry) a().next();
            case 1:
                this.d = true;
                int i2 = this.c + 1;
                this.c = i2;
                kkw kkwVar = (kkw) abstractMap;
                return i2 < kkwVar.c.size() ? (Map.Entry) kkwVar.c.get(this.c) : (Map.Entry) a().next();
            default:
                this.d = true;
                int i3 = this.c + 1;
                this.c = i3;
                xkw xkwVar = (xkw) abstractMap;
                return i3 < xkwVar.b.size() ? (Map.Entry) xkwVar.b.get(this.c) : (Map.Entry) a().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.b;
        AbstractMap abstractMap = this.f;
        switch (b) {
            case 0:
                jkw jkwVar = (jkw) abstractMap;
                if (!this.d) {
                    k530.f("remove() was called before next()");
                } else {
                    this.d = false;
                    int i = jkw.h;
                    jkwVar.b();
                    if (this.c >= jkwVar.c.size()) {
                        a().remove();
                    } else {
                        int i2 = this.c;
                        this.c = i2 - 1;
                        jkwVar.i(i2);
                    }
                }
                break;
            case 1:
                kkw kkwVar = (kkw) abstractMap;
                if (!this.d) {
                    k530.f("remove() was called before next()");
                } else {
                    this.d = false;
                    int i3 = kkw.h;
                    kkwVar.b();
                    if (this.c >= kkwVar.c.size()) {
                        a().remove();
                    } else {
                        int i4 = this.c;
                        this.c = i4 - 1;
                        kkwVar.i(i4);
                    }
                }
                break;
            default:
                xkw xkwVar = (xkw) abstractMap;
                if (!this.d) {
                    k530.f("remove() was called before next()");
                } else {
                    this.d = false;
                    int i5 = xkw.g;
                    xkwVar.b();
                    if (this.c >= xkwVar.b.size()) {
                        a().remove();
                    } else {
                        int i6 = this.c;
                        this.c = i6 - 1;
                        xkwVar.i(i6);
                    }
                }
                break;
        }
    }
}
