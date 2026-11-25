package defpackage;

import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j3o implements v6l {
    public static volatile OkHttpClient c;
    public final /* synthetic */ byte a;
    public final Object b;

    public j3o(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new ykg((byte) 9);
                break;
            default:
                this.b = new hw5();
                break;
        }
    }

    @Override // defpackage.v6l
    public final u6l a(pl40 pl40Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new vq3((OkHttpClient) obj, (byte) 3);
            case 1:
                return new vq3((hw5) obj, (byte) 1);
            default:
                return new p4g((ykg) obj);
        }
    }

    public j3o(OkHttpClient okHttpClient) {
        this.a = (byte) 0;
        this.b = okHttpClient;
    }
}
