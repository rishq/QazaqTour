package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class egm implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ egm(re7 re7Var, t1m t1mVar, t6m t6mVar, i4m i4mVar, int i, Function0 function0, o7l o7lVar, boolean z, la0 la0Var, Function0 function1, boolean z2, Function0 function2, int i2) {
        this.i = re7Var;
        this.j = t1mVar;
        this.k = t6mVar;
        this.l = i4mVar;
        this.e = i;
        this.f = function0;
        this.m = o7lVar;
        this.c = z;
        this.n = la0Var;
        this.g = function1;
        this.d = z2;
        this.h = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.h;
        b4e b4eVar = this.g;
        Object obj6 = this.f;
        Object obj7 = this.l;
        Object obj8 = this.k;
        Object obj9 = this.j;
        Object obj10 = this.i;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                vzd.f((re7) obj10, (t1m) obj9, (t6m) obj8, (i4m) obj7, this.e, (Function0) obj6, (o7l) obj4, this.c, (la0) obj3, (Function0) b4eVar, this.d, (Function0) obj5, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(262153);
                j61.v((emn) obj10, (CameraEntryPoint) obj9, this.c, this.d, this.e, (h44) obj8, (Function0) obj6, (Function2) obj7, (Function0) b4eVar, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(this.e | 1);
                ((ofj) obj10).s((String) obj9, (Function2) obj8, this.c, this.d, (np20) obj7, (lgl) obj6, (Function2) b4eVar, (rwv) obj5, (mr8) obj4, (aso) obj3, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ egm(ofj ofjVar, String str, Function2 function2, boolean z, boolean z2, np20 np20Var, lgl lglVar, Function2 function3, rwv rwvVar, mr8 mr8Var, aso asoVar, int i) {
        this.i = ofjVar;
        this.j = str;
        this.k = function2;
        this.c = z;
        this.d = z2;
        this.l = np20Var;
        this.f = lglVar;
        this.g = function3;
        this.h = rwvVar;
        this.m = mr8Var;
        this.n = asoVar;
        this.e = i;
    }

    public /* synthetic */ egm(emn emnVar, CameraEntryPoint cameraEntryPoint, boolean z, boolean z2, int i, h44 h44Var, Function0 function0, Function2 function2, Function0 function1, Function0 function3, Function0 function4, Function0 function5, int i2) {
        this.i = emnVar;
        this.j = cameraEntryPoint;
        this.c = z;
        this.d = z2;
        this.e = i;
        this.k = h44Var;
        this.f = function0;
        this.l = function2;
        this.g = function1;
        this.h = function3;
        this.m = function4;
        this.n = function5;
    }
}
