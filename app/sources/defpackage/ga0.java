package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ga0 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ga0(int i, o7l o7lVar, Function0 function0, Function0 function1, boolean z, boolean z2) {
        this.b = (byte) 5;
        this.c = z;
        this.d = z2;
        this.e = function0;
        this.f = function1;
        this.g = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oy2.a(this.c, (Set) obj5, this.d, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                p9q.e((Function0) obj5, (Function0) obj4, (Function0) obj3, this.c, this.d, (rk5) obj, p45.i0(7));
                break;
            case 2:
                ((Integer) obj2).getClass();
                hj30.m((jba) obj5, this.c, this.d, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                cqm.b((vpm) obj5, (vpm) obj4, this.c, this.d, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                lgl lglVar = (lgl) obj5;
                mr8 mr8Var = (mr8) obj4;
                rwv rwvVar = (rwv) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ofj.y.e(this.c, this.d, lglVar, mr8Var, rwvVar, 0.0f, 0.0f, wceVar, 12582912);
                } else {
                    wceVar.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                qri.l(iI0, (rk5) obj, (o7l) obj3, (Function0) obj5, (Function0) obj4, this.c, this.d);
                break;
            default:
                ((Integer) obj2).getClass();
                baj.x((cpy) obj5, this.c, this.d, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ga0(vpm vpmVar, vpm vpmVar2, boolean z, boolean z2, Function0 function0, int i) {
        this.b = (byte) 3;
        this.e = vpmVar;
        this.f = vpmVar2;
        this.c = z;
        this.d = z2;
        this.g = function0;
    }

    public /* synthetic */ ga0(Object obj, boolean z, boolean z2, b4e b4eVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = z2;
        this.f = b4eVar;
        this.g = o7lVar;
    }

    public /* synthetic */ ga0(Function0 function0, Function0 function1, Function0 function2, boolean z, boolean z2, int i) {
        this.b = (byte) 1;
        this.e = function0;
        this.f = function1;
        this.g = function2;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ ga0(boolean z, Set set, boolean z2, Function1 function1, o7l o7lVar, int i) {
        this.b = (byte) 0;
        this.c = z;
        this.e = set;
        this.d = z2;
        this.f = function1;
        this.g = o7lVar;
    }

    public /* synthetic */ ga0(boolean z, boolean z2, lgl lglVar, mr8 mr8Var, rwv rwvVar) {
        this.b = (byte) 4;
        this.c = z;
        this.d = z2;
        this.e = lglVar;
        this.f = mr8Var;
        this.g = rwvVar;
    }
}
