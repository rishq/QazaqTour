package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dy7 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final j18 c;

    public /* synthetic */ dy7(p28 p28Var, j18 j18Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = j18Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        j18 j18Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new ko40(p28Var, j18Var);
            default:
                return new ftg(p28Var, j18Var);
        }
    }
}
