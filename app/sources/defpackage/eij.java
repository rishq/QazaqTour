package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum eij {
    FACEBOOK("facebook"),
    INSTAGRAM("instagram");

    public static final dij Companion = new dij();
    public final String b;

    eij(String str) {
        this.b = str;
    }

    public static final eij fromString(String str) {
        Companion.getClass();
        eij[] eijVarArrValuesCustom = valuesCustom();
        int length = eijVarArrValuesCustom.length;
        int i = 0;
        while (i < length) {
            eij eijVar = eijVarArrValuesCustom[i];
            i++;
            if (Intrinsics.f(eijVar.toString(), str)) {
                return eijVar;
            }
        }
        return FACEBOOK;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static eij[] valuesCustom() {
        return (eij[]) Arrays.copyOf(values(), 2);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
