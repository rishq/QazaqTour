package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class fuk implements ej4 {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ fuk(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // defpackage.ej4
    public final /* bridge */ String a(n6h n6hVar) {
        switch (this.a) {
            case 0:
                break;
        }
        return zi3.J(this, n6hVar);
    }

    @Override // defpackage.ej4
    public final String getDescription() {
        byte b = this.a;
        return this.b;
    }
}
