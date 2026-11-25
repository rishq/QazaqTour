package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class km3 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ km3(sig sigVar, lgl lglVar) {
        this.b = (byte) 2;
        this.c = sigVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                return new pk(obj3, (sm3) obj4, (wdv) obj, (byte) 5);
            case 1:
                ((qyj) obj4).invoke((Throwable) obj);
                return Unit.a;
            case 2:
                ((Integer) obj3).getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-353972293);
                ((sig) obj4).getClass();
                wceVar.F0(1257603829);
                egc egcVar = egc.r;
                wceVar.C();
                boolean zH = wceVar.h(egcVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new uig();
                    wceVar.R0(objO0);
                }
                uig uigVar = (uig) objO0;
                wceVar.C();
                return uigVar;
            case 3:
                px8 px8Var = (px8) obj4;
                o7l o7lVarZ = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVarZ.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(-1485438547);
                if (((Boolean) wceVar2.n(b39.f)).booleanValue()) {
                    o7lVarZ = yg8.z(o7lVarZ, new c1(px8Var, (byte) 21));
                }
                wceVar2.C();
                return o7lVarZ;
            default:
                lly llyVar = (lly) obj4;
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                wce wceVar3 = (wce) ((rk5) obj2);
                wceVar3.F0(1980580247);
                j39 j39Var = (j39) wceVar3.n(lm5.h);
                Object objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(new uug(0L), vlf.t);
                    wceVar3.R0(objO1);
                }
                uhl uhlVar = (uhl) objO1;
                boolean zJ = wceVar3.j(llyVar);
                Object objO2 = wceVar3.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new ycv((Object) llyVar, (Object) uhlVar, (byte) 29);
                    wceVar3.R0(objO2);
                }
                Function0 function0 = (Function0) objO2;
                boolean zH2 = wceVar3.h(j39Var);
                Object objO3 = wceVar3.o0();
                if (zH2 || objO3 == pk5Var) {
                    objO3 = new lvb(j39Var, uhlVar, (byte) 6);
                    wceVar3.R0(objO3);
                }
                xe1 xe1Var = ogv.a;
                o7l o7lVarP = e78.p(o7lVar, new y7l(function0, (Function1) objO3, (byte) 1));
                wceVar3.C();
                return o7lVarP;
        }
    }

    public /* synthetic */ km3(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
