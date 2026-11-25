package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jc20 extends fuk {
    public static final jc20 d = new jc20("must have no value parameters", 0);
    public static final jc20 e = new jc20("must have a single value parameter", 1);
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc20(String str, byte b) {
        super(str, (byte) 1);
        this.c = b;
    }

    @Override // defpackage.ej4
    public final boolean b(n6h n6hVar) {
        switch (this.c) {
            case 0:
                return n6hVar.x().isEmpty();
            case 1:
                return n6hVar.x().size() == 1;
            default:
                return n6hVar.x().size() == 2;
        }
    }
}
