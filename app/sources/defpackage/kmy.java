package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kmy {
    public static final kmy HideKeyboard;
    public static final kmy ShowKeyboard;
    public static final kmy StartInput;
    public static final kmy StopInput;
    public static final /* synthetic */ kmy[] b;
    public static final /* synthetic */ yra c;

    static {
        kmy kmyVar = new kmy("StartInput", 0);
        StartInput = kmyVar;
        kmy kmyVar2 = new kmy("StopInput", 1);
        StopInput = kmyVar2;
        kmy kmyVar3 = new kmy("ShowKeyboard", 2);
        ShowKeyboard = kmyVar3;
        kmy kmyVar4 = new kmy("HideKeyboard", 3);
        HideKeyboard = kmyVar4;
        kmy[] kmyVarArr = {kmyVar, kmyVar2, kmyVar3, kmyVar4};
        b = kmyVarArr;
        c = new yra(kmyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kmy valueOf(String str) {
        return (kmy) Enum.valueOf(kmy.class, str);
    }

    public static kmy[] values() {
        return (kmy[]) b.clone();
    }
}
