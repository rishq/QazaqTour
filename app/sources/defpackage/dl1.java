package defpackage;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.WindowCallbackWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dl1 extends WindowCallbackWrapper {
    public y0z b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ il1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl1(il1 il1Var, Window.Callback callback) {
        super(callback);
        this.f = il1Var;
    }

    public final void b(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.d) {
            return a().dispatchKeyEvent(keyEvent);
        }
        return this.f.v(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            il1 il1Var = this.f;
            il1Var.A();
            xb xbVar = il1Var.p;
            if (xbVar == null || !xbVar.l(keyCode, keyEvent)) {
                hl1 hl1Var = il1Var.N;
                if (hl1Var == null || !il1Var.F(hl1Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (il1Var.N == null) {
                        hl1 hl1VarZ = il1Var.z(0);
                        il1Var.G(hl1VarZ, keyEvent);
                        boolean zF = il1Var.F(hl1VarZ, keyEvent.getKeyCode(), keyEvent);
                        hl1VarZ.k = false;
                        if (zF) {
                        }
                    }
                    return false;
                }
                hl1 hl1Var2 = il1Var.N;
                if (hl1Var2 != null) {
                    hl1Var2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            a().onContentChanged();
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof dzk)) {
            return super.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        y0z y0zVar = this.b;
        if (y0zVar != null) {
            View view = i == 0 ? new View(y0zVar.b.a.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return super.onCreatePanelView(i);
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        super.onMenuOpened(i, menu);
        if (i == 108) {
            il1 il1Var = this.f;
            il1Var.A();
            xb xbVar = il1Var.p;
            if (xbVar != null) {
                xbVar.c(true);
            }
        }
        return true;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.e) {
            a().onPanelClosed(i, menu);
            return;
        }
        super.onPanelClosed(i, menu);
        il1 il1Var = this.f;
        if (i == 108) {
            il1Var.A();
            xb xbVar = il1Var.p;
            if (xbVar != null) {
                xbVar.c(false);
                return;
            }
            return;
        }
        if (i == 0) {
            hl1 hl1VarZ = il1Var.z(i);
            if (hl1VarZ.m) {
                il1Var.t(hl1VarZ, false);
            }
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        dzk dzkVar = menu instanceof dzk ? (dzk) menu : null;
        if (i == 0 && dzkVar == null) {
            return false;
        }
        if (dzkVar != null) {
            dzkVar.x = true;
        }
        y0z y0zVar = this.b;
        if (y0zVar != null && i == 0) {
            z0z z0zVar = y0zVar.b;
            if (!z0zVar.d) {
                z0zVar.a.l = true;
                z0zVar.d = true;
            }
        }
        boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
        if (dzkVar != null) {
            dzkVar.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        dzk dzkVar = this.f.z(0).h;
        if (dzkVar != null) {
            super.onProvideKeyboardShortcuts(list, dzkVar, i);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i);
        }
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.onWindowStartingActionMode(callback, i);
        }
        il1 il1Var = this.f;
        euw euwVar = new euw(il1Var.l, callback);
        rc rcVarM = il1Var.m(euwVar);
        if (rcVarM != null) {
            return euwVar.e(rcVarM);
        }
        return null;
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
