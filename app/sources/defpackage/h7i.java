package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h7i {
    public static j7i a(k7i k7iVar) {
        k7iVar.getClass();
        int i = g7i.a[k7iVar.ordinal()];
        if (i == 1) {
            return j7i.ON_DESTROY;
        }
        if (i == 2) {
            return j7i.ON_STOP;
        }
        if (i != 3) {
            return null;
        }
        return j7i.ON_PAUSE;
    }

    public static j7i b(k7i k7iVar) {
        k7iVar.getClass();
        int i = g7i.a[k7iVar.ordinal()];
        if (i == 1) {
            return j7i.ON_START;
        }
        if (i == 2) {
            return j7i.ON_RESUME;
        }
        if (i != 5) {
            return null;
        }
        return j7i.ON_CREATE;
    }

    public static j7i c(k7i k7iVar) {
        k7iVar.getClass();
        int i = g7i.a[k7iVar.ordinal()];
        if (i == 1) {
            return j7i.ON_CREATE;
        }
        if (i == 2) {
            return j7i.ON_START;
        }
        if (i != 3) {
            return null;
        }
        return j7i.ON_RESUME;
    }
}
