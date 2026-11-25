package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xr {
    public final LinkedHashMap a = new LinkedHashMap();

    public static void a(xr xrVar, gh5 gh5Var, int i) {
        gh5 gh5Var2 = eg4.i;
        gh5 gh5Var3 = eg4.j;
        if ((i & 4) != 0) {
            gh5Var2 = null;
        }
        if ((i & 16) != 0) {
            gh5Var3 = null;
        }
        hpk hpkVarD = xrVar.d(f8v.Collapsed, o9v.a, gh5Var);
        mav mavVar = mav.a;
        if (gh5Var2 != null) {
            hpkVarD.K(f8v.MidExpanded, gh5Var2, mavVar);
        }
        if (gh5Var3 != null) {
            hpkVarD.K(f8v.Expanded, gh5Var3, mavVar);
        }
    }

    public static void b(xr xrVar, q9v q9vVar, gh5 gh5Var, int i) {
        if ((i & 1) != 0) {
            q9vVar = o9v.a;
        }
        xrVar.d(f8v.Expanded, q9vVar, gh5Var);
    }

    public static void c(xr xrVar, m9v m9vVar, gh5 gh5Var, int i) {
        q9v q9vVar = m9vVar;
        if ((i & 1) != 0) {
            q9vVar = o9v.a;
        }
        xrVar.getClass();
        xrVar.d(f8v.MidExpanded, q9vVar, gh5Var);
    }

    public final hpk d(f8v f8vVar, q9v q9vVar, gh5 gh5Var) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.get(f8vVar) != null) {
            bwm.t("AdaptiveSheet already declares a section at ", f8vVar, " in this declaration. There can be at most one section per SectionBreakpoint.");
            return null;
        }
        c8v c8vVar = new c8v(f8vVar, q9vVar, null, gh5Var);
        linkedHashMap.put(f8vVar, c8vVar);
        return new hpk(c8vVar, (byte) 11);
    }
}
