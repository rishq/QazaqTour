package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a600 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static g600 a(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -618857213:
                if (lowerCase.equals("moderate")) {
                    return g600.Moderate;
                }
                return null;
            case -303365038:
                if (lowerCase.equals("strenuous")) {
                    return g600.Strenuous;
                }
                return null;
            case 3105794:
                if (lowerCase.equals("easy")) {
                    return g600.Easy;
                }
                return null;
            case 3195115:
                if (lowerCase.equals("hard")) {
                    return g600.Hard;
                }
                return null;
            default:
                return null;
        }
    }
}
