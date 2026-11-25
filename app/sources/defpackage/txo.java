package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class txo {
    public static final e6x a = al6.O(pm9.c);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final yhz a(sxo sxoVar, vok vokVar, boolean z, Context context) {
        String str;
        apy apyVar;
        vokVar.getClass();
        context.getClass();
        n3l n3lVar = sxoVar.g;
        String str2 = sxoVar.e;
        sf9 sf9Var = null;
        if (n3lVar != null) {
            double d = n3lVar.a;
            Serializable serializableH = chj.H(vokVar.isMetric() ? new xih(n3l.i(d)) : new w3l(n3l.j(d)), context, 1);
            ect ectVar = gct.c;
            if (serializableH instanceof fct) {
                serializableH = null;
            }
            str = (String) serializableH;
        } else {
            str = null;
        }
        long j = sxoVar.a;
        String str3 = sxoVar.b;
        String str4 = sxoVar.h;
        Double d2 = sxoVar.d;
        if (str == null) {
            str = "";
        }
        apy apyVar2 = new apy(str);
        if (str2 != null) {
            apyVar = new apy(str2.length() > 0 ? ((Object) qri.W(str2.charAt(0))) + str2.substring(1) : str2);
        } else {
            apyVar = new apy("");
        }
        if (str2 != null) {
            String lowerCase = StringsKt.r0(str2).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -618857213:
                    if (lowerCase.equals("moderate")) {
                        sf9Var = sf9.Moderate;
                    }
                    break;
                case -303365038:
                    if (lowerCase.equals("strenuous")) {
                        sf9Var = sf9.Strenuous;
                    }
                    break;
                case 3105794:
                    if (lowerCase.equals("easy")) {
                        sf9Var = sf9.Easy;
                    }
                    break;
                case 3195115:
                    if (lowerCase.equals("hard")) {
                        sf9Var = sf9.Hard;
                    }
                    break;
            }
        }
        return new yhz(j, d2, str3, apyVar2, apyVar, sf9Var, sxoVar.j, z, 0L, a, true, false, str4, 20480);
    }
}
