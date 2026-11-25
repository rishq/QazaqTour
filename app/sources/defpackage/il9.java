package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class il9 implements dor, wvh {
    public static final Object c = new Object();
    public volatile dor a;
    public volatile Object b = c;

    public il9(dor dorVar) {
        this.a = dorVar;
    }

    public static wvh a(dor dorVar) {
        if (dorVar instanceof wvh) {
            return (wvh) dorVar;
        }
        dorVar.getClass();
        return new il9(dorVar);
    }

    public static dor b(dor dorVar) {
        dorVar.getClass();
        return dorVar instanceof il9 ? dorVar : new il9(dorVar);
    }

    @Override // defpackage.eor
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
