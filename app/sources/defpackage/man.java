package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class man extends vb3 {
    public final qig e;
    public final l8i f;
    public final y7n g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public man(qig qigVar, l8i l8iVar, y7n y7nVar) {
        super(qigVar.a);
        qigVar.getClass();
        l8iVar.getClass();
        y7nVar.getClass();
        this.e = qigVar;
        this.f = l8iVar;
        this.g = y7nVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) throws Throwable {
        gan ganVar = (gan) dj20Var;
        ganVar.getClass();
        q(ganVar, new ArrayList());
    }

    @Override // defpackage.ub3
    public final /* bridge */ /* synthetic */ void c(dj20 dj20Var, int i, List list) throws Throwable {
        q((gan) dj20Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x004e  */
    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        lan lanVar;
        ub3Var.getClass();
        lan lanVar2 = null;
        man manVar = ub3Var instanceof man ? (man) ub3Var : null;
        qig qigVar = manVar != null ? manVar.e : null;
        if (qigVar == null) {
            return Unit.a;
        }
        t7n t7nVar = qigVar.b;
        l7n l7nVar = t7nVar instanceof l7n ? (l7n) t7nVar : null;
        qig qigVar2 = this.e;
        t7n t7nVar2 = qigVar2.b;
        boolean z = qigVar2.c;
        l7n l7nVar2 = t7nVar2 instanceof l7n ? (l7n) t7nVar2 : null;
        if (l7nVar == null || l7nVar2 == null) {
            lanVar = null;
        } else if (qigVar.d && !qigVar2.d) {
            lanVar = lan.ANIMATE_HIDE_ENTIRE_ROW;
        } else if (qigVar.b() || !qigVar2.b()) {
            lanVar = null;
        } else {
            lanVar = lan.ANIMATE_HIDE_DISMISS_BUTTON;
        }
        boolean z2 = qigVar.c;
        if (z2 && !z) {
            lanVar2 = lan.ANIMATE_TO_SELECTED;
        } else if (!z2 && z) {
            lanVar2 = lan.ANIMATE_TO_UNSELECTED;
        }
        return new kan(w52.v(new lan[]{lanVar, lanVar2}));
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.notification_row;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        man manVar = ub3Var instanceof man ? (man) ub3Var : null;
        return Intrinsics.f(manVar != null ? manVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = gan.C;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        gan ganVar = (gan) ek20.c(null, view, R.layout.notification_row);
        s7j.U(ganVar, this.f);
        return ganVar;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x046a */
    /* JADX WARN: Code duplicated, block: B:101:0x029f  */
    /* JADX WARN: Code duplicated, block: B:102:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:129:0x0312  */
    /* JADX WARN: Code duplicated, block: B:130:0x032e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0340  */
    /* JADX WARN: Code duplicated, block: B:134:0x0396  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:156:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x0404  */
    /* JADX WARN: Code duplicated, block: B:160:0x042e  */
    /* JADX WARN: Code duplicated, block: B:162:0x043b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0443  */
    /* JADX WARN: Code duplicated, block: B:180:0x0272 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0211  */
    /* JADX WARN: Code duplicated, block: B:81:0x0217  */
    /* JADX WARN: Code duplicated, block: B:82:0x0239  */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0251  */
    /* JADX WARN: Code duplicated, block: B:94:0x026e  */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(defpackage.gan r27, java.util.List r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.man.q(gan, java.util.List):void");
    }
}
