package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yis implements f8i {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ yis(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                iqu iquVar = (iqu) obj;
                if (j7iVar != j7i.ON_CREATE) {
                    k530.h("Next event must be ON_CREATE");
                    return;
                }
                l8iVar.getLifecycle().c(this);
                fqu savedStateRegistry = iquVar.getSavedStateRegistry();
                savedStateRegistry.getClass();
                Bundle bundleA = savedStateRegistry.a.a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> arrayListQ = x9j.Q(bundleA);
                if (arrayListQ == null) {
                    k530.f("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                for (String str : arrayListQ) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, yis.class.getClassLoader()).asSubclass(dqu.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(iquVar instanceof ol20)) {
                                    bwm.m(iquVar, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                ll20 viewModelStore = ((ol20) iquVar).getViewModelStore();
                                fqu savedStateRegistry2 = iquVar.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    str2.getClass();
                                    bl20 bl20Var = (bl20) linkedHashMap.get(str2);
                                    if (bl20Var != null) {
                                        isg.q(bl20Var, savedStateRegistry2, iquVar.getLifecycle());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry2.a();
                                }
                            } catch (Exception e) {
                                rbc.i(rr4.l("Failed to instantiate ", str), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        rbc.i(d6e.B("Class ", str, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                ComponentActivity componentActivity = (ComponentActivity) obj;
                ComponentActivity.access$ensureViewModelStore(componentActivity);
                componentActivity.getLifecycle().c(this);
                return;
            default:
                if (j7iVar != j7i.ON_CREATE) {
                    bwm.m(j7iVar, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    l8iVar.getLifecycle().c(this);
                    ((bqu) obj).b();
                    return;
                }
        }
    }
}
