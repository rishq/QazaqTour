package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vgg {
    public static final vgg GLOBAL;
    public static final vgg THREAD_LOCAL;
    public static final /* synthetic */ vgg[] b;
    public static final /* synthetic */ yra c;

    static {
        vgg vggVar = new vgg("GLOBAL", 0);
        GLOBAL = vggVar;
        vgg vggVar2 = new vgg("THREAD_LOCAL", 1);
        THREAD_LOCAL = vggVar2;
        vgg[] vggVarArr = {vggVar, vggVar2};
        b = vggVarArr;
        c = new yra(vggVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vgg valueOf(String str) {
        return (vgg) Enum.valueOf(vgg.class, str);
    }

    public static vgg[] values() {
        return (vgg[]) b.clone();
    }
}
