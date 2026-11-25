package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class is30 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final void a(f440 f440Var) {
        int i = 0;
        while (true) {
            s340[] s340VarArr = f440Var.a;
            if (i >= s340VarArr.length) {
                return;
            }
            s340 s340Var = s340VarArr[i];
            if (s340Var instanceof nu30) {
                nu30 nu30Var = (nu30) s340Var;
                if ("iTunSMPB".equals(nu30Var.c) && b(nu30Var.d)) {
                    return;
                }
            } else if (s340Var instanceof ru30) {
                ru30 ru30Var = (ru30) s340Var;
                if ("com.apple.iTunes".equals(ru30Var.b) && "iTunSMPB".equals(ru30Var.c) && b(ru30Var.d)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }

    public final boolean b(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i = vi50.a;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.a = i2;
            this.b = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
