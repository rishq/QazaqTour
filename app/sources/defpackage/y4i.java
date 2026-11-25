package defpackage;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y4i implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ char d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y4i(jk8 jk8Var, Class cls, Bundle bundle, Function1 function1, o7l o7lVar, int i) {
        this.e = jk8Var;
        this.f = cls;
        this.g = bundle;
        this.c = function1;
        this.h = o7lVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        char c = this.d;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Serializable serializable = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(c | 1);
                Function1 function1 = this.c;
                dl5.p((jk8) obj5, (Class) serializable, (Bundle) obj4, function1, (o7l) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(c | 1);
                Function1 function2 = this.c;
                baj.i((j1g) obj5, (String) serializable, function2, (Function0) obj4, (Function0) obj3, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y4i(j1g j1gVar, String str, Function1 function1, Function0 function0, Function0 function2, int i) {
        this.e = j1gVar;
        this.f = str;
        this.c = function1;
        this.g = function0;
        this.h = function2;
        this.d = i;
    }
}
