package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x58 extends gm3 {
    public final int d;

    public x58(int i) {
        super(i, (byte) 1);
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x58) && this.d == ((x58) obj).d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d);
    }

    @Override // defpackage.gm3
    public final String toString() {
        return d6e.h(this.d, "HasPlantedTrees(count=", ")");
    }
}
