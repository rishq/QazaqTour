package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u38 implements o61 {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final m18 c;

    public /* synthetic */ u38(p28 p28Var, m18 m18Var, byte b) {
        this.a = b;
        this.b = p28Var;
        this.c = m18Var;
    }

    @Override // defpackage.o61
    public final p61 a(Object obj) {
        byte b = this.a;
        m18 m18Var = this.c;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                return new o38(p28Var, m18Var, new vo5());
            default:
                return new gw7(p28Var, m18Var);
        }
    }
}
