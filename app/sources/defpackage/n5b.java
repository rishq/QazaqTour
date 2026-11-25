package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n5b extends df1 {
    public final m5b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5b(m5b m5bVar) {
        super("Amplitude", (byte) 3);
        m5bVar.getClass();
        this.d = m5bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n5b) && this.d == ((n5b) obj).d;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // defpackage.df1
    public final String toString() {
        return "Amplitude(evaluationMode=" + this.d + ")";
    }
}
