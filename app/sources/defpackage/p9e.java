package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p9e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ View c;

    public /* synthetic */ p9e(View view, byte b) {
        this.b = b;
        this.c = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Activity activity;
        Window window;
        qpy l530Var;
        Window window2;
        qpy l530Var2;
        Window window3;
        qpy l530Var3;
        byte b = this.b;
        View view = this.c;
        switch (b) {
            case 0:
                return j61.j(view);
            case 1:
                return j61.F(view);
            case 2:
                return j61.G(view);
            case 3:
                return j61.B(view);
            case 4:
                Context context = view.getContext();
                activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null || (window = activity.getWindow()) == null) {
                    return Unit.a;
                }
                c6j c6jVar = new c6j(view);
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    l530Var = new m530(window, c6jVar);
                } else {
                    l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
                }
                l530Var.g(false);
                l530Var.f(false);
                return Unit.a;
            case 5:
                Context context2 = view.getContext();
                activity = context2 instanceof Activity ? (Activity) context2 : null;
                if (activity == null || (window2 = activity.getWindow()) == null) {
                    return Unit.a;
                }
                c6j c6jVar2 = new c6j(view);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    l530Var2 = new m530(window2, c6jVar2);
                } else {
                    l530Var2 = i2 >= 30 ? new l530(window2, c6jVar2) : new j530(window2, c6jVar2);
                }
                l530Var2.g(false);
                l530Var2.f(false);
                return Unit.a;
            default:
                Context context3 = view.getContext();
                activity = context3 instanceof Activity ? (Activity) context3 : null;
                if (activity == null || (window3 = activity.getWindow()) == null) {
                    return Unit.a;
                }
                c6j c6jVar3 = new c6j(view);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    l530Var3 = new m530(window3, c6jVar3);
                } else {
                    l530Var3 = i3 >= 30 ? new l530(window3, c6jVar3) : new j530(window3, c6jVar3);
                }
                l530Var3.g(false);
                l530Var3.f(false);
                return Unit.a;
        }
    }
}
