package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ml20 implements ol20, iqu, ijf {
    public final /* synthetic */ iqu b;
    public final /* synthetic */ ll20 c;

    public ml20(iqu iquVar, ll20 ll20Var) {
        this.c = ll20Var;
        this.b = iquVar;
        if (iquVar.getLifecycle().b() == k7i.INITIALIZED) {
            uq50.C(this);
        } else {
            k530.l("The Lifecycle state is already beyond INITIALIZED. The ViewModelStoreNavEntryDecorator requires adding the SavedStateNavEntryDecorator to ensure support for SavedStateHandles.");
            throw null;
        }
    }

    @Override // defpackage.ijf
    public final hw6 getDefaultViewModelCreationExtras() {
        fgl fglVar = new fgl(0);
        xpu xpuVar = uq50.c;
        LinkedHashMap linkedHashMap = fglVar.a;
        linkedHashMap.put(xpuVar, this);
        linkedHashMap.put(uq50.d, this);
        return fglVar;
    }

    @Override // defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return new kqu();
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.b.getLifecycle();
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.b.getSavedStateRegistry();
    }

    @Override // defpackage.ol20
    public final ll20 getViewModelStore() {
        return this.c;
    }
}
