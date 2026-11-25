package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g9h implements vaa {
    public static final e9h g;
    public static final e9h h;
    public final HashMap b;
    public final HashMap c;
    public final d9h d;
    public boolean e;
    public static final d9h f = new d9h((byte) 0);
    public static final f9h i = new f9h();

    /* JADX WARN: Type inference failed for: r0v1, types: [e9h] */
    /* JADX WARN: Type inference failed for: r0v2, types: [e9h] */
    static {
        final byte b = 0;
        g = new cc20() { // from class: e9h
            @Override // defpackage.raa
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((dc20) obj2).b((String) obj);
                        break;
                    default:
                        ((dc20) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        h = new cc20() { // from class: e9h
            @Override // defpackage.raa
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((dc20) obj2).b((String) obj);
                        break;
                    default:
                        ((dc20) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public g9h() {
        HashMap map = new HashMap();
        this.b = map;
        HashMap map2 = new HashMap();
        this.c = map2;
        this.d = f;
        this.e = false;
        map2.put(String.class, g);
        map.remove(String.class);
        map2.put(Boolean.class, h);
        map.remove(Boolean.class);
        map2.put(Date.class, i);
        map.remove(Date.class);
    }

    public final vaa a(Class cls, fgn fgnVar) {
        this.b.put(cls, fgnVar);
        this.c.remove(cls);
        return this;
    }
}
