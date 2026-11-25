package defpackage;

import android.view.View;
import android.view.Window;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zpc implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zpc(lm6 lm6Var, int i, Function0 function0, View view, Function0 function1) {
        this.d = lm6Var;
        this.c = i;
        this.e = function0;
        this.f = view;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ar0 ar0Var;
        byte b = this.b;
        int i = this.c;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                a aVar = (a) obj4;
                mnc mncVar = (mnc) obj3;
                k4o k4oVar = (k4o) obj2;
                wpc wpcVar = (wpc) obj;
                if (aVar instanceof a.b) {
                    wic wicVar = mncVar.i;
                    wicVar.getClass();
                    pz0 pz0VarA = wicVar.c.a(new pc0((Long) null, 0, (a.b) aVar, af0.IndividualThirdPartyPost, (of0) null, 49));
                    hz0 hz0Var = wicVar.a;
                    String strValueOf = String.valueOf(pz0VarA.i);
                    qf0 qf0Var = pz0VarA.j;
                    qf0Var.getClass();
                    switch (ma5.a[qf0Var.ordinal()]) {
                        case 1:
                            ar0Var = ar0.Unknown;
                            break;
                        case 2:
                            ar0Var = ar0.Activity;
                            break;
                        case 3:
                            ar0Var = ar0.List;
                            break;
                        case 4:
                            ar0Var = ar0.Photo;
                            break;
                        case 5:
                            ar0Var = ar0.Review;
                            break;
                        case 6:
                            ar0Var = ar0.Trail;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    hz0Var.b(new xh6(strValueOf, ar0Var, String.valueOf(pz0VarA.m), cr0.Feed));
                }
                k4oVar.a(i, wpcVar.h);
                return Unit.a;
            case 1:
                View decorView = ((Window) obj4).getDecorView();
                decorView.getClass();
                decorView.getViewTreeObserver().addOnDrawListener(new u4d(decorView, new zpc((lm6) obj3, this.c, (Function0) obj2, decorView, (Function0) obj)));
                return Unit.a;
            default:
                return lm6.e((lm6) obj4, i, (Function0) obj3, (View) obj2, (Function0) obj);
        }
    }

    public /* synthetic */ zpc(Window window, lm6 lm6Var, int i, Function0 function0, Function0 function1) {
        this.d = window;
        this.e = lm6Var;
        this.c = i;
        this.f = function0;
        this.g = function1;
    }

    public /* synthetic */ zpc(a aVar, mnc mncVar, k4o k4oVar, wpc wpcVar, int i) {
        this.d = aVar;
        this.e = mncVar;
        this.f = k4oVar;
        this.g = wpcVar;
        this.c = i;
    }
}
