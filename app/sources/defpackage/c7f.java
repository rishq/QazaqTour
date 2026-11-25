package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class c7f {
    public static final b7f Companion;
    public static final c7f PublicLandPartner;
    public static final xvh b;
    public static final /* synthetic */ c7f[] c;
    public static final /* synthetic */ yra d;

    static {
        c7f c7fVar = new c7f("PublicLandPartner", 0);
        PublicLandPartner = c7fVar;
        c7f[] c7fVarArr = {c7fVar};
        c = c7fVarArr;
        d = new yra(c7fVarArr);
        Companion = new b7f();
        b = myh.a(f2i.PUBLICATION, new a7f((byte) 0));
    }

    public static wra getEntries() {
        return d;
    }

    public static c7f valueOf(String str) {
        return (c7f) Enum.valueOf(c7f.class, str);
    }

    public static c7f[] values() {
        return (c7f[]) c.clone();
    }
}
