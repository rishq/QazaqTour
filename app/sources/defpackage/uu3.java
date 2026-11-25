package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uu3 extends j52 {
    public int h;

    @Override // defpackage.obw, java.util.Map
    public final void clear() {
        this.h = 0;
        super.clear();
    }

    @Override // defpackage.obw, java.util.Map
    public final int hashCode() {
        int i = this.h;
        if (i != 0) {
            return i;
        }
        int iHashCode = super.hashCode();
        this.h = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.obw
    public final void i(obw obwVar) {
        this.h = 0;
        super.i(obwVar);
    }

    @Override // defpackage.obw
    public final Object j(int i) {
        this.h = 0;
        return super.j(i);
    }

    @Override // defpackage.obw
    public final Object k(int i, Object obj) {
        this.h = 0;
        return super.k(i, obj);
    }

    @Override // defpackage.obw, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.h = 0;
        return super.put(obj, obj2);
    }
}
