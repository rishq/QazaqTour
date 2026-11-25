package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dw60 implements u350 {
    public Object b;
    public final Object c;

    public dw60(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, svr.a);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(1);
        boolean zIsEmpty = TextUtils.isEmpty(string);
        boolean zIsEmpty2 = TextUtils.isEmpty(string2);
        if (!zIsEmpty && zIsEmpty2) {
            this.b = b(string);
        } else {
            if (!zIsEmpty || zIsEmpty2) {
                if (zIsEmpty) {
                    typedArrayObtainAttributes.recycle();
                    k530.l("Required XML attribute \"adSize\" was missing.");
                    throw null;
                }
                typedArrayObtainAttributes.recycle();
                k530.l("Either XML attribute \"adSize\" or XML attribute \"supportedAdSizes\" should be specified, but not both.");
                throw null;
            }
            this.b = b(string2);
        }
        String string3 = typedArrayObtainAttributes.getString(2);
        this.c = string3;
        typedArrayObtainAttributes.recycle();
        if (TextUtils.isEmpty(string3)) {
            k530.l("Required XML attribute \"adUnitId\" was missing.");
            throw null;
        }
    }

    public static wo[] b(String str) {
        String[] strArrSplit = str.split("\\s*,\\s*");
        int length = strArrSplit.length;
        wo[] woVarArr = new wo[length];
        for (int i = 0; i < strArrSplit.length; i++) {
            String strTrim = strArrSplit[i].trim();
            if (strTrim.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$")) {
                String[] strArrSplit2 = strTrim.split("[xX]");
                strArrSplit2[0] = strArrSplit2[0].trim();
                strArrSplit2[1] = strArrSplit2[1].trim();
                try {
                    woVarArr[i] = new wo("FULL_WIDTH".equals(strArrSplit2[0]) ? -1 : Integer.parseInt(strArrSplit2[0]), "AUTO_HEIGHT".equals(strArrSplit2[1]) ? -2 : Integer.parseInt(strArrSplit2[1]));
                } catch (NumberFormatException unused) {
                    k530.l("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                    return null;
                }
            } else if ("BANNER".equals(strTrim)) {
                woVarArr[i] = wo.h;
            } else if ("LARGE_BANNER".equals(strTrim)) {
                woVarArr[i] = wo.j;
            } else if ("FULL_BANNER".equals(strTrim)) {
                woVarArr[i] = wo.i;
            } else if ("LEADERBOARD".equals(strTrim)) {
                woVarArr[i] = wo.k;
            } else if ("MEDIUM_RECTANGLE".equals(strTrim)) {
                woVarArr[i] = wo.l;
            } else if ("SMART_BANNER".equals(strTrim)) {
                woVarArr[i] = wo.n;
            } else if ("WIDE_SKYSCRAPER".equals(strTrim)) {
                woVarArr[i] = wo.m;
            } else if ("FLUID".equals(strTrim)) {
                woVarArr[i] = wo.o;
            } else {
                if (!"ICON".equals(strTrim)) {
                    k530.l("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                    return null;
                }
                woVarArr[i] = wo.q;
            }
        }
        if (length != 0) {
            return woVarArr;
        }
        k530.l("Could not parse XML attribute \"adSize\": ".concat(str));
        return null;
    }

    @Override // defpackage.u350
    /* JADX INFO: renamed from: a */
    public void mo566a(Object obj) {
        ((n370) obj).e(0, (z270) ((m370) this.b).a, (w270) this.c);
    }

    public /* synthetic */ dw60(m370 m370Var, w270 w270Var) {
        this.b = m370Var;
        this.c = w270Var;
    }

    public dw60(vv60 vv60Var) {
        this.c = vv60Var;
    }
}
