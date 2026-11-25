package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vnv {
    public static final vnv EU;
    public static final vnv US;
    public static final /* synthetic */ vnv[] b;
    public static final /* synthetic */ yra c;

    static {
        vnv vnvVar = new vnv("US", 0);
        US = vnvVar;
        vnv vnvVar2 = new vnv("EU", 1);
        EU = vnvVar2;
        vnv[] vnvVarArr = {vnvVar, vnvVar2};
        b = vnvVarArr;
        c = new yra(vnvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vnv valueOf(String str) {
        return (vnv) Enum.valueOf(vnv.class, str);
    }

    public static vnv[] values() {
        return (vnv[]) b.clone();
    }
}
