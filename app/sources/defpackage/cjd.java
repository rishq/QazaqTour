package defpackage;

import com.mapbox.common.location.GoogleDeviceLocationProvider;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cjd implements f7c, t3e, x3e, b5o {
    public final /* synthetic */ byte b;

    public /* synthetic */ cjd(m1e m1eVar) {
        this.b = (byte) 5;
    }

    public static /* synthetic */ void g(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 3:
                pnh pnhVar = (pnh) obj;
                return pnhVar.a + ": " + pnhVar.b;
            case 4:
            default:
                ((Throwable) obj).getClass();
                return new jvp();
            case 5:
                obj.getClass();
                return new kyi(obj);
            case 6:
                ((Throwable) obj).getClass();
                return Boolean.FALSE;
        }
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new djd()};
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        switch (this.b) {
            case 10:
                GoogleDeviceLocationProvider.removeLocationUpdates$lambda$10(exc);
                break;
            default:
                GoogleDeviceLocationProvider.requestLocationUpdates$lambda$8(exc);
                break;
        }
    }

    public /* synthetic */ cjd(byte b) {
        this.b = b;
    }
}
