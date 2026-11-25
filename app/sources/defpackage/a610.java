package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a610 extends cvg {
    public final /* synthetic */ byte b = 0;

    public a610(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        vcw vcwVarH;
        vcw vcwVarH2;
        vcw vcwVarH3;
        vcw vcwVarH4;
        byte b = this.b;
        z9lVar.getClass();
        switch (b) {
            case 0:
                x9l x9lVarT = vbh.t(z9lVar, j2x.S);
                return (x9lVarT == null || (vcwVarH = x9lVarT.H()) == null) ? oua.c(mua.NOT_FOUND_UNSIGNED_TYPE, "UByte") : vcwVarH;
            case 1:
                x9l x9lVarT2 = vbh.t(z9lVar, j2x.U);
                return (x9lVarT2 == null || (vcwVarH2 = x9lVarT2.H()) == null) ? oua.c(mua.NOT_FOUND_UNSIGNED_TYPE, "UInt") : vcwVarH2;
            case 2:
                x9l x9lVarT3 = vbh.t(z9lVar, j2x.V);
                return (x9lVarT3 == null || (vcwVarH3 = x9lVarT3.H()) == null) ? oua.c(mua.NOT_FOUND_UNSIGNED_TYPE, "ULong") : vcwVarH3;
            default:
                x9l x9lVarT4 = vbh.t(z9lVar, j2x.T);
                return (x9lVarT4 == null || (vcwVarH4 = x9lVarT4.H()) == null) ? oua.c(mua.NOT_FOUND_UNSIGNED_TYPE, "UShort") : vcwVarH4;
        }
    }

    @Override // defpackage.z66
    public final String toString() {
        byte b = this.b;
        Object obj = this.a;
        switch (b) {
            case 0:
                return ((Number) obj).intValue() + ".toUByte()";
            case 1:
                return ((Number) obj).intValue() + ".toUInt()";
            case 2:
                return ((Number) obj).longValue() + ".toULong()";
            default:
                return ((Number) obj).intValue() + ".toUShort()";
        }
    }

    public a610(short s) {
        super(Short.valueOf(s));
    }

    public a610(int i) {
        super(Integer.valueOf(i));
    }

    public a610(long j) {
        super(Long.valueOf(j));
    }
}
