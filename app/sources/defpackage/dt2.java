package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dt2 {
    public String a;
    public String b;
    public String c;
    public String d;

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    public dt2(Context context, Integer num, Integer num2, Integer num3, Integer num4) {
        String string;
        String string2 = null;
        this.a = context != null ? context.getString(num.intValue()) : null;
        this.b = context != null ? context.getString(num2.intValue()) : null;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (context != null) {
                string = context.getString(iIntValue);
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        this.c = string;
        if (num4 != null) {
            int iIntValue2 = num4.intValue();
            if (context != null) {
                string2 = context.getString(iIntValue2);
            }
        }
        this.d = string2;
    }

    public mwp a() {
        wyr vyrVar;
        String str = this.a;
        boolean zH0 = mbj.h0(str);
        wyr vyrVar2 = tyr.a;
        if (zH0) {
            String str2 = this.b;
            if (str2 == null) {
                str2 = "";
            }
            vyrVar = new vyr(str, str2, (String) null, 12);
        } else {
            vyrVar = vyrVar2;
        }
        String str3 = this.c;
        if (mbj.h0(str3)) {
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.d;
            vyrVar2 = new vyr(str3, str4 != null ? str4 : "", (String) null, 12);
        }
        return new mwp(vyrVar, vyrVar2);
    }

    public /* synthetic */ dt2(Context context, Integer num, Integer num2) {
        this(context, num, num2, null, null);
    }
}
