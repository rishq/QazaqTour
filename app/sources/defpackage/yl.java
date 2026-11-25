package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yl implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ yl(e1i e1iVar, b42 b42Var, u22 u22Var, ahz ahzVar, int i, Function1 function1, int i2) {
        this.b = (byte) 1;
        this.e = e1iVar;
        this.f = b42Var;
        this.g = u22Var;
        this.h = ahzVar;
        this.c = i;
        this.i = function1;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                gn1.a((tfg) obj7, this.c, (j4y) obj6, (Map) obj5, (ycd) obj4, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                d0f.a((e1i) obj7, (b42) obj6, (u22) obj5, (ahz) obj4, this.c, (Function1) obj3, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).intValue();
                int iI2 = p45.i0(i | 1);
                zvz.j((String) obj7, this.c, (List) obj6, (t9c) obj5, (Long) obj4, (Function2) obj3, (rk5) obj, iI2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                ((e0t) obj7).L((Function0) obj6, (Function0) obj5, (o7l) obj3, this.c, (String) obj4, (rk5) obj, iI3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i | 1);
                d3j.f((e1i) obj7, (y8p) obj6, (p7p) obj5, (ahz) obj4, (Function1) obj3, this.c, (rk5) obj, iI4);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yl(byte b, int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
        this.i = obj5;
        this.d = i2;
    }

    public /* synthetic */ yl(e1i e1iVar, y8p y8pVar, p7p p7pVar, ahz ahzVar, Function1 function1, int i, int i2) {
        this.b = (byte) 4;
        this.e = e1iVar;
        this.f = y8pVar;
        this.g = p7pVar;
        this.h = ahzVar;
        this.i = function1;
        this.c = i;
        this.d = i2;
    }

    public /* synthetic */ yl(e0t e0tVar, Function0 function0, Function0 function1, o7l o7lVar, int i, String str, int i2) {
        this.b = (byte) 3;
        this.e = e0tVar;
        this.f = function0;
        this.g = function1;
        this.i = o7lVar;
        this.c = i;
        this.h = str;
        this.d = i2;
    }
}
