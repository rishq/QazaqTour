package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pxu {
    public static final pxu CANDIDATE;
    public static final pxu CONFIRMED;
    public static final pxu IDLE;
    public static final pxu SETTLING;
    public static final /* synthetic */ pxu[] b;
    public static final /* synthetic */ yra c;

    static {
        pxu pxuVar = new pxu("IDLE", 0);
        IDLE = pxuVar;
        pxu pxuVar2 = new pxu("CANDIDATE", 1);
        CANDIDATE = pxuVar2;
        pxu pxuVar3 = new pxu("CONFIRMED", 2);
        CONFIRMED = pxuVar3;
        pxu pxuVar4 = new pxu("SETTLING", 3);
        SETTLING = pxuVar4;
        pxu[] pxuVarArr = {pxuVar, pxuVar2, pxuVar3, pxuVar4};
        b = pxuVarArr;
        c = new yra(pxuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pxu valueOf(String str) {
        return (pxu) Enum.valueOf(pxu.class, str);
    }

    public static pxu[] values() {
        return (pxu[]) b.clone();
    }
}
