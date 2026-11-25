package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hhe implements o1l {
    public static final hhe b = new hhe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ hhe(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.o1l
    public final hzr a(Class cls) {
        switch (this.a) {
            case 0:
                if (!d.class.isAssignableFrom(cls)) {
                    k530.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (hzr) d.l(cls.asSubclass(d.class)).k(whe.BUILD_MESSAGE_INFO);
                } catch (Exception e) {
                    rbc.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.o1l
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return d.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
