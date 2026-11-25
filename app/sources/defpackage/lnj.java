package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lnj extends x0 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lnj(byte b) {
        super((byte) 5);
        this.d = b;
    }

    public final gvq V1() {
        switch (this.d) {
            case 0:
                return new knj(this);
            default:
                return new lhw(this);
        }
    }
}
