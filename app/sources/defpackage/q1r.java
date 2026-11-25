package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import io.ktor.util.StringValuesBuilder;
import io.ktor.util.StringValuesKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q1r implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q1r(ua4 ua4Var, Function0 function0, boolean z, int i) {
        this.b = (byte) 8;
        this.d = ua4Var;
        this.e = function0;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                shj.E((String) obj4, z, (m1r) obj3, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 1:
                PrivateContentsInListModalDialog privateContentsInListModalDialog = (PrivateContentsInListModalDialog) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.collab_list_private_content_dialog_confirm);
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    boolean zJ = wceVar.j(privateContentsInListModalDialog);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new o0o(uhlVar, privateContentsInListModalDialog, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarE, null, false, this.c, null, null, 0, 0, wceVar, 3120, 4016);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                c4s c4sVar = (c4s) obj4;
                cpy cpyVar = (cpy) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    if (!z) {
                        cpyVar = null;
                    }
                    bti.o(c4sVar, cpyVar, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                qej.D(z, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                return StringValuesKt.appendFiltered$lambda$10(z, (StringValuesBuilder) obj4, (Function2) obj3, (String) obj, (List) obj2);
            case 5:
                ((Integer) obj2).getClass();
                b3j.k((tfg) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                cpy cpyVar2 = (cpy) obj4;
                tiy tiyVar = (tiy) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar3.w0();
                } else if (cpyVar2 != null) {
                    wceVar3.F0(-1356821221);
                    vlf.v.E(cpyVar2, tiyVar, this.c, wceVar3, 3072);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-1356730887);
                    wceVar3.w(false);
                }
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                iaj.H(z, (uw2) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                i3z.d((ua4) obj4, (Function0) obj3, z, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                q2j.H((List) obj4, z, (o7l) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                nat.z((cpy) obj4, z, (Function0) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                go10.e(z, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ q1r(PrivateContentsInListModalDialog privateContentsInListModalDialog, boolean z, uhl uhlVar) {
        this.b = (byte) 1;
        this.d = privateContentsInListModalDialog;
        this.c = z;
        this.e = uhlVar;
    }

    public /* synthetic */ q1r(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ q1r(Object obj, boolean z, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
    }

    public /* synthetic */ q1r(boolean z, StringValuesBuilder stringValuesBuilder, Function2 function2) {
        this.b = (byte) 4;
        this.c = z;
        this.d = stringValuesBuilder;
        this.e = function2;
    }

    public /* synthetic */ q1r(boolean z, Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
    }
}
