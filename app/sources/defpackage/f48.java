package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f48 implements o61 {
    public final /* synthetic */ byte a;
    public final Object b;

    public f48(p28 p28Var) {
        this.a = (byte) 1;
        this.b = p28Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        byte b2 = 3;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return new fz7((p28) obj2, (byte) 2);
            case 1:
                return new s18((p28) obj2, (byte) 1);
            case 2:
                return new iy7((p28) obj2, b2);
            case 3:
                return new jy7((p28) obj2, b2);
            default:
                return new kx50((z28) obj2, HttpConstants.CR);
        }
    }

    public /* synthetic */ f48(p28 p28Var, p61 p61Var, byte b) {
        this.a = b;
        this.b = p28Var;
    }

    public f48(p28 p28Var, z28 z28Var) {
        this.a = (byte) 4;
        this.b = z28Var;
    }
}
