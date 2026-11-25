package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s28 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final ko40 c;

    public /* synthetic */ s28(p28 p28Var, ko40 ko40Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = ko40Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        ko40 ko40Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new xz7(p28Var, ko40Var, new ypu((byte) 5), new vo5());
            default:
                return new xz7(p28Var, ko40Var, new usu((byte) 7), new vo5());
        }
    }
}
