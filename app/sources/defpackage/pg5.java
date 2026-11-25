package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class pg5 extends Dialog implements l8i, i4o, yul, iqu {
    public p8i b;
    public final gqu c;
    public final v2y d;
    public final v2y e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg5(Context context, int i) {
        super(context, i);
        context.getClass();
        this.c = new gqu(new hqu(this, new de1(this, (byte) 21)));
        final byte b = 0;
        this.d = myh.b(new Function0(this) { // from class: og5
            public final /* synthetic */ pg5 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                pg5 pg5Var = this.c;
                switch (b2) {
                    case 0:
                        qg9 qg9Var = new qg9();
                        pg5Var.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    default:
                        return new h4o(new ig5(pg5Var, (byte) 1));
                }
            }
        });
        final byte b2 = 1;
        this.e = myh.b(new Function0(this) { // from class: og5
            public final /* synthetic */ pg5 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                pg5 pg5Var = this.c;
                switch (b3) {
                    case 0:
                        qg9 qg9Var = new qg9();
                        pg5Var.getNavigationEventDispatcher().b(qg9Var);
                        return qg9Var;
                    default:
                        return new h4o(new ig5(pg5Var, (byte) 1));
                }
            }
        });
    }

    public static final void c(pg5 pg5Var) {
        super.onBackPressed();
    }

    public final p8i a() {
        p8i p8iVar = this.b;
        if (p8iVar != null) {
            return p8iVar;
        }
        p8i p8iVar2 = new p8i(this, true);
        this.b = p8iVar2;
        return p8iVar2;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        egj.c0(decorView4, this);
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return a();
    }

    @Override // defpackage.yul
    public final xul getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b();
    }

    @Override // defpackage.i4o
    public final h4o getOnBackPressedDispatcher() {
        return (h4o) this.e.getValue();
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.c.b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((qg9) this.d.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            h4o onBackPressedDispatcher = getOnBackPressedDispatcher();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            onBackPressedDispatcher.getClass();
            onBackPressedDispatcher.b().c(new y3o(onBackInvokedDispatcher, (byte) 0), 1);
            onBackPressedDispatcher.b().c(new y3o(onBackInvokedDispatcher, (byte) 1), 0);
        }
        this.c.a(bundle);
        a().f(j7i.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        gqu gquVar = this.c;
        gquVar.getClass();
        gquVar.a.f(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        a().f(j7i.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        a().f(j7i.ON_DESTROY);
        this.b = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        b();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        b();
        super.setContentView(view, layoutParams);
    }
}
