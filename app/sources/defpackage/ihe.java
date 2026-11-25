package defpackage;

import androidx.datastore.preferences.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihe implements p1l {
    public static final ihe b = new ihe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ihe(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.p1l
    public final izr a(Class cls) {
        switch (this.a) {
            case 0:
                if (!e.class.isAssignableFrom(cls)) {
                    k530.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (izr) e.c(cls.asSubclass(e.class)).b(xhe.BUILD_MESSAGE_INFO);
                } catch (Exception e) {
                    rbc.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.p1l
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
