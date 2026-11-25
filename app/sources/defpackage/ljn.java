package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ljn extends ddw {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ ljn(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.ddw
    public final void k(hfw hfwVar) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((qgn) obj2).b(new ijn(hfwVar, obj));
                break;
            default:
                lgw[] lgwVarArr = (lgw[]) obj2;
                int length = lgwVarArr.length;
                if (length == 1) {
                    ((ddw) lgwVarArr[0]).j(new fzq(hfwVar, new hpk(this, (byte) 14), (byte) 21));
                } else {
                    tgw tgwVar = new tgw(hfwVar, length, (x3e) obj);
                    hfwVar.c(tgwVar);
                    for (int i = 0; i < length && !tgwVar.isDisposed(); i++) {
                        lgw lgwVar = lgwVarArr[i];
                        if (lgwVar == null) {
                            tgwVar.a(new NullPointerException("One of the sources is null"), i);
                        } else {
                            ((ddw) lgwVar).j(tgwVar.d[i]);
                        }
                    }
                }
                break;
        }
    }
}
