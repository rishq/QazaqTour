package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ocd extends pcd {
    public final /* synthetic */ byte e;
    public final /* synthetic */ scd f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ocd(scd scdVar, byte b) {
        super(scdVar);
        this.e = b;
        this.f = scdVar;
    }

    @Override // defpackage.pcd
    public final float a() {
        float f;
        float f2;
        byte b = this.e;
        scd scdVar = this.f;
        switch (b) {
            case 0:
                f = scdVar.h;
                f2 = scdVar.i;
                break;
            case 1:
                f = scdVar.h;
                f2 = scdVar.j;
                break;
            default:
                return scdVar.h;
        }
        return f + f2;
    }
}
