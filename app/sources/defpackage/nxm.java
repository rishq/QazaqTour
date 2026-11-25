package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nxm {
    public static final nxm Connection;
    public static final nxm HostName;
    public static final /* synthetic */ nxm[] b;
    public static final /* synthetic */ yra c;

    static {
        nxm nxmVar = new nxm("HostName", 0);
        HostName = nxmVar;
        nxm nxmVar2 = new nxm("Connection", 1);
        Connection = nxmVar2;
        nxm[] nxmVarArr = {nxmVar, nxmVar2};
        b = nxmVarArr;
        c = new yra(nxmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nxm valueOf(String str) {
        return (nxm) Enum.valueOf(nxm.class, str);
    }

    public static nxm[] values() {
        return (nxm[]) b.clone();
    }
}
