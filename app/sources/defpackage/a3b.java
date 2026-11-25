package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a3b implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a3b(int i, boolean z, gk5 gk5Var, cpy cpyVar, bpy bpyVar, Function0 function0, ufx ufxVar, yiy yiyVar, ujy ujyVar, ufx ufxVar2, yiy yiyVar2, Function2 function2) {
        this.d = i;
        this.e = z;
        this.f = gk5Var;
        this.c = cpyVar;
        this.g = bpyVar;
        this.h = function0;
        this.i = ufxVar;
        this.k = yiyVar;
        this.m = ujyVar;
        this.j = ufxVar2;
        this.l = yiyVar2;
        this.n = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        b4e b4eVar = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        Object obj9 = this.g;
        Object obj10 = this.f;
        switch (b) {
            case 0:
                final gk5 gk5Var = (gk5) obj10;
                yiy yiyVar = (yiy) obj4;
                Function2 function2 = (Function2) b4eVar;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                els elsVar = new els();
                final byte b2 = this.d;
                elsVar.b = new i3b(b2, null, null);
                gh5 gh5Var = new gh5(true, -7532932, new mb(obj9, obj8, obj7, obj5, obj3, (byte) 12));
                boolean z = this.e;
                e3b e3bVar = new e3b(z, (ufx) obj6, yiyVar, elsVar, function2);
                cpy cpyVar = this.c;
                if (!z) {
                    final jdq jdqVarS = ((znk) fhxVar.j(h3b.ExpandButton, gh5Var).get(0)).S(e96.b(0, b96.h(b96Var.a), 0, 0, 13));
                    final f3b f3bVar = new f3b(elsVar, (byte) 0);
                    Function1 function1 = new Function1() { // from class: c3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj11) {
                            Object next;
                            CharSequence charSequenceSubSequence;
                            eny enyVar = (eny) obj11;
                            enyVar.getClass();
                            tel telVar = enyVar.b;
                            int i = telVar.f;
                            byte b3 = b2;
                            if (i == b3 && enyVar.e()) {
                                for (int i2 = b3 - 1; -1 < i2; i2--) {
                                    int i3 = (int) (enyVar.c >> 32);
                                    jdq jdqVar = jdqVarS;
                                    int i4 = i3 - jdqVar.b;
                                    a aVarJ = ixr.j(telVar.c(i2, true), enyVar.h(i2));
                                    int i5 = aVarJ.c;
                                    Iterator it = aVarJ.iterator();
                                    do {
                                        if (!((oug) it).d) {
                                            next = null;
                                            break;
                                        }
                                        next = ((hug) it).next();
                                    } while (enyVar.c(((Number) next).intValue()).c >= i4);
                                    Integer num = (Integer) next;
                                    if (num != null) {
                                        gk5 gk5Var2 = gk5Var;
                                        if (gk5Var2 instanceof dk5) {
                                            charSequenceSubSequence = ((dk5) gk5Var2).a.subSequence(i5, num.intValue());
                                        } else if (gk5Var2 instanceof fk5) {
                                            charSequenceSubSequence = ((fk5) gk5Var2).a.subSequence(i5, num.intValue());
                                        } else {
                                            if (!(gk5Var2 instanceof ek5)) {
                                                k530.a();
                                                return null;
                                            }
                                            charSequenceSubSequence = ((ek5) gk5Var2).a.subSequence(i5, num.intValue());
                                        }
                                        if (!StringsKt.T(charSequenceSubSequence) || i2 == 0) {
                                            zis zisVarC = enyVar.c(num.intValue());
                                            f3bVar.invoke(new i3b(i2 + 1, zisVarC, new mug((((long) ((int) zisVarC.a)) << 32) | (((long) ((int) (zisVarC.d - jdqVar.c))) & 4294967295L))));
                                            return Unit.a;
                                        }
                                    }
                                }
                            }
                            return Unit.a;
                        }
                    };
                    ((znk) fhxVar.j(h3b.CollapsedText, (Function2) e3bVar.invoke(cpyVar, Boolean.TRUE, function1)).get(0)).S(b96Var.a);
                }
                gh5 gh5Var2 = new gh5(true, 20951831, new kk7((Object) elsVar, (Object) e3bVar, (Object) cpyVar, (Object) gh5Var, (byte) 8));
                jdq jdqVarS2 = ((znk) fhxVar.j(h3b.FinalPlacement, gh5Var2).get(0)).S(b96Var.a);
                return ook.w0(fhxVar, jdqVarS2.b, jdqVarS2.c, new c53(jdqVarS2, (byte) 8));
            default:
                ((Integer) obj2).getClass();
                ((vlf) obj10).D((o7l) obj9, this.c, (String) obj8, (mxt) obj7, (tiy) obj6, this.d, (dih) obj5, this.e, (Function1) obj4, (List) obj3, (Function1) b4eVar, (rk5) obj, p45.i0(1572865));
                return Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a3b(vlf vlfVar, o7l o7lVar, cpy cpyVar, String str, mxt mxtVar, tiy tiyVar, int i, dih dihVar, boolean z, Function1 function1, List list, Function1 function2, int i2) {
        this.f = vlfVar;
        this.g = o7lVar;
        this.c = cpyVar;
        this.h = str;
        this.i = mxtVar;
        this.j = tiyVar;
        this.d = i;
        this.k = dihVar;
        this.e = z;
        this.l = function1;
        this.m = list;
        this.n = function2;
    }
}
