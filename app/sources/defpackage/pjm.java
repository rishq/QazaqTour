package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pjm {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(vwl vwlVar) {
        vwlVar.getClass();
        String strR = cn1.R(vwlVar.getClass());
        if (strR.length() <= 0) {
            k530.l("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        vwl vwlVar2 = (vwl) linkedHashMap.get(strR);
        if (Intrinsics.f(vwlVar2, vwlVar)) {
            return;
        }
        if (vwlVar2 != null && vwlVar2.b) {
            i1f.v("Navigator ", vwlVar, " is replacing an already attached ", vwlVar2);
        } else if (vwlVar.b) {
            wg3.n("Navigator ", vwlVar, " is already attached to another NavController");
        }
    }

    public final vwl b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            k530.l("navigator name cannot be an empty string");
            return null;
        }
        vwl vwlVar = (vwl) this.a.get(str);
        if (vwlVar != null) {
            return vwlVar;
        }
        k530.f(d6e.B("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
