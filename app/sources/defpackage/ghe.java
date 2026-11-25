package defpackage;

import androidx.health.platform.client.proto.l;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ghe implements n1l {
    public static final ghe b = new ghe(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ ghe(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.n1l
    public final gzr a(Class cls) {
        switch (this.a) {
            case 0:
                if (!l.class.isAssignableFrom(cls)) {
                    k530.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (gzr) l.e(cls.asSubclass(l.class)).d(vhe.BUILD_MESSAGE_INFO);
                } catch (Exception e) {
                    rbc.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.n1l
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return l.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
