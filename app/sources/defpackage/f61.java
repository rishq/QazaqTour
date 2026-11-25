package defpackage;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f61 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ b4e i;
    public final /* synthetic */ o7l j;
    public final /* synthetic */ int k;
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f61(Function1 function1, o7l o7lVar, Function1 function2, Function1 function3, Function1 function4, int i, int i2) {
        super(2);
        this.h = (byte) 1;
        this.i = function1;
        this.j = o7lVar;
        this.m = function2;
        this.n = function3;
        this.o = function4;
        this.k = i;
        this.l = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.m;
        int i = this.k;
        b4e b4eVar = this.i;
        Object obj4 = this.o;
        Object obj5 = this.n;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iI0 = p45.i0(i | 1);
                byte b2 = this.l;
                o7l o7lVar = this.j;
                nie.a((Class) obj3, o7lVar, (wyd) obj5, (Bundle) obj4, (Function1) b4eVar, (rk5) obj, iI0, b2);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iI1 = p45.i0(i | 1);
                byte b3 = this.l;
                o7l o7lVar2 = this.j;
                szr.d((Function1) b4eVar, o7lVar2, (Function1) obj3, (Function1) obj5, (Function1) obj4, (rk5) obj, iI1, b3);
                break;
            default:
                ((Number) obj2).intValue();
                int iI2 = p45.i0(i | 1);
                byte b4 = this.l;
                Object obj6 = this.m;
                o7l o7lVar3 = this.j;
                keh.f(obj6, o7lVar3, (u2d) obj5, (String) obj4, (gh5) b4eVar, (rk5) obj, iI2, b4);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f61(byte b, int i, int i2, b4e b4eVar, o7l o7lVar, Object obj, Object obj2, Object obj3) {
        super(2);
        this.h = b;
        this.m = obj;
        this.j = o7lVar;
        this.n = obj2;
        this.o = obj3;
        this.i = b4eVar;
        this.k = i;
        this.l = i2;
    }
}
