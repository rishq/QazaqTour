package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fx extends x0 {
    public final voy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(voy voyVar) {
        super(bx8.G, (byte) 2);
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        this.d = voyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fx) && this.d.equals(((fx) obj).d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // defpackage.x0
    public final String toString() {
        return "PromoBanner(text=" + this.d + ")";
    }
}
