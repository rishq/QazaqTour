package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class njt {
    public static pjt a(String str) {
        pjt pjtVar;
        if (str != null) {
            pjt[] pjtVarArrValues = pjt.values();
            int length = pjtVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    pjtVar = null;
                    break;
                }
                pjtVar = pjtVarArrValues[i];
                if (Intrinsics.f(pjtVar.name(), str)) {
                    break;
                }
                i++;
            }
            if (pjtVar != null) {
                return pjtVar;
            }
        }
        return pjt.Unknown;
    }
}
