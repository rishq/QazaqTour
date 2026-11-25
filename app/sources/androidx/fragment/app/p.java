package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import defpackage.c6o;
import defpackage.fk;
import defpackage.fqu;
import defpackage.g0l;
import defpackage.h4o;
import defpackage.i4o;
import defpackage.iqu;
import defpackage.jk;
import defpackage.jwd;
import defpackage.kzk;
import defpackage.ll20;
import defpackage.m7i;
import defpackage.ol20;
import defpackage.r4o;
import defpackage.s96;
import defpackage.txd;
import defpackage.v5o;
import defpackage.w7o;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p extends jwd implements r4o, w7o, v5o, c6o, ol20, i4o, jk, iqu, txd, kzk {
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(qVar);
        this.f = qVar;
    }

    @Override // defpackage.txd
    public final void a(y yVar, Fragment fragment) {
        this.f.onAttachFragment(fragment);
    }

    @Override // defpackage.kzk
    public final void addMenuProvider(g0l g0lVar) {
        this.f.addMenuProvider(g0lVar);
    }

    @Override // defpackage.r4o
    public final void addOnConfigurationChangedListener(s96 s96Var) {
        this.f.addOnConfigurationChangedListener(s96Var);
    }

    @Override // defpackage.v5o
    public final void addOnMultiWindowModeChangedListener(s96 s96Var) {
        this.f.addOnMultiWindowModeChangedListener(s96Var);
    }

    @Override // defpackage.c6o
    public final void addOnPictureInPictureModeChangedListener(s96 s96Var) {
        this.f.addOnPictureInPictureModeChangedListener(s96Var);
    }

    @Override // defpackage.w7o
    public final void addOnTrimMemoryListener(s96 s96Var) {
        this.f.addOnTrimMemoryListener(s96Var);
    }

    @Override // defpackage.zvd
    public final View b(int i) {
        return this.f.findViewById(i);
    }

    @Override // defpackage.zvd
    public final boolean c() {
        Window window = this.f.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.jk
    public final fk getActivityResultRegistry() {
        return this.f.getActivityResultRegistry();
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.f.mFragmentLifecycleRegistry;
    }

    @Override // defpackage.i4o
    public final h4o getOnBackPressedDispatcher() {
        return this.f.getOnBackPressedDispatcher();
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.f.getSavedStateRegistry();
    }

    @Override // defpackage.ol20
    public final ll20 getViewModelStore() {
        return this.f.getViewModelStore();
    }

    @Override // defpackage.kzk
    public final void removeMenuProvider(g0l g0lVar) {
        this.f.removeMenuProvider(g0lVar);
    }

    @Override // defpackage.r4o
    public final void removeOnConfigurationChangedListener(s96 s96Var) {
        this.f.removeOnConfigurationChangedListener(s96Var);
    }

    @Override // defpackage.v5o
    public final void removeOnMultiWindowModeChangedListener(s96 s96Var) {
        this.f.removeOnMultiWindowModeChangedListener(s96Var);
    }

    @Override // defpackage.c6o
    public final void removeOnPictureInPictureModeChangedListener(s96 s96Var) {
        this.f.removeOnPictureInPictureModeChangedListener(s96Var);
    }

    @Override // defpackage.w7o
    public final void removeOnTrimMemoryListener(s96 s96Var) {
        this.f.removeOnTrimMemoryListener(s96Var);
    }
}
