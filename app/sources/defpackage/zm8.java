package defpackage;

import android.net.Uri;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zm8 implements f7c {
    public static final int[] f = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final i550 g = new i550(new xk8((byte) 14));
    public static final i550 h = new i550(new xk8((byte) 15));
    public cqs b;
    public ir5 c = new ir5();
    public boolean d;
    public boolean e;

    @Override // defpackage.f7c
    public final synchronized c7c[] a(Uri uri, Map map) {
        ArrayList arrayList;
        try {
            int[] iArr = f;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            int I = c0f.I((list == null || list.isEmpty()) ? null : (String) list.get(0));
            if (I != -1) {
                b(I, arrayList);
            }
            int iJ = c0f.J(uri);
            if (iJ != -1 && iJ != I) {
                b(iJ, arrayList);
            }
            for (int i = 0; i < 21; i++) {
                int i2 = iArr[i];
                if (i2 != I && i2 != iJ) {
                    b(i2, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (c7c[]) arrayList.toArray(new c7c[0]);
    }

    public final void b(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new p6());
                break;
            case 1:
                arrayList.add(new r6());
                break;
            case 2:
                arrayList.add(new dv(0));
                break;
            case 3:
                arrayList.add(new dc0());
                break;
            case 4:
                c7c c7cVarJ = g.j(0);
                if (c7cVarJ == null) {
                    arrayList.add(new r5d());
                } else {
                    arrayList.add(c7cVarJ);
                }
                break;
            case 5:
                arrayList.add(new djd());
                break;
            case 6:
                arrayList.add(new nmk(this.c, 0));
                break;
            case 7:
                arrayList.add(new icl(0));
                break;
            case 8:
                ir5 ir5Var = this.c;
                ofg ofgVar = sfg.c;
                arrayList.add(new i0e(ir5Var, 704, null, cqs.f));
                arrayList.add(new qcl(this.c, SyslogConstants.LOG_LOCAL4));
                break;
            case 9:
                arrayList.add(new j2o());
                break;
            case 10:
                arrayList.add(new oor());
                break;
            case 11:
                if (this.b == null) {
                    ofg ofgVar2 = sfg.c;
                    this.b = cqs.f;
                }
                arrayList.add(new yz00(1, 0, this.c, new pvy(0L), new hs8(0, this.b)));
                break;
            case 12:
                arrayList.add(new wq20());
                break;
            case 14:
                arrayList.add(new bnf(this.d ? 1 : 0, (byte) 1));
                break;
            case 15:
                c7c c7cVarJ2 = h.j(new Object[0]);
                if (c7cVarJ2 != null) {
                    arrayList.add(c7cVarJ2);
                }
                break;
            case 16:
                arrayList.add(new zw2(0, this.c));
                break;
            case 17:
                arrayList.add(new rf3((byte) 1));
                break;
            case 18:
                arrayList.add(new cx2((byte) 1));
                break;
            case 19:
                arrayList.add(new rf3((byte) 0));
                break;
            case 20:
                arrayList.add(new bnf(this.e ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new cx2((byte) 0));
                break;
        }
    }

    @Override // defpackage.f7c
    public final synchronized c7c[] c() {
        return a(Uri.EMPTY, new HashMap());
    }
}
