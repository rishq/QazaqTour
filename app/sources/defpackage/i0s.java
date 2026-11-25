package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i0s extends df1 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ ykg e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0s(ykg ykgVar, byte b) {
        super((byte) 4);
        this.d = b;
        this.e = ykgVar;
    }

    @Override // defpackage.df1
    public final void o0(String[] strArr) {
        byte b = this.d;
        ykg ykgVar = this.e;
        switch (b) {
            case 0:
                if (strArr == null) {
                    k530.l("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((j0s) ykgVar.c).e = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    k530.l("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((j0s) ykgVar.c).f = strArr;
                }
                break;
        }
    }
}
