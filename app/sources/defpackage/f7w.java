package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f7w {
    public static final f7w Collapsed;
    public static final f7w Expanded;
    public static final f7w Hidden;
    public static final f7w MidExpanded;
    public static final /* synthetic */ f7w[] b;
    public static final /* synthetic */ yra c;

    static {
        f7w f7wVar = new f7w("Hidden", 0);
        Hidden = f7wVar;
        f7w f7wVar2 = new f7w("Collapsed", 1);
        Collapsed = f7wVar2;
        f7w f7wVar3 = new f7w("MidExpanded", 2);
        MidExpanded = f7wVar3;
        f7w f7wVar4 = new f7w("Expanded", 3);
        Expanded = f7wVar4;
        f7w[] f7wVarArr = {f7wVar, f7wVar2, f7wVar3, f7wVar4};
        b = f7wVarArr;
        c = new yra(f7wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static f7w valueOf(String str) {
        return (f7w) Enum.valueOf(f7w.class, str);
    }

    public static f7w[] values() {
        return (f7w[]) b.clone();
    }
}
