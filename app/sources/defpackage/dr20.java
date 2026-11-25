package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dr20 {
    public final hz0 a;

    public dr20(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public static Long a(h50 h50Var) {
        Long lValueOf = Long.valueOf(h50Var.b);
        if (h50Var.s) {
            return lValueOf;
        }
        return null;
    }

    public static cy0 b(g50 g50Var) {
        switch (g50Var == null ? -1 : cr20.a[g50Var.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                return cy0.Camping;
            case 2:
                return cy0.EventMarker;
            case 3:
                return cy0.Landmark;
            case 4:
                return cy0.Navigation;
            case 5:
                return cy0.Other;
            case 6:
                return cy0.Water;
        }
    }

    public static String c(a aVar) {
        if (aVar instanceof a.c) {
            return ((a.c) aVar).getLevel().getApiValue();
        }
        if (aVar instanceof a.C0032a) {
            return ((a.C0032a) aVar).getValue() ? u7r.PUBLIC.getApiValue() : u7r.ONLY_ME.getApiValue();
        }
        if (!Intrinsics.f(aVar, a.d.INSTANCE) && aVar != null) {
            k530.a();
        }
        return null;
    }
}
