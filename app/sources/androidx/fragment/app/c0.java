package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import defpackage.de1;
import defpackage.fgl;
import defpackage.fqu;
import defpackage.gqu;
import defpackage.hl20;
import defpackage.hqu;
import defpackage.hw6;
import defpackage.ijf;
import defpackage.il20;
import defpackage.iqu;
import defpackage.j7i;
import defpackage.kqu;
import defpackage.ll20;
import defpackage.m7i;
import defpackage.ol20;
import defpackage.p8i;
import defpackage.uq50;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements ijf, iqu, ol20 {
    public final Fragment b;
    public final ll20 c;
    public final h d;
    public il20 e;
    public p8i f = null;
    public gqu g = null;

    public c0(Fragment fragment, ll20 ll20Var, h hVar) {
        this.b = fragment;
        this.c = ll20Var;
        this.d = hVar;
    }

    public final void a(j7i j7iVar) {
        this.f.f(j7iVar);
    }

    public final void b() {
        if (this.f == null) {
            this.f = new p8i(this, true);
            hqu hquVar = new hqu(this, new de1(this, (byte) 21));
            this.g = new gqu(hquVar);
            hquVar.d();
            this.d.run();
        }
    }

    @Override // defpackage.ijf
    public final hw6 getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.b;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        fgl fglVar = new fgl(0);
        LinkedHashMap linkedHashMap = fglVar.a;
        if (application != null) {
            linkedHashMap.put(hl20.d, application);
        }
        linkedHashMap.put(uq50.c, fragment);
        linkedHashMap.put(uq50.d, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(uq50.e, fragment.getArguments());
        }
        return fglVar;
    }

    @Override // defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.b;
        il20 defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.e = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        il20 il20Var = this.e;
        if (il20Var != null) {
            return il20Var;
        }
        for (Context applicationContext = fragment.requireContext().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                kqu kquVar = new kqu(application, fragment, fragment.getArguments());
                this.e = kquVar;
                return kquVar;
            }
        }
        application = null;
        kqu kquVar2 = new kqu(application, fragment, fragment.getArguments());
        this.e = kquVar2;
        return kquVar2;
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        b();
        return this.f;
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        b();
        return this.g.b;
    }

    @Override // defpackage.ol20
    public final ll20 getViewModelStore() {
        b();
        return this.c;
    }
}
