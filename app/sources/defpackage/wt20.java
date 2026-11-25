package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wt20 implements zt20 {
    public final String a;
    public final boolean b;

    public wt20(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt20)) {
            return false;
        }
        wt20 wt20Var = (wt20) obj;
        String str = wt20Var.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str == null) {
            zEquals = false;
        } else {
            zEquals = str2.equals(str);
        }
        return zEquals && this.b == wt20Var.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        String str = this.a;
        return "Description(description=" + (str == null ? "null" : d6e.B("Description(value=", str, ")")) + ", showCompleteDescription=" + this.b + ")";
    }
}
