package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ydu implements ieu {
    public final smx a;

    public ydu(smx smxVar) {
        this.a = smxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ydu) && this.a == ((ydu) obj).a;
    }

    public final int hashCode() {
        smx smxVar = this.a;
        if (smxVar == null) {
            return 0;
        }
        return smxVar.hashCode();
    }

    public final String toString() {
        return "CrossPlatformError(platform=" + this.a + ")";
    }
}
