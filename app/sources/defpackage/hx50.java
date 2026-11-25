package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hx50 implements lr60 {
    public static final hx50 b = new hx50(0);
    public static final hx50 c = new hx50(1);
    public static final hx50 d = new hx50(2);
    public static final hx50 e = new hx50(3);
    public static final hx50 f = new hx50(4);
    public static final hx50 g = new hx50(5);
    public static final hx50 h = new hx50(6);
    public static final hx50 i = new hx50(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ hx50(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x003f A[PHI: r0
  0x003f: PHI (r0v1 char) = (r0v0 char), (r0v2 char) binds: [B:30:0x002e, B:34:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.lr60
    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                return yw50.zza(i2) != null;
            case 1:
                return cx50.zza(i2) != null;
            case 2:
                return gy50.zza(i2) != null;
            case 3:
                return hy50.zza(i2) != null;
            case 4:
                char c2 = 1;
                if (i2 != 0) {
                    char c3 = 2;
                    if (i2 != 1) {
                        c2 = 3;
                        if (i2 != 2) {
                            c3 = 4;
                            if (i2 != 3) {
                                c2 = 5;
                                if (i2 != 4) {
                                    c2 = i2 != 5 ? (char) 0 : (char) 6;
                                }
                            } else {
                                c2 = c3;
                            }
                        }
                    } else {
                        c2 = c3;
                    }
                }
                return c2 != 0;
            case 5:
                char c4 = 1;
                if (i2 != 0) {
                    c4 = i2 != 1 ? (char) 0 : (char) 2;
                }
                return c4 != 0;
            case 6:
                char c5 = 1;
                if (i2 != 1) {
                    c5 = 2;
                    if (i2 != 2) {
                        c5 = 0;
                    }
                }
                return c5 != 0;
            default:
                return m760.zza(i2) != null;
        }
    }
}
