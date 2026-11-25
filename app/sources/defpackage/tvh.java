package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tvh {
    public static final tvh MultiRow;
    public static final tvh SingleRow;
    public static final /* synthetic */ tvh[] b;
    public static final /* synthetic */ yra c;

    static {
        tvh tvhVar = new tvh("SingleRow", 0);
        SingleRow = tvhVar;
        tvh tvhVar2 = new tvh("MultiRow", 1);
        MultiRow = tvhVar2;
        tvh[] tvhVarArr = {tvhVar, tvhVar2};
        b = tvhVarArr;
        c = new yra(tvhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tvh valueOf(String str) {
        return (tvh) Enum.valueOf(tvh.class, str);
    }

    public static tvh[] values() {
        return (tvh[]) b.clone();
    }
}
