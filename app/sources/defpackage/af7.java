package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class af7 extends jkr {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af7(kf7 kf7Var) {
        super(kf7Var, vbh.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1);
        this.b = (byte) 0;
    }

    @Override // defpackage.jkr, defpackage.zfh
    public final Object get() {
        switch (this.b) {
            case 0:
                return this.receiver.getClass();
            case 1:
                return ((zs5) ((xs5) this.receiver)).a();
            case 2:
                return ((w5x) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af7(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af7(gcj gcjVar) {
        super(gcjVar, yg8.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        this.b = (byte) 3;
    }
}
