package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vkh {
    public static final vkh API_VERSION;
    public static final vkh COMPILER_VERSION;
    public static final vkh LANGUAGE_VERSION;
    public static final vkh UNKNOWN;
    public static final /* synthetic */ vkh[] b;

    static {
        vkh vkhVar = new vkh("LANGUAGE_VERSION", 0);
        LANGUAGE_VERSION = vkhVar;
        vkh vkhVar2 = new vkh("COMPILER_VERSION", 1);
        COMPILER_VERSION = vkhVar2;
        vkh vkhVar3 = new vkh("API_VERSION", 2);
        API_VERSION = vkhVar3;
        vkh vkhVar4 = new vkh("UNKNOWN", 3);
        UNKNOWN = vkhVar4;
        b = new vkh[]{vkhVar, vkhVar2, vkhVar3, vkhVar4};
    }

    public static vkh valueOf(String str) {
        return (vkh) Enum.valueOf(vkh.class, str);
    }

    public static vkh[] values() {
        return (vkh[]) b.clone();
    }
}
