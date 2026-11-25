package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lsy {
    public static final lsy Checked;
    public static final lsy LimitReached;
    public static final lsy Unchecked;
    public static final /* synthetic */ lsy[] b;
    public static final /* synthetic */ yra c;

    static {
        lsy lsyVar = new lsy("Unchecked", 0);
        Unchecked = lsyVar;
        lsy lsyVar2 = new lsy("Checked", 1);
        Checked = lsyVar2;
        lsy lsyVar3 = new lsy("LimitReached", 2);
        LimitReached = lsyVar3;
        lsy[] lsyVarArr = {lsyVar, lsyVar2, lsyVar3};
        b = lsyVarArr;
        c = new yra(lsyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lsy valueOf(String str) {
        return (lsy) Enum.valueOf(lsy.class, str);
    }

    public static lsy[] values() {
        return (lsy[]) b.clone();
    }
}
