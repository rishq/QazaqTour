package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j4v {
    public static final j4v DeepLink;
    public static final j4v System;
    public static final j4v User;
    public static final /* synthetic */ j4v[] b;
    public static final /* synthetic */ yra c;

    static {
        j4v j4vVar = new j4v("User", 0);
        User = j4vVar;
        j4v j4vVar2 = new j4v("System", 1);
        System = j4vVar2;
        j4v j4vVar3 = new j4v("DeepLink", 2);
        DeepLink = j4vVar3;
        j4v[] j4vVarArr = {j4vVar, j4vVar2, j4vVar3};
        b = j4vVarArr;
        c = new yra(j4vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static j4v valueOf(String str) {
        return (j4v) Enum.valueOf(j4v.class, str);
    }

    public static j4v[] values() {
        return (j4v[]) b.clone();
    }
}
