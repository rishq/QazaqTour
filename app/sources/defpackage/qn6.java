package defpackage;

import android.view.autofill.AutofillValue;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qn6 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rn6 c;

    public /* synthetic */ qn6(rn6 rn6Var, miv mivVar) {
        this.b = (byte) 3;
        this.c = rn6Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        byte b = this.b;
        StringBuilder sb = null;
        boolean z = true;
        rn6 rn6Var = this.c;
        switch (b) {
            case 0:
                uhl uhlVar = rn6Var.t.t;
                Boolean bool = Boolean.TRUE;
                ((nqw) uhlVar).setValue(bool);
                ((nqw) rn6Var.t.s).setValue(bool);
                x5i x5iVar = rn6Var.t;
                AutofillValue autofillValue = ((x51) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                rn6.f1(x5iVar, (String) textValue, rn6Var.u);
                return bool;
            case 1:
                List list = (List) obj;
                if (rn6Var.t.h() != null) {
                    fny fnyVarH = rn6Var.t.h();
                    fnyVarH.getClass();
                    list.add(fnyVarH.a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                rn6.f1(rn6Var.t, ((vf1) obj).c, rn6Var.u);
                return Boolean.TRUE;
            default:
                vf1 vf1Var = (vf1) obj;
                if (rn6Var.u) {
                    pmy pmyVar = rn6Var.t.e;
                    if (pmyVar != null) {
                        List listJ = iz4.j(new g2d(), new g45(vf1Var, 1));
                        x5i x5iVar2 = rn6Var.t;
                        s39 s39Var = x5iVar2.d;
                        dn6 dn6Var = x5iVar2.v;
                        vly vlyVarW = s39Var.w(listJ);
                        pmyVar.a(null, vlyVarW);
                        dn6Var.invoke(vlyVarW);
                    } else {
                        vly vlyVar = rn6Var.s;
                        String str = vlyVar.a.c;
                        long j = vlyVar.b;
                        int i = tny.c;
                        int i2 = (int) (j >> 32);
                        int i3 = (int) (j & 4294967295L);
                        str.getClass();
                        vf1Var.getClass();
                        if (i3 >= i2) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i2);
                            sb.append((CharSequence) vf1Var);
                            sb.append((CharSequence) str, i3, str.length());
                        } else {
                            wg3.m(fbu.e(i3, i2, "End index (", ") is less than start index (", ")."));
                        }
                        String string = sb.toString();
                        int length = vf1Var.c.length() + ((int) (rn6Var.s.b >> 32));
                        rn6Var.t.v.invoke(new vly(4, uny.a(length, length), string));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ qn6(rn6 rn6Var, byte b) {
        this.b = b;
        this.c = rn6Var;
    }
}
