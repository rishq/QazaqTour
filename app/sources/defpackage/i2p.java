package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class i2p {
    public static final h2p Companion;
    public static final i2p Primary;
    public static final i2p Secondary;
    public static final xvh b;
    public static final /* synthetic */ i2p[] c;
    public static final /* synthetic */ yra d;

    static {
        i2p i2pVar = new i2p("Primary", 0);
        Primary = i2pVar;
        i2p i2pVar2 = new i2p("Secondary", 1);
        Secondary = i2pVar2;
        i2p[] i2pVarArr = {i2pVar, i2pVar2};
        c = i2pVarArr;
        d = new yra(i2pVarArr);
        Companion = new h2p();
        b = myh.a(f2i.PUBLICATION, new vpo((byte) 11));
    }

    public static wra getEntries() {
        return d;
    }

    public static i2p valueOf(String str) {
        return (i2p) Enum.valueOf(i2p.class, str);
    }

    public static i2p[] values() {
        return (i2p[]) c.clone();
    }
}
