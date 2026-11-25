package defpackage;

import kotlin.collections.CollectionsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dw00 {
    public static final dw00 Destination;
    public static final dw00 Details;
    public static final dw00 Review;
    public static final dw00 TimeOfYear;
    public static final /* synthetic */ dw00[] b;
    public static final /* synthetic */ yra c;

    static {
        dw00 dw00Var = new dw00("Destination", 0);
        Destination = dw00Var;
        dw00 dw00Var2 = new dw00("TimeOfYear", 1);
        TimeOfYear = dw00Var2;
        dw00 dw00Var3 = new dw00("Details", 2);
        Details = dw00Var3;
        dw00 dw00Var4 = new dw00("Review", 3);
        Review = dw00Var4;
        dw00[] dw00VarArr = {dw00Var, dw00Var2, dw00Var3, dw00Var4};
        b = dw00VarArr;
        c = new yra(dw00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dw00 valueOf(String str) {
        return (dw00) Enum.valueOf(dw00.class, str);
    }

    public static dw00[] values() {
        return (dw00[]) b.clone();
    }

    public final dw00 next() {
        return (dw00) CollectionsKt.W(ordinal() + 1, getEntries());
    }
}
