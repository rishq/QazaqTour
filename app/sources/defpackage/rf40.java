package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rf40 extends k040 {
    public final Object n;
    public final ag40 o;
    public final /* synthetic */ byte[] p;
    public final /* synthetic */ Map q;
    public final /* synthetic */ mt60 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf40(int i, String str, ag40 ag40Var, g620 g620Var, byte[] bArr, Map map, mt60 mt60Var) {
        super(i, str, g620Var);
        this.p = bArr;
        this.q = map;
        this.r = mt60Var;
        this.n = new Object();
        this.o = ag40Var;
    }

    @Override // defpackage.k040
    public final rc2 a(j040 j040Var) {
        String str;
        String str2;
        byte[] bArr = j040Var.b;
        try {
            Map map = j040Var.c;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        return new rc2(str, mcj.k0(j040Var));
    }

    @Override // defpackage.k040
    public final Map c() {
        Map map = this.q;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    @Override // defpackage.k040
    public final void e(Object obj) {
        ag40 ag40Var;
        String str = (String) obj;
        mt60 mt60Var = this.r;
        if (mt60.c() && str != null) {
            mt60Var.d("onNetworkResponseBody", new yg20(str.getBytes(), (byte) 21));
        }
        synchronized (this.n) {
            ag40Var = this.o;
        }
        ag40Var.a(str);
    }

    @Override // defpackage.k040
    public final byte[] k() {
        byte[] bArr = this.p;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }
}
