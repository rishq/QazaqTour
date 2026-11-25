package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dor b;

    public /* synthetic */ z18(dor dorVar, byte b) {
        this.a = b;
        this.b = dorVar;
    }

    public final aot a(Long l) {
        byte b = this.a;
        dor dorVar = this.b;
        switch (b) {
            case 0:
                return new aot((hz0) ((e08) dorVar).b.T2.get(), l);
            default:
                return new aot((hz0) ((k28) dorVar).b.T2.get(), l);
        }
    }
}
