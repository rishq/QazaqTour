package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dcj {
    public static final dcj COMPUTING;
    public static final dcj NOT_COMPUTED;
    public static final dcj RECURSION_WAS_DETECTED;
    public static final /* synthetic */ dcj[] b;

    static {
        dcj dcjVar = new dcj("NOT_COMPUTED", 0);
        NOT_COMPUTED = dcjVar;
        dcj dcjVar2 = new dcj("COMPUTING", 1);
        COMPUTING = dcjVar2;
        dcj dcjVar3 = new dcj("RECURSION_WAS_DETECTED", 2);
        RECURSION_WAS_DETECTED = dcjVar3;
        b = new dcj[]{dcjVar, dcjVar2, dcjVar3};
    }

    public static dcj valueOf(String str) {
        return (dcj) Enum.valueOf(dcj.class, str);
    }

    public static dcj[] values() {
        return (dcj[]) b.clone();
    }
}
