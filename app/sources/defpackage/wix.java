package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wix {
    public static final vix Companion = new vix();
    public final String a;

    public /* synthetic */ wix(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wix) {
            return this.a.equals(((wix) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("CacheMapEntryKey(key=", this.a, ")");
    }
}
