package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nl7 {
    public static final nl7 BUILD;
    public static final nl7 CUSTOMIZE;
    public static final nl7 EDIT;
    public static final /* synthetic */ nl7[] b;
    public static final /* synthetic */ yra c;

    static {
        nl7 nl7Var = new nl7("CUSTOMIZE", 0);
        CUSTOMIZE = nl7Var;
        nl7 nl7Var2 = new nl7("BUILD", 1);
        BUILD = nl7Var2;
        nl7 nl7Var3 = new nl7("EDIT", 2);
        EDIT = nl7Var3;
        nl7[] nl7VarArr = {nl7Var, nl7Var2, nl7Var3};
        b = nl7VarArr;
        c = new yra(nl7VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nl7 valueOf(String str) {
        return (nl7) Enum.valueOf(nl7.class, str);
    }

    public static nl7[] values() {
        return (nl7[]) b.clone();
    }

    public final cpy toText() {
        int i;
        int i2 = ml7.a[ordinal()];
        if (i2 == 1) {
            i = R.string.custom_routes_customize_route;
        } else if (i2 == 2) {
            i = R.string.custom_routes_build_route;
        } else {
            if (i2 != 3) {
                k530.a();
                return null;
            }
            i = R.string.custom_routes_edit_route;
        }
        return new bpy(i);
    }
}
