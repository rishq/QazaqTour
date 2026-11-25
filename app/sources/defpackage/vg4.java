package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vg4 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ b4e h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ b4e k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ Object m;

    public /* synthetic */ vg4(scf scfVar, int i, SnapshotStateList snapshotStateList, mbf mbfVar, nbf nbfVar, mbf mbfVar2, mbf mbfVar3, nbf nbfVar2, boolean z, uxd uxdVar, o7l o7lVar, int i2) {
        this.f = scfVar;
        this.c = i;
        this.g = snapshotStateList;
        this.h = mbfVar;
        this.i = nbfVar;
        this.j = mbfVar2;
        this.k = mbfVar3;
        this.l = nbfVar2;
        this.d = z;
        this.m = uxdVar;
        this.e = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        Object obj3 = this.m;
        b4e b4eVar = this.l;
        b4e b4eVar2 = this.k;
        b4e b4eVar3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                oy2.v(this.d, (zg4) obj5, (iom) obj4, (Function0) b4eVar3, this.j, (Function2) obj3, (Function1) b4eVar2, (Function1) b4eVar, this.i, this.e, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                e250.q((scf) obj5, this.c, (SnapshotStateList) obj4, (mbf) b4eVar3, (nbf) this.i, (mbf) this.j, (mbf) b4eVar2, (nbf) b4eVar, this.d, (uxd) obj3, this.e, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                tb20.q((tfg) obj5, (vli) obj4, (Function0) b4eVar3, this.j, this.i, this.d, (Function0) b4eVar2, (Function0) b4eVar, this.e, (ywh) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vg4(tfg tfgVar, vli vliVar, Function0 function0, Function1 function1, Function0 function2, boolean z, Function0 function3, Function0 function4, o7l o7lVar, ywh ywhVar, int i) {
        this.f = tfgVar;
        this.g = vliVar;
        this.h = function0;
        this.j = function1;
        this.i = function2;
        this.d = z;
        this.k = function3;
        this.l = function4;
        this.e = o7lVar;
        this.m = ywhVar;
        this.c = i;
    }

    public /* synthetic */ vg4(boolean z, zg4 zg4Var, iom iomVar, Function0 function0, Function1 function1, Function2 function2, Function1 function3, Function1 function4, Function0 function5, o7l o7lVar, int i) {
        this.d = z;
        this.f = zg4Var;
        this.g = iomVar;
        this.h = function0;
        this.j = function1;
        this.m = function2;
        this.k = function3;
        this.l = function4;
        this.i = function5;
        this.e = o7lVar;
        this.c = i;
    }
}
