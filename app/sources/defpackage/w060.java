package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w060 extends ic5 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ c160 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w060(c160 c160Var, byte b) {
        super(c160Var);
        this.g = b;
        this.h = c160Var;
    }

    @Override // defpackage.ic5
    public final Object b(int i) {
        byte b = this.g;
        c160 c160Var = this.h;
        switch (b) {
            case 0:
                Object obj = c160.k;
                return c160Var.b()[i];
            case 1:
                return new b160(c160Var, i);
            default:
                Object obj2 = c160.k;
                return c160Var.c()[i];
        }
    }
}
