package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gir {
    public static final fir Companion;
    public static final gir Completed;
    public static final gir InProgress;
    public static final xvh b;
    public static final /* synthetic */ gir[] c;
    public static final /* synthetic */ yra d;

    static {
        gir girVar = new gir("InProgress", 0);
        InProgress = girVar;
        gir girVar2 = new gir("Completed", 1);
        Completed = girVar2;
        gir[] girVarArr = {girVar, girVar2};
        c = girVarArr;
        d = new yra(girVarArr);
        Companion = new fir();
        b = myh.a(f2i.PUBLICATION, new ryp((byte) 24));
    }

    public static wra getEntries() {
        return d;
    }

    public static gir valueOf(String str) {
        return (gir) Enum.valueOf(gir.class, str);
    }

    public static gir[] values() {
        return (gir[]) c.clone();
    }
}
