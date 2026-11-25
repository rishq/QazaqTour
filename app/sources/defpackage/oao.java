package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oao {
    public final /* synthetic */ byte a;
    public final int b;
    public final int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oao(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (byte) 0);
        this.a = (byte) 0;
    }

    public void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        ekwVar.a(m13Var.c(0));
    }

    public rce b(m13 m13Var) {
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                String strA = tos.a.b(getClass()).A();
                return strA == null ? "" : strA;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ oao(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }
}
