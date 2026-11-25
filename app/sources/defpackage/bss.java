package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class bss implements dss {
    public static final bss INSTANCE = new bss();
    public static final /* synthetic */ xvh a = myh.a(f2i.PUBLICATION, new kzr((byte) 12));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof bss);
    }

    public final int hashCode() {
        return 1797773303;
    }

    public final egh serializer() {
        return (egh) a.getValue();
    }

    public final String toString() {
        return "ConnectAccountStartup";
    }
}
