package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class abp {
    public static final abp INSUFFICIENT_DEVICE_STORAGE;
    public static final /* synthetic */ abp[] b;
    public static final /* synthetic */ yra c;

    static {
        abp abpVar = new abp("INSUFFICIENT_DEVICE_STORAGE", 0);
        INSUFFICIENT_DEVICE_STORAGE = abpVar;
        abp[] abpVarArr = {abpVar};
        b = abpVarArr;
        c = new yra(abpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static abp valueOf(String str) {
        return (abp) Enum.valueOf(abp.class, str);
    }

    public static abp[] values() {
        return (abp[]) b.clone();
    }
}
