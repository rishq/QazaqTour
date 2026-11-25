package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ds7 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3t b;
    public final /* synthetic */ lce c;

    public /* synthetic */ ds7(i3t i3tVar, lce lceVar, byte b) {
        this.a = b;
        this.b = i3tVar;
        this.c = lceVar;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        lce lceVar = this.c;
        i3t i3tVar = this.b;
        switch (b) {
            case 0:
                return new b9e(spuVar, i3tVar, lceVar);
            case 1:
                return new b9e(spuVar, i3tVar, lceVar);
            default:
                return new ixx(spuVar, i3tVar, lceVar);
        }
    }
}
