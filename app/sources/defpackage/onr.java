package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class onr {
    public static final onr DEFAULT;
    public static final onr FIXED;
    public static final onr SIGNED;
    public static final /* synthetic */ onr[] b;

    static {
        onr onrVar = new onr("DEFAULT", 0);
        DEFAULT = onrVar;
        onr onrVar2 = new onr("SIGNED", 1);
        SIGNED = onrVar2;
        onr onrVar3 = new onr("FIXED", 2);
        FIXED = onrVar3;
        b = new onr[]{onrVar, onrVar2, onrVar3};
    }

    public static onr valueOf(String str) {
        return (onr) Enum.valueOf(onr.class, str);
    }

    public static onr[] values() {
        return (onr[]) b.clone();
    }
}
