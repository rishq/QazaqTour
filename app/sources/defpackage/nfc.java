package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nfc {
    public final boolean a;
    public final boolean b;

    public nfc(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nfc)) {
            return false;
        }
        nfc nfcVar = (nfc) obj;
        return this.a == nfcVar.a && this.b == nfcVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + jg3.b(Boolean.hashCode(true) * 31, 31, this.a);
    }

    public final String toString() {
        return yjx.k("FeatureEligibility(availableForPeak=true, availableForPlus=", this.a, ", availableForFree=", this.b, ")");
    }
}
