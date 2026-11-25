package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class and {
    public static final and Active;
    public static final and ActiveParent;
    public static final and Captured;
    public static final and Inactive;
    public static final /* synthetic */ and[] b;
    public static final /* synthetic */ yra c;

    static {
        and andVar = new and("Active", 0);
        Active = andVar;
        and andVar2 = new and("ActiveParent", 1);
        ActiveParent = andVar2;
        and andVar3 = new and("Captured", 2);
        Captured = andVar3;
        and andVar4 = new and("Inactive", 3);
        Inactive = andVar4;
        and[] andVarArr = {andVar, andVar2, andVar3, andVar4};
        b = andVarArr;
        c = new yra(andVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static and valueOf(String str) {
        return (and) Enum.valueOf(and.class, str);
    }

    public static and[] values() {
        return (and[]) b.clone();
    }

    public boolean getHasFocus() {
        int i = zmd.a[ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        k530.a();
        return false;
    }

    public boolean isCaptured() {
        int i = zmd.a[ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2 || i == 3 || i == 4) {
            return false;
        }
        k530.a();
        return false;
    }

    public boolean isFocused() {
        int i = zmd.a[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        k530.a();
        return false;
    }
}
