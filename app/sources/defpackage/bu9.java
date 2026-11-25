package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bu9 extends s39 {
    public final /* synthetic */ s39 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu9(s39 s39Var) {
        super((byte) 14);
        this.g = s39Var;
    }

    @Override // defpackage.s39
    public final Object D(dmj dmjVar) {
        Float f = (Float) this.g.D(dmjVar);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
