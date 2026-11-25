package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k6d extends l6d {
    public final rvg[] c;

    /* JADX WARN: Illegal instructions before constructor call */
    public k6d(int i, rvg[] rvgVarArr) {
        if (rvgVarArr == null) {
            k530.l("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            throw null;
        }
        int i2 = 1;
        int length = rvgVarArr.length - 1;
        if (length != 0) {
            for (int i3 = 31; i3 >= 0; i3--) {
                if (((1 << i3) & length) != 0) {
                    i2 = 1 + i3;
                }
            }
            bwm.w(rvgVarArr.getClass(), "Empty enum: ");
            throw null;
        }
        super(i, i2);
        this.c = rvgVarArr;
    }

    @Override // defpackage.l6d
    public final Object d(int i) {
        int i2 = (1 << this.b) - 1;
        int i3 = this.a;
        int i4 = (i & (i2 << i3)) >> i3;
        for (rvg rvgVar : this.c) {
            if (rvgVar.getNumber() == i4) {
                return rvgVar;
            }
        }
        return null;
    }
}
