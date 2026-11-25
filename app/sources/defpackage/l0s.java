package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l0s extends n0s {
    public final /* synthetic */ byte c;
    public final /* synthetic */ o0s d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0s(o0s o0sVar, byte b) {
        super(o0sVar);
        this.c = b;
        this.d = o0sVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.c;
        o0s o0sVar = this.d;
        switch (b) {
            case 0:
                return o0sVar.containsKey(obj);
            default:
                return o0sVar.containsValue(obj);
        }
    }

    @Override // defpackage.n0s
    public final Object d(int i) {
        byte b = this.c;
        o0s o0sVar = this.d;
        switch (b) {
            case 0:
                return o0sVar.b.get(i);
            default:
                return o0sVar.b.get(i + 1);
        }
    }
}
