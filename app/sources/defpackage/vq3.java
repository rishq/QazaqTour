package defpackage;

import java.io.File;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vq3 implements u6l {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ vq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.u6l
    public final s6l a(Object obj, int i, int i2, bbo bboVar) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new s6l(new jgn(bArr), new prk(bArr, (uq3) obj2, (byte) 1));
            case 1:
                return new s6l(new jgn(obj), new prk(obj.toString(), (hw5) obj2));
            case 2:
                File file = (File) obj;
                return new s6l(new jgn(file), new qwc((byte) 0, file, (rwc) obj2));
            default:
                q0f q0fVar = (q0f) obj;
                return new s6l(q0fVar, new i3o((OkHttpClient) obj2, q0fVar));
        }
    }

    @Override // defpackage.u6l
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            case 2:
                return true;
            default:
                return true;
        }
    }
}
