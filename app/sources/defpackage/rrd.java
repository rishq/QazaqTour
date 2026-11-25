package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.alltrails.ui.foryou.ForYouActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rrd implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ForYouActivity c;

    public /* synthetic */ rrd(ForYouActivity forYouActivity, byte b) {
        this.b = b;
        this.c = forYouActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        ForYouActivity forYouActivity = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = ForYouActivity.M;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z = !szr.D(wceVar);
                    kol kolVarA = forYouActivity.W().a();
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean zJ = wceVar.j(forYouActivity) | wceVar.i(z);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new srd(forYouActivity, z, null);
                        wceVar.R0(objO0);
                    }
                    isg.m(kolVarA, boolValueOf, (Function2) objO0, wceVar);
                    bx9 bx9Var = p7j.a;
                    ofy ofyVar = forYouActivity.k;
                    ofyVar.getClass();
                    isg.b(bx9Var.a(ofyVar), szr.K(-178096264, wceVar, new rrd(forYouActivity, b2)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = ForYouActivity.M;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    SnapshotStateList snapshotStateList = forYouActivity.W().a;
                    List listJ = iz4.j(b3j.G(wceVar2), waj.h0(wceVar2));
                    sra sraVar = new sra(a29.B);
                    cgg cggVar = forYouActivity.L;
                    if (cggVar == null) {
                        Intrinsics.l("entryProviderInstallers");
                        throw null;
                    }
                    Iterator<E> it = cggVar.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(sraVar);
                    }
                    oq9 oq9Var = new oq9(sraVar, (byte) 12);
                    boolean zJ2 = wceVar2.j(forYouActivity);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new s7c(forYouActivity, (byte) 7);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new iqc((byte) 9);
                        wceVar2.R0(objO2);
                    }
                    wgj.e(snapshotStateList, null, null, function0, listJ, null, null, null, null, (Function2) objO2, oq9Var, wceVar2, 0, 48, 2022);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
