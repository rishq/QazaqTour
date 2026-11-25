package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class be4 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hqw c;

    public /* synthetic */ be4(hqw hqwVar, byte b) {
        this.b = b;
        this.c = hqwVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        hqw hqwVar = this.c;
        switch (b) {
            case 0:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                b96 b96Var = (b96) obj3;
                ookVar.getClass();
                znkVar.getClass();
                int iG = hqwVar.g();
                int iG2 = b96.g(b96Var.a);
                jdq jdqVarS = znkVar.S(b96.a(b96Var.a, 0, 0, iG > iG2 ? iG2 : iG, 0, 11));
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 1));
            default:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(2075972056);
                o7l o7lVarG = phw.g(o7lVar, ((j39) wceVar.n(lm5.h)).p0(hqwVar.g()));
                wceVar.w(false);
                return o7lVarG;
        }
    }
}
