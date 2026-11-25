package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e26 implements v0k {
    public final e6x b;
    public final g1s c;

    public e26(byte b) {
        switch (b) {
            case 1:
                e6x e6xVarO = al6.O(null);
                this.b = e6xVarO;
                this.c = oo3.s(e6xVarO);
                break;
            default:
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                e6x e6xVarO2 = al6.O(aaaVar);
                this.b = e6xVarO2;
                this.c = oo3.s(e6xVarO2);
                break;
        }
    }

    @Override // defpackage.v0k
    public void X2(String str, String str2) {
        e6x e6xVar;
        Object value;
        str.getClass();
        str2.getClass();
        do {
            e6xVar = this.b;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, new w0k(str, str2, null)));
    }

    @Override // defpackage.v0k
    public void w4(String str) {
        e6x e6xVar;
        Object value;
        if (str != null) {
            do {
                e6xVar = this.b;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, new x0k(str)));
        }
    }
}
