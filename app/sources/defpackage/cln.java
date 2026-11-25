package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class cln {
    public static final cln ACTIVE;
    public static final bln Companion;
    public static final cln PENDING;
    public static final xvh b;
    public static final /* synthetic */ cln[] c;
    public static final /* synthetic */ yra d;

    static {
        cln clnVar = new cln("ACTIVE", 0);
        ACTIVE = clnVar;
        cln clnVar2 = new cln("PENDING", 1);
        PENDING = clnVar2;
        cln[] clnVarArr = {clnVar, clnVar2};
        c = clnVarArr;
        d = new yra(clnVarArr);
        Companion = new bln();
        b = myh.a(f2i.PUBLICATION, new c3n((byte) 4));
    }

    public static wra getEntries() {
        return d;
    }

    public static cln valueOf(String str) {
        return (cln) Enum.valueOf(cln.class, str);
    }

    public static cln[] values() {
        return (cln[]) c.clone();
    }
}
