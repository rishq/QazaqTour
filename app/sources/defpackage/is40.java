package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class is40 implements j850 {
    public static final is40 b = new is40(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ is40(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.j850
    public final ud50 d(Class cls) {
        switch (this.a) {
            case 0:
                if (!mu40.class.isAssignableFrom(cls)) {
                    k530.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (ud50) mu40.e(cls.asSubclass(mu40.class)).c(3, null);
                } catch (Exception e) {
                    rbc.i("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.j850
    public final boolean e(Class cls) {
        switch (this.a) {
            case 0:
                return mu40.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
