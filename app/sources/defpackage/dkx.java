package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class dkx {
    public static final ckx Companion;
    public static final dkx ReiPartnership;
    public static final xvh b;
    public static final /* synthetic */ dkx[] c;
    public static final /* synthetic */ yra d;

    static {
        dkx dkxVar = new dkx("ReiPartnership", 0);
        ReiPartnership = dkxVar;
        dkx[] dkxVarArr = {dkxVar};
        c = dkxVarArr;
        d = new yra(dkxVarArr);
        Companion = new ckx();
        b = myh.a(f2i.PUBLICATION, new qtw((byte) 29));
    }

    public static wra getEntries() {
        return d;
    }

    public static dkx valueOf(String str) {
        return (dkx) Enum.valueOf(dkx.class, str);
    }

    public static dkx[] values() {
        return (dkx[]) c.clone();
    }

    public final String getSerialName() {
        return "rei_partnership";
    }
}
