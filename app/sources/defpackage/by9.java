package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class by9 implements Runnable {
    public final /* synthetic */ ey9 b;
    public final /* synthetic */ f3y c;
    public final /* synthetic */ f3y d;
    public final /* synthetic */ ComponentActivity e;
    public final /* synthetic */ View f;

    public /* synthetic */ by9(ey9 ey9Var, f3y f3yVar, f3y f3yVar2, ComponentActivity componentActivity, View view) {
        this.b = ey9Var;
        this.c = f3yVar;
        this.d = f3yVar2;
        this.e = componentActivity;
        this.f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.e.getWindow();
        window.getClass();
        f3y f3yVar = this.c;
        Function1 function1 = f3yVar.d;
        View view = this.f;
        Resources resources = view.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) function1.invoke(resources)).booleanValue();
        f3y f3yVar2 = this.d;
        Function1 function2 = f3yVar2.d;
        Resources resources2 = view.getResources();
        resources2.getClass();
        this.b.b(f3yVar, f3yVar2, window, view, zBooleanValue, ((Boolean) function2.invoke(resources2)).booleanValue());
    }
}
