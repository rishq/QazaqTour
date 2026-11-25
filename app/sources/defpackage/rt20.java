package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rt20 implements st20 {
    public final zd8 b;
    public final e6x c;
    public final g1s d;
    public final e6x e;

    public rt20(zd8 zd8Var) {
        zd8Var.getClass();
        this.b = zd8Var;
        e6x e6xVarO = al6.O(bu20.a);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        this.e = al6.O(null);
    }

    @Override // defpackage.st20
    public final void G2(h50 h50Var, boolean z, boolean z2) {
        if (h50Var != null) {
            P(h50Var, z, z2);
        }
    }

    @Override // defpackage.st20
    public final void O4(boolean z) {
        e6x e6xVar;
        Object value;
        Object cu20Var;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
            cu20Var = (du20) value;
            if (cu20Var instanceof cu20) {
                cu20 cu20Var2 = (cu20) cu20Var;
                tfg tfgVar = cu20Var2.b;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (zt20 wt20Var : tfgVar.b) {
                    if (wt20Var instanceof wt20) {
                        wt20Var = new wt20(((wt20) wt20Var).a, z);
                    }
                    arrayList.add(wt20Var);
                }
                cu20Var = new cu20(cu20Var2.a, isg.c0(arrayList));
            }
        } while (!e6xVar.k(value, cu20Var));
    }

    @Override // defpackage.st20
    public final void O5(mr4 mr4Var) {
        uq50.O(new ced(this.e, new qh10(this, (Continuation) null, HttpConstants.CR), (byte) 2), mr4Var);
    }

    @Override // defpackage.st20
    public final void P(h50 h50Var, boolean z, boolean z2) {
        Collection collectionH;
        char c;
        vt20 vt20Var;
        h50Var.getClass();
        long j = h50Var.b;
        this.e.m(null, new d50(j));
        if (z) {
            vei veiVarB = a.b();
            veiVarB.add(mt20.a);
            if (z2) {
                veiVarB.add(kt20.a);
            }
            veiVarB.add(lt20.a);
            collectionH = a.a(veiVarB);
        } else {
            collectionH = isg.H(new nt20[0]);
        }
        String str = h50Var.d;
        g50 g50Var = h50Var.l;
        if (g50Var == null) {
            g50Var = g50.OTHER;
        }
        g50 g50Var2 = g50Var;
        com.alltrails.invalid.localmunity.service.privacy.a aVar = h50Var.m;
        xt20 xt20Var = new xt20(str, g50Var2, aVar != null ? aVar.equals(com.alltrails.invalid.localmunity.service.privacy.a.Companion.getPUBLIC()) : true, isg.c0(collectionH), h50Var.t);
        String str2 = h50Var.g;
        wt20 wt20Var = str2 != null ? new wt20(str2, false) : null;
        yt20 yt20Var = new yt20(gn1.G(h50Var.k.b));
        String strA = h50Var.o;
        if (strA != null) {
            zd8 zd8Var = this.b;
            try {
                nop nopVar = nop.YearMonthDayTime;
                zd8Var.getClass();
                Date dateB = zd8.b(strA, nopVar);
                Date date = new Date();
                oud oudVar = oud.Year;
                c = 0;
                try {
                    String str3 = new SimpleDateFormat(oudVar.getText(), Locale.getDefault()).format(date);
                    str3.getClass();
                    String str4 = new SimpleDateFormat(oudVar.getText(), Locale.getDefault()).format(dateB);
                    str4.getClass();
                    strA = zd8.a(dateB, str3.equals(str4) ? oud.MonthDay : oud.MonthDayYear);
                } catch (ParseException unused) {
                }
            } catch (ParseException unused2) {
                c = 0;
            }
            vt20Var = new vt20(strA);
        } else {
            c = 0;
            vt20Var = null;
        }
        zt20[] zt20VarArr = new zt20[4];
        zt20VarArr[c] = xt20Var;
        zt20VarArr[1] = wt20Var;
        zt20VarArr[2] = yt20Var;
        zt20VarArr[3] = vt20Var;
        this.c.m(null, new cu20(j, isg.c0(w52.v(zt20VarArr))));
    }

    @Override // defpackage.st20
    public final void b6() {
        this.e.l(null);
        this.c.m(null, bu20.a);
    }

    @Override // defpackage.st20
    public final c6x x6() {
        return this.d;
    }
}
