package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x6n extends nu8 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x6n(vcw vcwVar, byte b) {
        super(vcwVar);
        this.d = b;
    }

    @Override // defpackage.mu8, defpackage.vmh
    public final boolean d0() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mu8
    public final mu8 o0(vcw vcwVar) {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.d) {
            case 0:
                return new x6n(vcwVar, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            default:
                return new x6n(vcwVar, z, (byte) 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x6n(vcw vcwVar, boolean z, byte b) {
        super(vcwVar);
        this.d = b;
    }
}
