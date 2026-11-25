package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lfn {
    public static final lfn PostLaunch;
    public static final lfn PreLaunch;
    public static final /* synthetic */ lfn[] b;
    public static final /* synthetic */ yra c;

    static {
        lfn lfnVar = new lfn("PreLaunch", 0);
        PreLaunch = lfnVar;
        lfn lfnVar2 = new lfn("PostLaunch", 1);
        PostLaunch = lfnVar2;
        lfn[] lfnVarArr = {lfnVar, lfnVar2};
        b = lfnVarArr;
        c = new yra(lfnVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lfn valueOf(String str) {
        return (lfn) Enum.valueOf(lfn.class, str);
    }

    public static lfn[] values() {
        return (lfn[]) b.clone();
    }
}
