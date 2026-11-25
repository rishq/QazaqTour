package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class euk extends fuk {
    public static final euk d = new euk("must be a member function", 0);
    public static final euk e = new euk("must be a member or an extension function", 1);
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ euk(String str, byte b) {
        super(str, (byte) 0);
        this.c = b;
    }

    @Override // defpackage.ej4
    public final boolean b(n6h n6hVar) {
        switch (this.c) {
            case 0:
                return n6hVar.l != null;
            default:
                return (n6hVar.l == null && n6hVar.k == null) ? false : true;
        }
    }
}
