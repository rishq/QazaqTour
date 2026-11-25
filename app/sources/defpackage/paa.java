package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class paa {
    public final zaa a;
    public final byte[] b;

    public paa(zaa zaaVar, byte[] bArr) {
        if (zaaVar == null) {
            k530.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            k530.j("bytes is null");
            throw null;
        }
        this.a = zaaVar;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof paa)) {
            return false;
        }
        paa paaVar = (paa) obj;
        if (this.a.equals(paaVar.a)) {
            return Arrays.equals(this.b, paaVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
