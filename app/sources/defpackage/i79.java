package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i79 extends iyi {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AbstractCollection b;

    public /* synthetic */ i79(AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.b = abstractCollection;
    }

    @Override // defpackage.iyi
    public final void m(fw3 fw3Var) {
        byte b = this.a;
        AbstractCollection abstractCollection = this.b;
        switch (b) {
            case 0:
                fw3Var.getClass();
                rqo.r(fw3Var, null);
                ((ArrayList) abstractCollection).add(fw3Var);
                return;
            default:
                if (fw3Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "fakeOverride", "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4", "addFakeOverride"));
                }
                rqo.r(fw3Var, null);
                ((LinkedHashSet) abstractCollection).add(fw3Var);
                return;
        }
    }

    @Override // defpackage.iyi
    public final void p(fw3 fw3Var, fw3 fw3Var2) {
        switch (this.a) {
            case 0:
                if (fw3Var2 instanceof s4e) {
                    s4e s4eVar = (s4e) fw3Var2;
                    Map linkedHashMap = s4eVar.E;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        s4eVar.E = linkedHashMap;
                    }
                    linkedHashMap.put(q79.a, fw3Var);
                }
                break;
        }
    }

    private final void T(fw3 fw3Var, fw3 fw3Var2) {
    }
}
