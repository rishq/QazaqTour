package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j95 {
    public static final j95 Disabled;
    public static final j95 Enabled;
    public static final j95 Loading;
    public static final /* synthetic */ j95[] b;
    public static final /* synthetic */ yra c;

    static {
        h95 h95Var = new h95("Enabled", 0, null);
        Enabled = h95Var;
        g95 g95Var = new g95("Disabled", 1, null);
        Disabled = g95Var;
        i95 i95Var = new i95("Loading", 2, null);
        Loading = i95Var;
        j95[] j95VarArr = {h95Var, g95Var, i95Var};
        b = j95VarArr;
        c = new yra(j95VarArr);
    }

    public j95(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
    }

    public static wra getEntries() {
        return c;
    }

    public static j95 valueOf(String str) {
        return (j95) Enum.valueOf(j95.class, str);
    }

    public static j95[] values() {
        return (j95[]) b.clone();
    }

    public abstract Integer getIconId();

    public boolean isClickable() {
        return false;
    }
}
