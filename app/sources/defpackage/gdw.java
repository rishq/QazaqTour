package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gdw implements dor {
    public static final Object c = new Object();
    public volatile dor a;
    public volatile Object b;

    public static dor a(dor dorVar) {
        if ((dorVar instanceof gdw) || (dorVar instanceof il9)) {
            return dorVar;
        }
        dorVar.getClass();
        gdw gdwVar = new gdw();
        gdwVar.b = c;
        gdwVar.a = dorVar;
        return gdwVar;
    }

    @Override // defpackage.eor
    public final Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        dor dorVar = this.a;
        if (dorVar == null) {
            return this.b;
        }
        Object obj2 = dorVar.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
