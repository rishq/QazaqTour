package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class iwy implements jwy {
    public static final iwy a = new iwy();
    public static final my8 b;
    public static final m29 c;

    static {
        mx8 mx8Var = zfx.a;
        b = my8.d;
        c = m29.d;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof iwy);
    }

    @Override // defpackage.jwy
    public final vfx getBackgroundColor() {
        return b;
    }

    public final int hashCode() {
        return 1433623469;
    }

    public final String toString() {
        return "Info";
    }
}
